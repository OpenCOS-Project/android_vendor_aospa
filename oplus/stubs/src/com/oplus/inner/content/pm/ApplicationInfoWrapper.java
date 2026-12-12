package com.oplus.inner.content.pm;

import android.content.pm.ApplicationInfo;

public final class ApplicationInfoWrapper {
    public static boolean isSystemApp(ApplicationInfo info) {
        return info != null && (info.flags & ApplicationInfo.FLAG_SYSTEM) != 0;
    }

    public static String getBaseCodePath(ApplicationInfo info) {
        return info.getBaseCodePath();
    }

    public static int getVersionCode(ApplicationInfo info) {
        return (int) info.longVersionCode;
    }

    public static int getOplusFreezeState(ApplicationInfo info) {
        return 0;
    }

    public static void setOplusFreezeState(ApplicationInfo info, int state) {}
}
