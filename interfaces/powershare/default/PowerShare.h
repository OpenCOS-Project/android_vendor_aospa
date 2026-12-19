/*
 * SPDX-FileCopyrightText: Paranoid Android
 * SPDX-License-Identifier: Apache-2.0
 */

#pragma once

#include <aidl/vendor/aospa/powershare/BnPowerShare.h>
#include <cstdint>
#include <mutex>

namespace aidl {
namespace vendor {
namespace aospa {
namespace powershare {

class PowerShare : public BnPowerShare {
  public:
    ndk::ScopedAStatus isEnabled(bool* _aidl_return) override;
    ndk::ScopedAStatus setEnabled(bool enable, bool* _aidl_return) override;
    ndk::ScopedAStatus getMinBattery(int32_t* _aidl_return) override;
    ndk::ScopedAStatus setMinBattery(int32_t in_minBattery, int32_t* _aidl_return) override;

  private:
    bool readEnabledLocked(bool* enabled);
    bool writeEnabledLocked(bool enable);
    void watchdogLoop();

    std::mutex mutex_;
    int32_t minBattery_ = 20;
    bool watchdogStarted_ = false;
};

}  // namespace powershare
}  // namespace aospa
}  // namespace vendor
}  // namespace aidl
