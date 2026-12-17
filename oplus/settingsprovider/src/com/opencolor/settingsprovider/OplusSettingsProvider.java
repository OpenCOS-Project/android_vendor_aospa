package com.opencolor.settingsprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.om.IOverlayManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.ServiceManager;
import android.os.UserHandle;
import android.provider.Settings;

import java.io.File;
import java.io.FileNotFoundException;

public final class OplusSettingsProvider extends ContentProvider {
    @Override
    public boolean onCreate() {
        try {
            Settings.Secure.putInt(getContext().getContentResolver(),
                    "oplus_customize_systemui_qs_tile", 1);
            Settings.Secure.putInt(getContext().getContentResolver(),
                    "oplus_screen_pinning_gesture", 0);
            int seedVersion = Settings.Secure.getInt(getContext().getContentResolver(),
                    "opencolor_seed_version", 0);
            if (seedVersion < 36 && enableGestureNavigationOverlay()) {
                Settings.Secure.putInt(getContext().getContentResolver(),
                        "hide_navigationbar_enable", 1);
                Settings.Secure.putInt(getContext().getContentResolver(),
                        "navigation_mode", 2);
                Settings.Secure.putInt(getContext().getContentResolver(),
                        "opencolor_seed_version", 36);
            }
            seedSecureIfNull("live_alert_notification_settings", 1);
            seedSecureIfNull("fluid_seeding_enable", 1);
            seedSecureIfNull("fluid_seeding_entry_bar", 1);
            seedSecureIfNull("fluid_seeding_entry_lockscreen", 1);
            seedSecureIfNull("fluid_seeding_notification", 1);
            seedSecureIfNull("mini_capsule_switch", 1);
            seedSecureIfNull("mini_capsule_battery_switch", 1);
            seedSecureIfNull("live_alert_notification", 1);
            seedSecureIfNull("oplus_aod_show", 1);
            seedSecureIfNull("fluid_seeding_notification_default", 1);
            seedSecureIfNull("fluid_seeding_enable_wizard", 1);
            seedSecureIfNull("mini_capsule_screen_record_switch", 1);
            seedSecureIfNull("lab_mini_capsule_switch", 1);
            seedSecureIfNull("blur_switch", 1);
            seedSecureIfNull("system_material_blur_enable", 1);
            seedSecureIfNull("coui_blur_enable", 1);
            seedGlobalIfNull("blur_switch", 1);
            seedGlobalIfNull("system_material_blur_enable", 1);
            seedGlobalIfNull("coui_blur_enable", 1);
        } catch (Exception ignored) {
        }
        return true;
    }

    private boolean enableGestureNavigationOverlay() {
        try {
            IOverlayManager overlayManager = IOverlayManager.Stub.asInterface(
                    ServiceManager.getService("overlay"));
            return overlayManager != null && overlayManager.setEnabledExclusiveInCategory(
                    "com.android.internal.systemui.navbar.gestural",
                    UserHandle.USER_SYSTEM);
        } catch (Exception e) {
            return false;
        }
    }

    private void seedSecureIfNull(String key, int value) {
        if (Settings.Secure.getString(getContext().getContentResolver(), key) == null) {
            Settings.Secure.putInt(getContext().getContentResolver(), key, value);
        }
    }

    private void seedGlobalIfNull(String key, int value) {
        if (Settings.Global.getString(getContext().getContentResolver(), key) == null) {
            Settings.Global.putInt(getContext().getContentResolver(), key, value);
        }
    }

    private static int getParameter(Uri uri, String name) {
        try {
            return Integer.parseInt(uri.getQueryParameter(name));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    @Override
    public ParcelFileDescriptor openFile(Uri uri, String mode) throws FileNotFoundException {
        String path = uri.getPath();
        if (path == null || path.length() < 2 || !path.startsWith("/") || path.contains("..")) {
            throw new FileNotFoundException("Invalid settings path");
        }
        int userId = getParameter(uri, "ParamsUserId");
        int type = getParameter(uri, "ParamsType");
        File root = getContext().createDeviceProtectedStorageContext().getFilesDir();
        File file = new File(root, "oplus-settings/" + userId + "/" + type + path);
        int flags = ParcelFileDescriptor.parseMode("w".equals(mode) ? "wt" : mode);
        if ((flags & ParcelFileDescriptor.MODE_CREATE) != 0) {
            File parent = file.getParentFile();
            if (!parent.mkdirs() && !parent.isDirectory()) {
                throw new FileNotFoundException("Cannot create settings directory");
            }
        }
        return ParcelFileDescriptor.open(file, flags);
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        getContext().getContentResolver().notifyChange(uri, null);
        return 0;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs,
            String sortOrder) {
        return null;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public String getType(Uri uri) {
        return null;
    }
}
