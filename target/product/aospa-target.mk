#
# SPDX-FileCopyrightText: Paranoid Android
# SPDX-License-Identifier: Apache-2.0
#

# Enable support for APEX updates
$(call inherit-product, $(SRC_TARGET_DIR)/product/updatable_apex.mk)

# b/344511668
PRODUCT_PACKAGES += \
    android.software.credentials.prebuilt.xml

# Enable allowlist for some aosp packages that should not be scanned in a "stopped" state
# Some CTS test case failed after enabling feature config_stopSystemPackagesByDefault
PRODUCT_PACKAGES += initial-package-stopped-states-aosp.xml

# Exclude repos from bp scanning
PRODUCT_SOURCE_ROOT_DIRS += -prebuilts/misc/protobuf_vendorcompat \
    -platform_testing/libraries/sdv \
    -platform_testing/tests/sdv \
    -platform_testing/libraries/automotive/display_safety \
    -platform_testing/tests/automotive/display_safety \
    -device/generic/trusty/microdroid

# Abstruct
PRODUCT_PACKAGES += \
    Abstruct

# AOSPA Version.
$(call inherit-product, vendor/aospa/target/product/version.mk)

# AOSPA private configuration - optional.
$(call inherit-product-if-exists, vendor/aospa-priv/target/product/aospa-priv-target.mk)

# APNs
ifneq ($(TARGET_NO_TELEPHONY), true)
PRODUCT_COPY_FILES += \
    vendor/aospa/target/config/apns-conf.xml:$(TARGET_COPY_OUT_PRODUCT)/etc/apns-conf.xml
endif

# Audio
# Increase volume level steps
PRODUCT_SYSTEM_PROPERTIES += \
    ro.config.media_vol_steps=30

# Boot Animation
$(call inherit-product, vendor/aospa/bootanimation/bootanimation.mk)

# Camera
TARGET_INCLUDE_OPLUSCAM ?= $(if $(filter true,$(TARGET_OPLUS_CAMERA)),true,false)
TARGET_INCLUDE_APERTURECAM ?= $(if $(filter true,$(TARGET_EXCLUDES_APERTURE) $(TARGET_OPLUS_CAMERA)),false,true)

ifeq ($(TARGET_INCLUDE_APERTURECAM),true)
PRODUCT_PACKAGES += Aperture
endif

ifeq ($(TARGET_INCLUDE_OPLUSCAM),true)
PRODUCT_PACKAGES += OplusCamera
endif

PRODUCT_PACKAGES += opencolor_debugd_config

PRODUCT_PACKAGES += \
    Music

# curl
PRODUCT_PACKAGES += \
    curl

# Dex2oat
PRODUCT_SYSTEM_EXT_PROPERTIES += \
    dalvik.vm.dex2oat64.enabled=true

# Dexpreopt
# Don't dexpreopt prebuilts. (For GMS).
DONT_DEXPREOPT_PREBUILTS := true

PRODUCT_DEXPREOPT_SPEED_APPS += \
    Launcher3QuickStep
ifneq ($(TARGET_OPLUS_SYSTEMUI),true)
PRODUCT_DEXPREOPT_SPEED_APPS += ParanoidSystemUI
else
PRODUCT_DEXPREOPT_SPEED_APPS += OplusSystemUI
endif
ifeq ($(TARGET_OPLUS_LAUNCHER),true)
PRODUCT_DEXPREOPT_SPEED_APPS += OplusLauncher
endif

PRODUCT_PROPERTY_OVERRIDES += \
    dalvik.vm.systemuicompilerfilter=speed

# Display
PRODUCT_SYSTEM_EXT_PROPERTIES += \
    debug.sf.frame_rate_multiple_threshold=60 \
    ro.surface_flinger.enable_frame_rate_override=false

# EGL - Blobcache configuration
PRODUCT_SYSTEM_EXT_PROPERTIES += \
    ro.egl.blobcache.multifile=true \
    ro.egl.blobcache.multifile_limit=33554432

# Exfat FS
PRODUCT_PACKAGES += \
    fsck.exfat \
    mkfs.exfat

# Fonts
PRODUCT_COPY_FILES += \
    $(call find-copy-subdir-files,*,vendor/aospa/fonts/,$(TARGET_COPY_OUT_PRODUCT)/fonts) \
    vendor/aospa/target/config/fonts_customization.xml:$(TARGET_COPY_OUT_PRODUCT)/etc/fonts_customization.xml

# Gestures
PRODUCT_PACKAGES += \
    vendor.aospa.power-service

# Google - GMS, Pixel, and Mainline Modules
$(call inherit-product, vendor/google/gms/config.mk)
$(call inherit-product, vendor/google/pixel/config.mk)
ifneq ($(TARGET_EXCLUDE_GMODULES), true)
$(call inherit-product-if-exists, vendor/google/modules/build/mainline_modules.mk)
endif

PRODUCT_PRODUCT_PROPERTIES += \
    remote_provisioning.enable_rkpd=true \
    remote_provisioning.hostname=remoteprovisioning.googleapis.com

# HIDL
DEVICE_FRAMEWORK_COMPATIBILITY_MATRIX_FILE += \
     vendor/aospa/target/config/aospa_vendor_framework_compatibility_matrix.xml

PRODUCT_PACKAGES += \
    android.hidl.base@1.0 \
    android.hidl.manager@1.0 \
    android.hidl.base@1.0.vendor \
    android.hidl.manager@1.0.vendor

# Java Optimizations
PRODUCT_MINIMIZE_JAVA_DEBUG_INFO := true
SYSTEM_OPTIMIZE_JAVA := true
SYSTEMUI_OPTIMIZE_JAVA := true

# MTE
PRODUCT_SYSTEM_EXT_PROPERTIES += \
    persist.arm64.memtag.system_server=off

# One Handed Mode
PRODUCT_PRODUCT_PROPERTIES += \
    ro.support_one_handed_mode=true

# Overlays
$(call inherit-product, vendor/aospa/overlay/overlays.mk)

# Overlays (Translations)
$(call inherit-product-if-exists, vendor/aospa/translations/translations.mk)

# Paranoid Packages
PRODUCT_PACKAGES += \
    ParanoidPapers \
    ParanoidSystemUI

# Paranoid Hub (OTA)
ifneq ($(filter STABLE BETA,$(AOSPA_BUILDTYPE)),)
PRODUCT_PACKAGES += ParanoidHub
endif

# Paranoid Sense
PRODUCT_PACKAGES += \
    ParanoidSense

# Permissions
PRODUCT_COPY_FILES += \
    vendor/aospa/target/config/permissions/default_permissions_com.google.android.deskclock.xml:$(TARGET_COPY_OUT_PRODUCT)/etc/default-permissions/default_permissions_com.google.android.deskclock.xml \
    vendor/aospa/target/config/permissions/default_permissions_com.oplus.wallpapers.xml:$(TARGET_COPY_OUT_PRODUCT)/etc/default-permissions/default_permissions_com.oplus.wallpapers.xml \
    vendor/aospa/target/config/permissions/privapp-permissions-hotword.xml:$(TARGET_COPY_OUT_PRODUCT)/etc/permissions/privapp-permissions-hotword.xml \
    vendor/aospa/target/config/permissions/org.lineageos.health.xml:$(TARGET_COPY_OUT_PRODUCT)/etc/permissions/org.lineageos.health.xml

# Preinstalled Packages
PRODUCT_COPY_FILES += \
    vendor/aospa/target/config/preinstalled-packages-aospa.xml:$(TARGET_COPY_OUT_PRODUCT)/etc/sysconfig/preinstalled-packages-aospa.xml

# Privapp-permissions
PRODUCT_SYSTEM_EXT_PROPERTIES += \
    ro.control_privapp_permissions?=log

# Protobuf - Workaround for prebuilt Qualcomm HAL
PRODUCT_PACKAGES += \
    libprotobuf-cpp-full-3.9.1-vendorcompat \
    libprotobuf-cpp-lite-3.9.1-vendorcompat

# QTI VNDK Framework Detect
PRODUCT_PACKAGES += \
    libvndfwk_detect_jni.qti \
    libqti_vndfwk_detect \
    libqti_vndfwk_detect_system \
    libqti_vndfwk_detect_vendor \
    libvndfwk_detect_jni.qti_system \
    libvndfwk_detect_jni.qti_vendor \
    libvndfwk_detect_jni.qti.vendor \
    libqti_vndfwk_detect.vendor

# Qualcomm Common
$(call inherit-product, device/qcom/common/common.mk)

# Rescue Party
# Disable RescueParty due to high risk of data loss
PRODUCT_PRODUCT_PROPERTIES += \
    persist.sys.disable_rescue=true

# Sensitive Phone Numbers
ifneq ($(TARGET_NO_TELEPHONY), true)
PRODUCT_COPY_FILES += \
    vendor/aospa/target/config/sensitive_pn.xml:$(TARGET_COPY_OUT_SYSTEM)/etc/sensitive_pn.xml
endif

# Sensors
PRODUCT_PACKAGES += \
    android.frameworks.sensorservice@1.0.vendor

# StrictMode
ifneq ($(TARGET_BUILD_VARIANT),eng)
# Disable extra StrictMode features on all non-engineering builds
PRODUCT_SYSTEM_DEFAULT_PROPERTIES += \
    persist.sys.strictmode.disable=true
endif

# SEPolicy
$(call inherit-product, vendor/aospa/sepolicy/sepolicy.mk)

# Snapdragon Clang
$(call inherit-product, vendor/qcom/sdclang/config/SnapdragonClang.mk)

# Telephony - CLO
PRODUCT_PACKAGES += \
    extphonelib \
    extphonelib-product \
    extphonelib.xml \
    extphonelib_product.xml \
    ims-ext-common \
    ims_ext_common.xml

ifneq ($(TARGET_NO_TELEPHONY), true)
PRODUCT_PACKAGES += \
    tcmiface \
    telephony-ext \
    qti-telephony-hidl-wrapper \
    qti-telephony-hidl-wrapper-prd \
    qti_telephony_hidl_wrapper.xml \
    qti_telephony_hidl_wrapper_prd.xml \
    qti-telephony-utils \
    qti-telephony-utils-prd \
    qti_telephony_utils.xml \
    qti_telephony_utils_prd.xml

# Telephony - AOSP
PRODUCT_PACKAGES += \
    Stk

PRODUCT_BOOT_JARS += \
    tcmiface \
    telephony-ext
endif

ifeq ($(TARGET_OPLUS_LAUNCHER),true)
PRODUCT_BOOT_JARS += oplus-framework oplus-framework2
PRODUCT_PACKAGES += oplus-framework oplus-framework2 OplusLauncher libgaussgraphic
PRODUCT_SYSTEM_PROPERTIES += ro.config.oplus_launcher=true
OPENCOLOR_BUILD_STATUS ?= Test
PRODUCT_PRODUCT_PROPERTIES += \
    ro.build.status=$(OPENCOLOR_BUILD_STATUS) \
    ro.build.version.oplusrom.display=17.0 \
    ro.build.version.oplusrom=V17.0.0 \
    ro.build.version.oplusrom.confidential=V17.0.0 \
    ro.build.version.oplus.api=40 \
    ro.build.version.oplus.sub_api=26 \
    ro.oplus.use.local_certificate=true \
    ro.oplus.product.series=flagship_series \
    persist.sys.oplus.anim_level=1 \
    ro.oplus.volume.gaussianlevel=1 \
    persist.sys.oplus.region=BR \
    persist.sys.oplus.systemui.dynamic_blur=1 \
    ro.surface_flinger.supports_background_blur=1 \
    persist.sys.oplus.blur.max_active_windows=8 \
    ro.oplus.pipeline.region=BR \
    ro.oplus.image.system_ext.area=overseas \
    ro.oppo.regionmark=BR \
    ro.vendor.oplus.regionmark=BR
PRODUCT_PACKAGE_OVERLAYS += vendor/aospa/oplus/overlay
endif

ifeq ($(TARGET_OPLUS_SYSTEMUI),true)
PRODUCT_PACKAGES += \
    oplus-framework-res \
    KeyguardPersonalityClocks \
    KeyguardClockBase \
    KeyguardStyleWidget \
    OplusSystemUI \
    OplusSystemUIPlugin \
    vendor.oplus.hardware.charger-V1 \
    vendor-oplus-hardware-cryptoeng-V1.0 \
    SystemUIResCommon_Sys-overlay \
    OplusSystemuiResOverlay-overlay \
    com_android_wallpaper_livepicker_overlay_24831-overlay \
    com_android_systemui_res_overlay_24831-overlay
endif

ifeq ($(TARGET_OPLUS_SETUPWIZARD),true)
PRODUCT_BOOT_JARS += oplus-setupwizard-stubs
PRODUCT_PACKAGES += oplus-setupwizard-stubs OplusBootReg
PRODUCT_SYSTEM_PROPERTIES += ro.config.oplus_setupwizard=true
ifneq ($(TARGET_OPLUS_LAUNCHER),true)
PRODUCT_BOOT_JARS += oplus-framework oplus-framework2
PRODUCT_PACKAGES += oplus-framework oplus-framework2
endif
ifeq ($(filter true,$(TARGET_OPLUS_SETTINGS) $(TARGET_OPLUS_PACKAGE_INSTALLER) $(TARGET_OPLUS_FILEMANAGER) $(TARGET_OPLUS_SAFECENTER)),)
PRODUCT_BOOT_JARS += opencolor-stubs
PRODUCT_PACKAGES += opencolor-stubs
endif
endif

ifneq ($(filter true,$(TARGET_OPLUS_SETTINGS) $(TARGET_OPLUS_PACKAGE_INSTALLER) $(TARGET_OPLUS_FILEMANAGER) $(TARGET_OPLUS_SAFECENTER)),)
PRODUCT_BOOT_JARS += opencolor-stubs
PRODUCT_PACKAGES += opencolor-stubs
ifneq ($(TARGET_OPLUS_LAUNCHER),true)
PRODUCT_BOOT_JARS += oplus-framework oplus-framework2
PRODUCT_PACKAGES += oplus-framework oplus-framework2
endif
endif

PRODUCT_BOOT_JARS += subsystem-framework
PRODUCT_PACKAGES += subsystem-framework opencolor-plk110-libraries.xml opencolor-room-runtime ifaamanager vendor.oplus.hardware.pogo_keyboard-V1-java vendor.oplus.hardware.rpmh-V1-java oplus-subsystem-service oplus-subsys-tool oplus-subsystem-service-ext oplus-evolution-ext oplus-evolution-networkless oplus-lbs-services subsys-gps-plugin subsys-wifi-plugin vendor-subsystem-service subsys-camera-plugin subsys-channel-lock-plugin subsys-dns-recovery-plugin subsys-imsrtp-plugin subsys-imsvoip-plugin subsys-litefeature-plugin subsys-olk-plugin subsys-power-plugin subsys-scene-plugin subsys-sido-plugin subsys-swnet-llm-plugin subsys-telephony-plugin subsys-tunneldetection-plugin subsys-config.xml com.qti.location.sdk rsmcService nfcvendorlib vendor.oplus.hardware.biometrics.fingerprintpay-V1-java vendor.oplus.hardware.fido.fido2ca-V1-java vendor.oplus.hardware.fido.fidoca-V1-java vendor.oplus.hardware.engineer-V1-java vendor.oplus.hardware.engineer-V1.0-java vendor.oplus.hardware.keymint-V1-java vendor.oplus.hardware.misc-V1-java vendor.oplus.hardware.oplusSensor-V1-java vendor.oplus.hardware.oplusSensor-V1.0-java vendor.oplus.hardware.stability.oplus_project-V1-java vendor.oplus.hardware.touch-V1-java vendor.oplus.hardware.transmessage-V1-java vendor.oplus.hardware.transmessage-V1.0-java vendor.oplus.hardware.charger-V1.0-java vendor.oplus.hardware.charger-V12-java vendor.oplus.hardware.weaver-V1-java vendor.oplus.hardware.riskdetect-V1-java

PRODUCT_SYSTEM_SERVER_JARS += oplus-ext-interfaces oplus-services
PRODUCT_COPY_FILES += vendor/aospa/target/config/permissions/opencolor-oplus-features.xml:$(TARGET_COPY_OUT_SYSTEM)/etc/permissions/opencolor-oplus-features.xml
PRODUCT_COPY_FILES += vendor/aospa/target/config/preferred-apps/opencolor.xml:$(TARGET_COPY_OUT_PRODUCT)/etc/preferred-apps/opencolor.xml
PRODUCT_COPY_FILES += vendor/aospa/oplus/extension/config_processor_com.android.settings.xml:$(TARGET_COPY_OUT_SYSTEM)/etc/extension/config_processor_com.android.settings.xml
PRODUCT_PACKAGES += oplus-ext-interfaces oplus-services
DEXPREOPT_DISABLED_MODULES += oplus-ext-interfaces oplus-services
DISABLE_DEXPREOPT_CHECK := true

ifneq ($(filter true,$(TARGET_OPLUS_LAUNCHER) $(TARGET_OPLUS_SYSTEMUI) $(TARGET_OPLUS_SETUPWIZARD) $(TARGET_OPLUS_SETTINGS) $(TARGET_OPLUS_PACKAGE_INSTALLER) $(TARGET_OPLUS_FILEMANAGER) $(TARGET_OPLUS_SAFECENTER)),)
PRODUCT_PACKAGES += \
    OpenColorAppFeatureProvider \
    OpenColorSettingsProvider \
    OpenColorPermissions \
    opencolor-heytaplog \
    opencolor-heytaplog.xml \
    libUahPerf_Jni \
    liboplus_compat_jni \
    vendor.oplus.hardware.charger-V1 \
    vendor-oplus-hardware-cryptoeng-V1.0
endif

PRODUCT_PACKAGES += OpenColorDuress

PRODUCT_PACKAGES += \
    OpenColorGboardData \
    opencolor-gboard-apk

ifeq ($(TARGET_OPLUS_SETTINGS),true)
PRODUCT_PACKAGES += OplusSettings OpenColorSettingsSearch
endif

ifeq ($(TARGET_OPLUS_PACKAGE_INSTALLER),true)
PRODUCT_PACKAGES += OplusPackageInstaller
endif

ifeq ($(TARGET_OPLUS_FILEMANAGER),true)
PRODUCT_PACKAGES += OplusFileManager
endif

ifeq ($(TARGET_OPLUS_SAFECENTER),true)
PRODUCT_PACKAGES += OplusSafeCenter
endif

ifeq ($(TARGET_OPLUS_APPS_ALL),true)
$(call inherit-product, vendor/aospa/oplus/apps-all/apps-all.mk)
endif

# TextClassifier
PRODUCT_PACKAGES += \
    libtextclassifier_annotator_en_model \
    libtextclassifier_annotator_universal_model \
    libtextclassifier_actions_suggestions_universal_model \
    libtextclassifier_lang_id_model

# Theme Picker
PRODUCT_PACKAGES += \
    ThemePicker

# WiFi
PRODUCT_PACKAGES += \
    libwpa_client

PRODUCT_VENDOR_MOVE_ENABLED := true
