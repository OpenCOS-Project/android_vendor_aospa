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

    public static void d(java.lang.String arg0, java.lang.String arg1, java.lang.Exception arg2) {  }

    public static void print(int arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {  }

    public static void print(int arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.Exception arg4) {  }

    public static void w(java.lang.String arg0, java.lang.String arg1) {  }

    public static boolean DEBUG_THREAD = false;

    public static boolean sQeAssert = false;

    public static boolean sVerbose = false;

    public static boolean DEBUG_DATA_COLLECTION = false;

    public static boolean sDebug = false;

    public static void d(java.lang.String arg0, java.lang.String arg1, java.lang.Object[] arg2) {  }
    public static void detailE(java.lang.String arg0, java.lang.String arg1) {  }
    public static void detailI(java.lang.String arg0, java.lang.String arg1) {  }
    public static void dump(java.io.PrintWriter arg0, java.lang.String[] arg1) {  }
    public static void e(java.lang.String arg0, java.lang.String arg1, java.lang.Throwable arg2) {  }
    public static void updatePrintLogFlag(boolean arg0) {  }
    public static void v(java.lang.String arg0, java.lang.String arg1) {  }
    public static java.lang.String HEAD_ROOT = "";
    public static byte LOG_LEVEL_DEBUG = 0;
    public static byte LOG_LEVEL_ERROR = 0;
    public static byte LOG_LEVEL_INFO = 0;
    public static byte LOG_LEVEL_VERBOSE = 0;
    public static byte LOG_LEVEL_WARN = 0;
    public static boolean sLogOn = false;
}
