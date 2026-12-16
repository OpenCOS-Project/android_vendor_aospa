package com.oplus.drs.statistics;

public class OplusTrack {
    private static final OplusTrack INSTANCE = new OplusTrack();
    public OplusTrack() { }

    public static com.oplus.drs.statistics.OplusTrack getInstance(java.lang.String arg0) { return INSTANCE; }
    public boolean onCommon(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.util.Map arg3) { return false; }
    public void init(android.content.Context arg0, com.oplus.drs.statistics.OTrackConfig arg1, boolean arg2) {  }
    public boolean onCommon(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.util.Map arg4) { return false; }
    public void init(android.content.Context arg0, boolean arg1) {  }
    public static void onDebug(android.content.Context arg0, java.lang.String arg1, boolean arg2) {  }
    public void onDynamicEvent(android.content.Context arg0, int arg1, int arg2, java.util.Map arg3, java.util.Map arg4) {  }
    public void onEventEnd(android.content.Context arg0, java.lang.String arg1) {  }
    public void onEventEnd(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2) {  }
    public void onEventStart(android.content.Context arg0, java.lang.String arg1) {  }
    public void onKVEventEnd(android.content.Context arg0, java.lang.String arg1) {  }
    public void onKVEventEnd(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2) {  }
    public void onKVEventStart(android.content.Context arg0, java.lang.String arg1, java.util.Map arg2) {  }
    public void onKVEventStart(android.content.Context arg0, java.lang.String arg1, java.util.Map arg2, java.lang.String arg3) {  }
    public void onStaticEvent(android.content.Context arg0, int arg1, int arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, java.util.Map arg6) {  }
    public void onEventStart(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2) {  }
    public void onSettingKeyUpdate(android.content.Context arg0, com.oplus.drs.statistics.data.SettingKeyDataBean arg1) {  }
    public void onStaticDataUpdate(android.content.Context arg0, com.oplus.drs.statistics.data.PeriodDataBean arg1) {  }
    public static void setDebug(boolean arg0) {  }
    public void onPause(android.content.Context arg0) {  }
    public void onResume(android.content.Context arg0) {  }
    public boolean onCommon(com.oplus.drs.statistics.data.CommonBean arg0, int arg1) { return false; }
    public boolean onCommonBatch(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.util.List arg3, int arg4) { return false; }
    public boolean onCommon(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.util.Map arg3, int arg4) { return false; }
    public static void onError(android.content.Context arg0, java.lang.String arg1) {  }
    public void onStaticDataUpdate(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.util.Map arg3) {  }
    public boolean isSupportStaticData(android.content.Context arg0) { return false; }
    public boolean onCommon(com.oplus.drs.statistics.data.CommonBean arg0) { return false; }
    public boolean onCommonBatch(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.util.List arg4, int arg5) { return false; }
    public static void setSessionTimeOut(android.content.Context arg0, int arg1) {  }
    public boolean onCommon(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.util.Map arg3, int arg4, int arg5) { return false; }
    public void onSettingKeyUpdate(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.util.List arg3) {  }
    public boolean onSpecialAppStart(android.content.Context arg0) { return false; }
    public static void removeSsoID(android.content.Context arg0) {  }
    public static void setSsoID(android.content.Context arg0, java.lang.String arg1) {  }
    public static int FLAG_SEND_TO_DCS = 0;
    public static int FLAG_SEND_TO_ATOM = 0;
    public java.lang.String a = "";
    public static java.util.regex.Pattern b;
    public static int c = 0;
    public static long d = 0;
    public static java.util.concurrent.ConcurrentHashMap h;
    public void a(com.oplus.drs.statistics.data.CommonBean arg0, int arg1) {  }
    public static boolean b(java.lang.String arg0, java.lang.String arg1) { return false; }
    public static java.lang.String c(com.oplus.drs.statistics.data.CommonBean arg0) { return ""; }
    public static void d(java.lang.String arg0, java.lang.String arg1) {  }
    public OplusTrack(java.lang.String arg0) { }
    public java.lang.String access$000(com.oplus.drs.statistics.OplusTrack arg0) { return ""; }
    public java.lang.String a(com.oplus.drs.statistics.OplusTrack arg0) { return ""; }
    public java.lang.String appCode = "";
    public java.util.regex.Pattern EVENTID_PATTERN;
    public java.util.Map instanceCache;
    public void dumpEventIfEnabled(com.oplus.drs.statistics.data.CommonBean arg0, int arg1) {  }
    public boolean formatCheck(java.lang.String arg0, java.lang.String arg1, int arg2) { return false; }
    public java.lang.String getLogMapForDump(com.oplus.drs.statistics.data.CommonBean arg0) { return ""; }
    public void logDumpInLines(java.lang.String arg0, java.lang.String arg1) {  }
    public long sDumpEventEnabledCheckTime = 0;
    public int sDumpEventEnabledState = 0;
    public boolean isDumpEventEnabled(android.content.Context arg0) { return false; }
    public void b(com.oplus.drs.statistics.data.CommonBean arg0, int arg1) {  }
    public java.lang.String d(com.oplus.drs.statistics.data.CommonBean arg0) { return ""; }
    public boolean c(java.lang.String arg0, java.lang.String arg1, int arg2) { return false; }
    public boolean e(android.content.Context arg0) { return false; }
    public void f(java.lang.String arg0, java.lang.String arg1) {  }
    public java.lang.String CLIENT_START = "";
    public java.lang.String DUMP_ANDROID_LOG_TAG = "";
    public int FIREWALL_LIMIT = 0;
    public long FIREWALL_LIMIT_TIME = 0;
    public int LOG_DUMP_CHUNK_PREFIX_RESERVE = 0;
    public int LOG_DUMP_LINE_MAX = 0;
    public int MAX_EVENT_COUNT = 0;
    public int MIN_EVENT_COUNT = 0;
    public long SETTINGS_DUMP_CHECK_INTERVAL_MS = 0;
    public java.lang.String SETTINGS_DUMP_EVENT_KEY = "";
    public java.lang.String TAG = "";
    public boolean a(java.lang.String arg0, java.lang.String arg1) { return false; }
    public java.util.concurrent.ConcurrentHashMap f;
    public int e = 0;
    public int g = 0;
    public java.lang.String i = "";
    public long j = 0;
    public int k = 0;
    public long l = 0;
    public java.lang.String m = "";
    public int n = 0;
    public int o = 0;
    public java.util.Map s;
    public boolean b(java.lang.String arg0, java.lang.String arg1, int arg2) { return false; }
    public void O8〇oO8〇88(com.oplus.drs.statistics.data.CommonBean arg0, int arg1) {  }
    public java.lang.String 〇O8(com.oplus.drs.statistics.data.CommonBean arg0) { return ""; }
    public boolean 〇Ooo(java.lang.String arg0, java.lang.String arg1) { return false; }
    public void 〇o0〇o0(java.lang.String arg0, java.lang.String arg1) {  }
    public java.lang.String O8〇oO8〇88 = "";
    public int 〇O8 = 0;
    public java.util.regex.Pattern 〇Ooo;
    public long 〇o0〇o0 = 0;
    public java.util.concurrent.ConcurrentHashMap 〇o〇0O〇0O;
    public boolean c(java.lang.String arg0, java.lang.String arg1) { return false; }
    public void e(java.lang.String arg0, java.lang.String arg1) {  }
    public boolean formatCheck(java.lang.String arg0, java.lang.String arg1) { return false; }
}
