package com.oplus.inner.os;

import android.os.SystemProperties;

public final class SystemPropertiesWrapper {
    public static void set(String key, String value) {
        SystemProperties.set(key, value);
    }
}
