package com.oplus.inner.os;

import android.app.ActivityThread;
import android.app.Application;
import android.os.PowerManager;

public final class PowerManagerWrapper {
    private static PowerManager manager() {
        Application application = ActivityThread.currentApplication();
        return application == null ? null : application.getSystemService(PowerManager.class);
    }

    public static int getRealMaximumScreenBrightnessSetting() {
        PowerManager power = manager();
        return power == null ? 0 : power.getMaximumScreenBrightnessSetting();
    }

    public static int getRealMinimumScreenBrightnessSetting() {
        PowerManager power = manager();
        return power == null ? 0 : power.getMinimumScreenBrightnessSetting();
    }

    public static boolean getDisplayAodStatus(PowerManager power) {
        return false;
    }

    public static void wakeUp(PowerManager power, long time, String reason) {
        power.wakeUp(time, reason);
    }
}
