package com.heytap.statistics;

import android.content.Context;
import com.heytap.statistics.event.BaseEvent;

public final class NearMeStatistics {
    public static boolean isSwitchOn(Context context) {
        return false;
    }

    public static void onBaseEvent(Context context, int code, BaseEvent event) {}

    public static void setOpenId(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {  }

    public static void onCommon(android.content.Context arg0, int arg1, java.lang.String arg2, java.lang.String arg3, java.util.Map arg4) {  }

    public static void initStatistics(android.content.Context arg0) {  }

    public static void onEventEnd(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2) {  }

    public static void onBaseEventEnd(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2) {  }

    public static void onBaseEventStart(android.content.Context arg0, java.lang.String arg1, java.util.Map arg2, java.lang.String arg3) {  }

    public static void setChannel(android.content.Context arg0, java.lang.String arg1) {  }

    public static void startUploadCommonNow(android.content.Context arg0) {  }

    public static void ensureChannel(android.content.Context arg0) {  }

    public static boolean formatCheck(java.lang.String arg0, java.lang.String arg1, int arg2) { return false; }

    public static void onUserAction(android.content.Context arg0, int arg1, int arg2) {  }

    public static void onBaseEvent(android.content.Context arg0, com.heytap.statistics.event.BaseEvent arg1) {  }

    public static void onBaseEventStart(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2) {  }

    public static void onEvent(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, int arg3, long arg4) {  }

    public static void startUpload(android.content.Context arg0) {  }

    public static void setSsoID(android.content.Context arg0, java.lang.String arg1) {  }

    public static void onKVEventStart(android.content.Context arg0, java.lang.String arg1, java.util.Map arg2, java.lang.String arg3) {  }

    public static java.lang.String getChannel(android.content.Context arg0, int arg1) { return ""; }

    public static void onKVEvent(android.content.Context arg0, java.lang.String arg1, java.util.Map arg2, long arg3) {  }

    public static void onError(android.content.Context arg0) {  }

    public static boolean access$000(java.lang.String arg0, java.lang.String arg1, int arg2) { return false; }

    public static void onResume(android.content.Context arg0) {  }

    public static void onKVEventEnd(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2) {  }

    public static void onPause(android.content.Context arg0) {  }

    public static void onEventStart(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2) {  }

    public static com.heytap.statistics.ClientPageVisit sPageVisitAgent = null;

    public static java.util.regex.Pattern EVENTID_PATTERN = null;

    public static com.heytap.statistics.helper.JsonObject sChannel = null;

    public static java.lang.String getOidInfo(android.content.Context arg0) { return ""; }
    public static boolean isCtaCheckPass() { return false; }
    public static void onBaseEventEnd(android.content.Context arg0, java.lang.String arg1) {  }
    public static void onBaseEventStart(android.content.Context arg0, java.lang.String arg1) {  }
    public static void onBaseEventStart(android.content.Context arg0, java.lang.String arg1, java.util.Map arg2) {  }
    public static void onCommon(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.util.Map arg3) {  }
    public static void onDebug(boolean arg0) {  }
    public static void onDownloadAction(android.content.Context arg0, int arg1, java.lang.String arg2, long arg3, long arg4, int arg5, int arg6, int arg7, int arg8, long arg9, java.lang.String arg10, java.lang.String arg11, java.lang.String arg12, java.lang.String arg13, int arg14, java.lang.String arg15, int arg16, int arg17, int arg18) {  }
    public static void onEvent(android.content.Context arg0, java.lang.String arg1) {  }
    public static void onEvent(android.content.Context arg0, java.lang.String arg1, int arg2) {  }
    public static void onEvent(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2) {  }
    public static void onEvent(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, int arg3) {  }
    public static void onEventEnd(android.content.Context arg0, java.lang.String arg1) {  }
    public static void onEventStart(android.content.Context arg0, java.lang.String arg1) {  }
    public static void onKVEvent(android.content.Context arg0, java.lang.String arg1, java.util.Map arg2) {  }
    public static void onKVEventEnd(android.content.Context arg0, java.lang.String arg1) {  }
    public static void onKVEventStart(android.content.Context arg0, java.lang.String arg1, java.util.Map arg2) {  }
    public static void onSpecialAppStart(android.content.Context arg0, int arg1) {  }
    public static void onUserAction(android.content.Context arg0, int arg1) {  }
    public static void removeRegID(android.content.Context arg0) {  }
    public static void removeSsoID(android.content.Context arg0) {  }
    public static void setAppCode(android.content.Context arg0, int arg1) {  }
    public static void setChannel(android.content.Context arg0, int arg1, java.lang.String arg2) {  }
    public static void setCtaCheckPass(android.content.Context arg0, boolean arg1) {  }
    public static void setRegID(android.content.Context arg0, java.lang.String arg1) {  }
    public static void setSwitchOn(android.content.Context arg0, boolean arg1) {  }
    public static void setTimeSwitchOn(android.content.Context arg0, boolean arg1) {  }
    public static void setUUIDForTV(java.lang.String arg0) {  }
    public static int DOWNSTATUS_BEGIN = 0;
    public static int DOWNSTATUS_CANCEL = 0;
    public static int DOWNSTATUS_CONTINUE = 0;
    public static int DOWNSTATUS_DELETE = 0;
    public static int DOWNSTATUS_FAIL = 0;
    public static int DOWNSTATUS_PAUSE = 0;
    public static int DOWNSTATUS_SUCCESS = 0;
    public static int DOWNTYPE_DEFAULT = 0;
    public static int DOWNTYPE_THUNDER = 0;
    public static int STATISTICS_CHARGETYPE_FREE = 0;
    public static int STATISTICS_CHARGETYPE_NOT_FREE = 0;
    public static int STATISTICS_OPAY_DEFAULT = 0;
    public static int STATISTICS_OPAY_POINT = 0;
    public static int STATISTICS_OPAY_TENPAY = 0;
    public static int STATISTICS_OPAY_YEEPAY = 0;
    public static java.lang.String TAG = "";
    public static int VIPCLOSE = 0;
    public static int VIPOPEN = 0;
}
