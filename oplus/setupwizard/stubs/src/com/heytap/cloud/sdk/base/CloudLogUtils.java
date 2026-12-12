package com.heytap.cloud.sdk.base;

import android.util.Log;

public final class CloudLogUtils {
    private CloudLogUtils() {}

    public static void d(String tag, String message) {
        Log.d(tag, message);
    }

    public static void e(String tag, String message) {
        Log.e(tag, message);
    }

    public static void i(String tag, String message) {
        Log.i(tag, message);
    }

    public static void w(String tag, String message, Throwable throwable) {
        Log.w(tag, message, throwable);
    }
}
