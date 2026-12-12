package com.oplus.inner.content.res;

import android.content.res.Resources;

public final class ResourcesWrapper {
    public static float getCompatApplicationScale(Resources resources) {
        return resources.getCompatibilityInfo().applicationScale;
    }

    public static boolean getThemeChanged(Resources resources) {
        return false;
    }

    public static void setIsThemeChanged(Resources resources, boolean changed) {}
}
