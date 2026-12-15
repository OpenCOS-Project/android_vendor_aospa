ifeq (aospa_hiphi,$(TARGET_PRODUCT))

TARGET_BOOT_ANIMATION_ZIP := vendor/aospa/prebuilt/bootanimation/bootanimation.zip

PRODUCT_COPY_FILES += vendor/aospa/prebuilt/bootanimation/rbootanimation.zip:$(TARGET_COPY_OUT_PRODUCT)/media/rbootanimation.zip

TARGET_OPLUS_LAUNCHER := true
TARGET_OPLUS_SYSTEMUI := true
TARGET_OPLUS_SETUPWIZARD := true
TARGET_OPLUS_SETTINGS := true
TARGET_OPLUS_PACKAGE_INSTALLER := true
TARGET_OPLUS_FILEMANAGER := true
TARGET_OPLUS_SAFECENTER := true
TARGET_OPLUS_CAMERA := true
TARGET_OPLUS_APPS_ALL := true

include vendor/aospa/oplus/assets/assets.mk

$(call inherit-product, $(SRC_TARGET_DIR)/product/core_64_bit_only.mk)
$(call inherit-product, $(SRC_TARGET_DIR)/product/aosp_base_telephony.mk)
$(call inherit-product, device/motorola/hiphi/device.mk)
$(call inherit-product, vendor/aospa/target/product/aospa-target.mk)

PRODUCT_BRAND := motorola
PRODUCT_DEVICE := hiphi
PRODUCT_MANUFACTURER := motorola
PRODUCT_MODEL := motorola edge 30 pro
PRODUCT_NAME := aospa_hiphi

PRODUCT_GMS_CLIENTID_BASE := android-motorola

TARGET_USES_BLUR := true

PRODUCT_BUILD_PROP_OVERRIDES += \
    DeviceProduct=hiphi_g

endif
