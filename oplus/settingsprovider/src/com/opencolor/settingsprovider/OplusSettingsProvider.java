package com.opencolor.settingsprovider;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.om.IOverlayManager;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.ServiceManager;
import android.os.UserHandle;
import android.provider.Settings;

import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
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
            if (seedVersion < 40) {
                Settings.Secure.putInt(getContext().getContentResolver(),
                        "hide_navigationbar_enable", 3);
                Settings.Secure.putInt(getContext().getContentResolver(),
                        "navigation_mode", 2);
                Settings.Secure.putInt(getContext().getContentResolver(),
                        "navigation_gesture", 1);
                Settings.Secure.putInt(getContext().getContentResolver(),
                        "opencolor_seed_version", 40);
                enableGestureNavigationOverlay();
            }
            forceSecure("circle_to_search_enable_navi", 1);
            forceSecure("gesture_mistouch_prevention_enable", 0);
            forceSecure("hide_navigationbar_enable", 3);
            forceSecure("navigation_mode", 2);
            forceSecure("navigation_gesture", 1);
            forceSecure("gesture_mistouch_prevention_side_enable", 0);
            forceSecure("key_prevent_mode_strengthen_service", 0);
            forceSecure("circle_to_search_corner_assist_enable", 1);
            forceSecure("circle_to_search_corner_assist_enable_navi", 1);
            forceSecure("live_alert_notification_settings", 1);
            forceSecure("fluid_seeding_enable", 1);
            forceSecure("fluid_seeding_entry_bar", 1);
            forceSecure("fluid_seeding_entry_lockscreen", 1);
            forceSecure("fluid_seeding_notification", 1);
            forceSecure("mini_capsule_switch", 1);
            forceSecure("mini_capsule_battery_switch", 1);
            forceSecure("live_alert_notification", 1);
            forceSecure("mini_capsule_flow_switch", 1);
            forceSecure("mini_capsule_weather_switch", 1);
            forceSecure("mini_capsule_timer_switch", 1);
            forceSecure("mini_capsule_music_switch", 1);
            forceSecure("oplus_aod_show", 1);
            forceSecure("doze_always_on", 1);
            forceSecure("double_tap_to_wake", 1);
            forceSecure("fluid_seeding_notification_default", 1);
            forceSecure("fluid_seeding_enable_wizard", 1);
            forceSecure("mini_capsule_screen_record_switch", 1);
            seedSecureIfNull("lab_mini_capsule_switch", 1);
            forceSecure("blur_switch", 1);
            forceSecure("system_material_blur_enable", 1);
            forceSecure("coui_blur_enable", 1);
            forceGlobal("blur_switch", 1);
            forceGlobal("system_material_blur_enable", 1);
            forceGlobal("coui_blur_enable", 1);
            forceGlobal("disable_window_blurs", 0);
            forceSystem("system_material_blur_enable", 1);
            forceSystem("coui_blur_enable", 1);
            forceSystem("system_material_stroke_enable", 1);
            Settings.System.putString(getContext().getContentResolver(),
                    "separate_noti_and_qs_enable_default", "true");
            seedSystemStringIfNull("separate_noti_and_qs_enable", "true");
            int screenBrightness = Settings.System.getInt(
                    getContext().getContentResolver(), Settings.System.SCREEN_BRIGHTNESS, 97);
            if (screenBrightness <= 0 || screenBrightness > 255) {
                Settings.System.putInt(getContext().getContentResolver(),
                        Settings.System.SCREEN_BRIGHTNESS, 97);
            }
            if (seedVersion < 43) {
                Settings.Secure.putInt(getContext().getContentResolver(),
                        "opencolor_seed_version", 43);
            }
            if (seedVersion < 46) {
                String oplusIme = "com.oplus.keyboard/com.oplus.keyboard.service.ImeService";
                String enabled = Settings.Secure.getString(
                        getContext().getContentResolver(),
                        Settings.Secure.ENABLED_INPUT_METHODS);
                StringBuilder merged = new StringBuilder();
                if (enabled != null && !enabled.isEmpty()) {
                    for (String entry : enabled.split(":")) {
                        if (entry.isEmpty() || entry.startsWith(oplusIme)) {
                            continue;
                        }
                        if (merged.length() > 0) {
                            merged.append(':');
                        }
                        merged.append(entry);
                    }
                }
                if (merged.length() > 0) {
                    merged.append(':');
                }
                merged.append(oplusIme);
                String fallbackIme =
                        "com.google.android.inputmethod.latin/com.android.inputmethod.latin.LatinIME";
                if (!merged.toString().contains(fallbackIme)) {
                    merged.append(':').append(fallbackIme);
                }
                Settings.Secure.putString(getContext().getContentResolver(),
                        Settings.Secure.ENABLED_INPUT_METHODS, merged.toString());
                Settings.Secure.putString(getContext().getContentResolver(),
                        Settings.Secure.DEFAULT_INPUT_METHOD, oplusIme);
                Settings.Secure.putInt(getContext().getContentResolver(),
                        Settings.Secure.SELECTED_INPUT_METHOD_SUBTYPE, -1);
                Settings.Secure.putInt(getContext().getContentResolver(),
                        "opencolor_seed_version", 46);
            }
            if (seedVersion < 49) {
                String gboardIme =
                        "com.google.android.inputmethod.latin/com.android.inputmethod.latin.LatinIME";
                String latinIme =
                        "com.android.inputmethod.latin/com.android.inputmethod.latin.LatinIME";
                String enabledNow = Settings.Secure.getString(
                        getContext().getContentResolver(),
                        Settings.Secure.ENABLED_INPUT_METHODS);
                StringBuilder cleaned = new StringBuilder();
                if (enabledNow != null && !enabledNow.isEmpty()) {
                    for (String entry : enabledNow.split(":")) {
                        if (entry.isEmpty() || entry.startsWith("com.oplus.keyboard/")) {
                            continue;
                        }
                        if (cleaned.length() > 0) {
                            cleaned.append(':');
                        }
                        cleaned.append(entry);
                    }
                }
                if (!cleaned.toString().contains(gboardIme)) {
                    if (cleaned.length() > 0) {
                        cleaned.append(':');
                    }
                    cleaned.append(gboardIme);
                }
                if (!cleaned.toString().contains(latinIme)) {
                    cleaned.append(':').append(latinIme);
                }
                Settings.Secure.putString(getContext().getContentResolver(),
                        Settings.Secure.ENABLED_INPUT_METHODS, cleaned.toString());
                String currentDefault = Settings.Secure.getString(
                        getContext().getContentResolver(),
                        Settings.Secure.DEFAULT_INPUT_METHOD);
                if (currentDefault == null
                        || currentDefault.startsWith("com.oplus.keyboard/")) {
                    Settings.Secure.putString(getContext().getContentResolver(),
                            Settings.Secure.DEFAULT_INPUT_METHOD, gboardIme);
                    Settings.Secure.putInt(getContext().getContentResolver(),
                            Settings.Secure.SELECTED_INPUT_METHOD_SUBTYPE, -1);
                }
                Settings.Secure.putInt(getContext().getContentResolver(),
                        "opencolor_seed_version", 49);
            }
            installGboardIfNeeded();
            String keyguardStyleData = Settings.Secure.getString(
                    getContext().getContentResolver(), "keyguard_style_personality_data");
            if (seedVersion < 43 || keyguardStyleData == null || keyguardStyleData.isEmpty()
                    || !keyguardStyleData.contains("com.oplus.keyguard.clock")) {
                Settings.Secure.putString(getContext().getContentResolver(),
                        "keyguard_style_personality_data", "{\"clockStyleConfig\":\"{\\\"clockStyle\\\":7,\\\"extraMessageType\\\":1,\\\"primaryColor\\\":-1,\\\"coloringType\\\":1,\\\"primaryColorDepthHSL\\\":[0.0,0.0,1.0],\\\"timeFamilyName\\\":\\\"fonts/tunable/OPPODigit00.ttf\\\",\\\"timeFontWeight\\\":703,\\\"timeFontWeightRate\\\":67,\\\"portTimeFontHeight\\\":558,\\\"landTimeFontHeight\\\":500,\\\"darkWallpaperColor\\\":-10277086,\\\"lightWallpaperColor\\\":-17493,\\\"versionCode\\\":0,\\\"showColon\\\":false}\",\"pkg\":\"com.oplus.keyguard.clock.digital\"}");
                Settings.Secure.putInt(getContext().getContentResolver(),
                        "keyguard_style_personality_data_state", 1);
            }
        } catch (Exception ignored) {
        }
        enableComponent("com.android.systemui",
                "com.oplus.systemui.statusbar.seeding.SeedlingCardProvider");
        enableComponent("com.android.systemui",
                "com.oplus.systemui.media.seedling.livealert.MediaLiveAlertProvider");
        enableComponent("com.android.systemui",
                "com.oplus.systemui.seedlingservice.flashlight.FlashlightLiveAlertProvider");
        enableComponent("com.android.systemui",
                "com.oplus.systemui.seedlingservice.baseservice.SeedlingProvider");
        enableComponent("com.oplus.systemui.plugins",
                "com.oplus.systemui.plugins.seedling.plugin.SeedlingPluginService");
        return true;
    }


    private void forceSecure(String key, int value) {
        Settings.Secure.putInt(getContext().getContentResolver(), key, value);
    }

    private void forceGlobal(String key, int value) {
        Settings.Global.putInt(getContext().getContentResolver(), key, value);
    }

    private void forceSystem(String key, int value) {
        Settings.System.putInt(getContext().getContentResolver(), key, value);
    }

    private void enableComponent(String pkg, String cls) {
        try {
            getContext().getPackageManager().setComponentEnabledSetting(
                    new ComponentName(pkg, cls),
                    PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
                    PackageManager.DONT_KILL_APP);
        } catch (Exception ignored) {
        }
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

    private void seedSystemStringIfNull(String key, String value) {
        if (Settings.System.getString(getContext().getContentResolver(), key) == null) {
            Settings.System.putString(getContext().getContentResolver(), key, value);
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

    private void installGboardIfNeeded() {
        new Thread(() -> {
            try {
                PackageManager pm = getContext().getPackageManager();
                try {
                    pm.getPackageInfo("com.google.android.inputmethod.latin", 0);
                    Settings.Secure.putInt(getContext().getContentResolver(),
                            "opencolor_gboard_installed", 1);
                    return;
                } catch (PackageManager.NameNotFoundException ignored) {
                }
                if (Settings.Secure.getInt(getContext().getContentResolver(),
                        "opencolor_gboard_installed", 0) == 1) {
                    return;
                }
                File apk = new File("/product/etc/opencolor/Gboard.apk");
                if (!apk.exists()) {
                    return;
                }
                PackageInstaller installer = pm.getPackageInstaller();
                PackageInstaller.SessionParams params = new PackageInstaller.SessionParams(
                        PackageInstaller.SessionParams.MODE_FULL_INSTALL);
                params.setAppPackageName("com.google.android.inputmethod.latin");
                int sessionId = installer.createSession(params);
                try (PackageInstaller.Session session = installer.openSession(sessionId);
                        FileInputStream in = new FileInputStream(apk);
                        OutputStream out = session.openWrite("Gboard.apk", 0, apk.length())) {
                    byte[] buffer = new byte[65536];
                    int read;
                    while ((read = in.read(buffer)) > 0) {
                        out.write(buffer, 0, read);
                    }
                    session.fsync(out);
                    Intent intent = new Intent("com.opencolor.GBOARD_INSTALL_RESULT");
                    intent.setPackage(getContext().getPackageName());
                    PendingIntent pending = PendingIntent.getBroadcast(getContext(), sessionId,
                            intent, PendingIntent.FLAG_UPDATE_CURRENT
                                    | PendingIntent.FLAG_MUTABLE);
                    session.commit(pending.getIntentSender());
                    Settings.Secure.putInt(getContext().getContentResolver(),
                            "opencolor_gboard_installed", 1);
                }
            } catch (Exception ignored) {
            }
        }).start();
    }
}
