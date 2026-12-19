/*
 * SPDX-FileCopyrightText: Paranoid Android
 * SPDX-License-Identifier: Apache-2.0
 */

#ifndef POWERSHARE_NODE
#pragma GCC error "Must define POWERSHARE_NODE!"
#endif

#define LOG_TAG "vendor.aospa.powershare-service"

#include "PowerShare.h"

#include <android-base/file.h>
#include <android-base/strings.h>
#include <cerrno>
#include <cstdlib>
#include <log/log.h>
#include <string>
#include <thread>
#include <chrono>

using ::android::base::ReadFileToString;
using ::android::base::WriteStringToFile;

namespace aidl {
namespace vendor {
namespace aospa {
namespace powershare {

namespace {

constexpr const char* kBatteryCapacityPath = "/sys/class/power_supply/battery/capacity";
constexpr const char* kBatteryTempPath = "/sys/class/power_supply/battery/temp";
constexpr const char* kUsbOnlinePath = "/sys/class/power_supply/usb/online";
constexpr const char* kWirelessOnlinePath = "/sys/class/power_supply/wireless/online";
constexpr int kMaxBatteryTempDeciC = 450;

bool ReadIntFile(const char* path, int* value) {
    std::string content;
    if (!ReadFileToString(path, &content)) {
        return false;
    }
    content = android::base::Trim(content);
    if (content.empty()) {
        return false;
    }
    char* end = nullptr;
    errno = 0;
    long parsed = std::strtol(content.c_str(), &end, 10);
    if (errno != 0 || end == content.c_str() || *end != '\0') {
        return false;
    }
    *value = static_cast<int>(parsed);
    return true;
}

}  // namespace

bool PowerShare::readEnabledLocked(bool* enabled) {
    int value = 0;
    if (!ReadIntFile(POWERSHARE_NODE, &value)) {
        ALOGE("Failed to read %s: %s", POWERSHARE_NODE, strerror(errno));
        return false;
    }
    *enabled = value != 0;
    return true;
}

bool PowerShare::writeEnabledLocked(bool enable) {
    if (!WriteStringToFile(enable ? "1" : "0", POWERSHARE_NODE)) {
        ALOGE("Failed to write %s=%d: %s", POWERSHARE_NODE, enable ? 1 : 0, strerror(errno));
        return false;
    }
    bool actual = false;
    if (!readEnabledLocked(&actual) || actual != enable) {
        ALOGE("Readback mismatch on %s: wanted %d got %d", POWERSHARE_NODE, enable ? 1 : 0,
              actual ? 1 : 0);
        return false;
    }
    return true;
}

ndk::ScopedAStatus PowerShare::isEnabled(bool* _aidl_return) {
    std::lock_guard<std::mutex> lock(mutex_);
    bool enabled = false;
    readEnabledLocked(&enabled);
    *_aidl_return = enabled;
    return ndk::ScopedAStatus::ok();
}

ndk::ScopedAStatus PowerShare::setEnabled(bool in_enable, bool* _aidl_return) {
    std::lock_guard<std::mutex> lock(mutex_);
    if (!in_enable) {
        *_aidl_return = !writeEnabledLocked(false);
        return ndk::ScopedAStatus::ok();
    }

    bool enabled = false;
    if (readEnabledLocked(&enabled) && enabled) {
        *_aidl_return = true;
        return ndk::ScopedAStatus::ok();
    }

    int value = 0;
    if (ReadIntFile(kUsbOnlinePath, &value) && value != 0) {
        ALOGE("Refusing wireless TX while USB is online");
        *_aidl_return = false;
        return ndk::ScopedAStatus::ok();
    }
    if (ReadIntFile(kWirelessOnlinePath, &value) && value != 0) {
        ALOGE("Refusing wireless TX while wireless RX is online");
        *_aidl_return = false;
        return ndk::ScopedAStatus::ok();
    }
    if (ReadIntFile(kBatteryCapacityPath, &value) && value < minBattery_) {
        ALOGE("Refusing wireless TX at %d%% battery, minimum is %d%%", value, minBattery_);
        *_aidl_return = false;
        return ndk::ScopedAStatus::ok();
    }
    if (ReadIntFile(kBatteryTempPath, &value) && value > kMaxBatteryTempDeciC) {
        ALOGE("Refusing wireless TX at battery temp %d deciC", value);
        *_aidl_return = false;
        return ndk::ScopedAStatus::ok();
    }

    if (!writeEnabledLocked(true)) {
        writeEnabledLocked(false);
        *_aidl_return = false;
        return ndk::ScopedAStatus::ok();
    }
    if (!watchdogStarted_) {
        watchdogStarted_ = true;
        std::thread(&PowerShare::watchdogLoop, this).detach();
    }
    ALOGI("Wireless TX enabled via %s", POWERSHARE_NODE);
    *_aidl_return = true;
    return ndk::ScopedAStatus::ok();
}

void PowerShare::watchdogLoop() {
    while (true) {
        std::this_thread::sleep_for(std::chrono::seconds(5));
        std::lock_guard<std::mutex> lock(mutex_);
        bool enabled = false;
        if (!readEnabledLocked(&enabled) || !enabled) {
            continue;
        }
        int value = 0;
        bool unsafe = false;
        if (ReadIntFile(kUsbOnlinePath, &value) && value != 0) {
            ALOGE("Disabling wireless TX, USB came online");
            unsafe = true;
        } else if (ReadIntFile(kBatteryCapacityPath, &value) && value < minBattery_) {
            ALOGE("Disabling wireless TX at %d%% battery, minimum is %d%%", value, minBattery_);
            unsafe = true;
        } else if (ReadIntFile(kBatteryTempPath, &value) && value > kMaxBatteryTempDeciC) {
            ALOGE("Disabling wireless TX at battery temp %d deciC", value);
            unsafe = true;
        }
        if (unsafe) {
            writeEnabledLocked(false);
        }
    }
}

ndk::ScopedAStatus PowerShare::getMinBattery(int32_t* _aidl_return) {
    std::lock_guard<std::mutex> lock(mutex_);
    *_aidl_return = minBattery_;
    return ndk::ScopedAStatus::ok();
}

ndk::ScopedAStatus PowerShare::setMinBattery(int32_t in_minBattery, int32_t* _aidl_return) {
    std::lock_guard<std::mutex> lock(mutex_);
    if (in_minBattery < 0) {
        minBattery_ = 0;
    } else if (in_minBattery > 90) {
        minBattery_ = 90;
    } else {
        minBattery_ = in_minBattery;
    }
    *_aidl_return = minBattery_;
    return ndk::ScopedAStatus::ok();
}

}  // namespace powershare
}  // namespace aospa
}  // namespace vendor
}  // namespace aidl
