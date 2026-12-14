package com.oplus.statistics;

import android.content.Context;
import java.util.Map;

public final class OplusTrack {
    private static final OplusTrack INSTANCE = new OplusTrack();

    private OplusTrack() {}

    public static void init(Context context, OTrackConfig config) {}

    public static boolean onCommon(Context context, String event, String key, String value,
            Map map) {
        return false;
    }

    private static final java.lang.String CLIENT_START = "ClientStart";

    private static final java.util.regex.Pattern EVENTID_PATTERN = null;

    private static final int FIREWALL_LIMIT = 120;

    private static final long FIREWALL_LIMIT_TIME = 120000L;

    public static final int FLAG_SEND_TO_ATOM = 2;

    public static final int FLAG_SEND_TO_DCS = 1;

    private static final int MAX_EVENT_COUNT = 10000;

    private static final int MIN_EVENT_COUNT = 1;

    private static final java.lang.String TAG = "OplusTrack";

    public static final java.util.regex.Pattern a = null;

    public static final com.oplus.statistics.agent.PageVisitAgent b = null;

    public static final com.oplus.statistics.strategy.RequestFireWall c = null;

    public static transient com.oplus.statistics.StatisticsExceptionHandler d;

    private static transient com.oplus.statistics.StatisticsExceptionHandler sExceptionHandler;

    private static final com.oplus.statistics.strategy.RequestFireWall sFireWall = null;

    private static final com.oplus.statistics.agent.PageVisitAgent sPageVisitAgent = null;

    public static java.lang.String A(java.lang.String arg0) {
        return "";
    }

    public static java.lang.String B(com.oplus.statistics.data.SettingKeyDataBean arg0) {
        return "";
    }

    public static void C(android.content.Context arg0, com.oplus.statistics.data.PeriodDataBean arg1) {
    }

    public static java.lang.String D() {
        return "";
    }

    public static java.lang.String E(java.lang.String arg0) {
        return "";
    }

    public static java.lang.String a(java.lang.String arg0, java.lang.String arg1) {
        return "";
    }

    public static java.lang.String b() {
        return "";
    }

    public static java.lang.String c(int arg0, int arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4) {
        return "";
    }

    public static java.lang.String d(com.oplus.statistics.data.CommonBean arg0, int arg1) {
        return "";
    }

    public static java.lang.String e() {
        return "";
    }

    public static java.lang.String f() {
        return "";
    }

    private static boolean formatCheck(java.lang.String arg0, java.lang.String arg1, int arg2) {
        return false;
    }

    public static java.lang.String g() {
        return "";
    }

    public static OplusTrack getInstance(String appId) {
        return INSTANCE;
    }

    public static java.lang.String h(android.content.Context arg0, boolean arg1) {
        return "";
    }

    public static java.lang.String i(java.lang.String arg0, java.lang.String arg1) {
        return "";
    }

    public static void init(android.content.Context arg0) {
    }

    public void init(android.content.Context arg0, com.oplus.statistics.OTrackConfig arg1, boolean arg2) {
    }

    public static void init(android.content.Context arg0, java.lang.String arg1, com.oplus.statistics.OTrackConfig arg2) {
    }

    public static boolean isSupportStaticData(android.content.Context arg0) {
        return false;
    }

    public static java.lang.String j() {
        return "";
    }

    public static java.lang.String k() {
        return "";
    }

    public static java.lang.String l(java.lang.String arg0) {
        return "";
    }

    private static java.lang.String lambda$formatCheck$27() {
        return "";
    }

    private static java.lang.String lambda$formatCheck$28() {
        return "";
    }

    private static java.lang.String lambda$formatCheck$29() {
        return "";
    }

    private static java.lang.String lambda$formatCheck$30() {
        return "";
    }

    private static java.lang.String lambda$init$0() {
        return "";
    }

    private static java.lang.String lambda$onCommon$1(com.oplus.statistics.data.CommonBean arg0, int arg1) {
        return "";
    }

    private static void lambda$onCommon$2(com.oplus.statistics.data.CommonBean arg0) {
    }

    private static void lambda$onCommon$3(com.oplus.statistics.data.CommonBean arg0) {
    }

    private static java.lang.String lambda$onDebug$22(android.content.Context arg0, boolean arg1) {
        return "";
    }

    private static java.lang.String lambda$onDynamicEvent$13(int arg0, int arg1) {
        return "";
    }

    private static java.lang.String lambda$onError$21() {
        return "";
    }

    private static java.lang.String lambda$onEventEnd$11(java.lang.String arg0, java.lang.String arg1) {
        return "";
    }

    private static java.lang.String lambda$onEventEnd$12(java.lang.String arg0) {
        return "";
    }

    private static java.lang.String lambda$onEventStart$10(java.lang.String arg0) {
        return "";
    }

    private static java.lang.String lambda$onEventStart$9(java.lang.String arg0, java.lang.String arg1) {
        return "";
    }

    private static java.lang.String lambda$onKVEventEnd$16(java.lang.String arg0, java.lang.String arg1) {
        return "";
    }

    private static java.lang.String lambda$onKVEventEnd$18(java.lang.String arg0) {
        return "";
    }

    private static java.lang.String lambda$onKVEventStart$15(java.lang.String arg0, java.lang.String arg1, java.util.Map arg2) {
        return "";
    }

    private static java.lang.String lambda$onKVEventStart$17(java.lang.String arg0) {
        return "";
    }

    private static java.lang.String lambda$onPause$19() {
        return "";
    }

    private static java.lang.String lambda$onResume$20() {
        return "";
    }

    private static java.lang.String lambda$onSettingKeyUpdate$6(com.oplus.statistics.data.SettingKeyDataBean arg0) {
        return "";
    }

    private static java.lang.String lambda$onSettingKeyUpdate$7() {
        return "";
    }

    private static java.lang.String lambda$onSpecialAppStart$8(int arg0) {
        return "";
    }

    private static java.lang.String lambda$onStaticDataUpdate$4(com.oplus.statistics.data.PeriodDataBean arg0) {
        return "";
    }

    private static void lambda$onStaticDataUpdate$5(android.content.Context arg0, com.oplus.statistics.data.PeriodDataBean arg1) {
    }

    private static java.lang.String lambda$onStaticEvent$14(int arg0, int arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4) {
        return "";
    }

    private static java.lang.String lambda$removeSsoID$26() {
        return "";
    }

    private static java.lang.String lambda$setDebug$23(boolean arg0) {
        return "";
    }

    private static java.lang.String lambda$setSessionTimeOut$24(int arg0) {
        return "";
    }

    private static java.lang.String lambda$setSsoID$25(java.lang.String arg0) {
        return "";
    }

    public static java.lang.String m(java.lang.String arg0) {
        return "";
    }

    public static java.lang.String n() {
        return "";
    }

    public static java.lang.String o(java.lang.String arg0, java.lang.String arg1, java.util.Map arg2) {
        return "";
    }

    public static boolean onCommon(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.util.Map arg3) {
        return false;
    }

    public static boolean onCommon(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.util.Map arg3, int arg4) {
        return false;
    }

    public static boolean onCommon(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.util.Map arg3, int arg4, int arg5) {
        return false;
    }

    public static boolean onCommon(com.oplus.statistics.data.CommonBean arg0) {
        return false;
    }

    public static boolean onCommon(com.oplus.statistics.data.CommonBean arg0, int arg1) {
        return false;
    }

    public static boolean onCommonBatch(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.util.List arg4, int arg5) {
        return false;
    }

    public static boolean onCommonBatch(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.util.List arg3, int arg4) {
        return false;
    }

    public static void onDebug(android.content.Context arg0, boolean arg1) {
    }

    public static void onDynamicEvent(android.content.Context arg0, int arg1, int arg2, java.util.Map arg3, java.util.Map arg4) {
    }

    public static void onError(android.content.Context arg0) {
    }

    public static void onEventEnd(android.content.Context arg0, java.lang.String arg1) {
    }

    public static void onEventEnd(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2) {
    }

    public static void onEventStart(android.content.Context arg0, java.lang.String arg1) {
    }

    public static void onEventStart(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2) {
    }

    public static void onKVEventEnd(android.content.Context arg0, java.lang.String arg1) {
    }

    public static void onKVEventEnd(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2) {
    }

    public static void onKVEventStart(android.content.Context arg0, java.lang.String arg1, java.util.Map arg2) {
    }

    public static void onKVEventStart(android.content.Context arg0, java.lang.String arg1, java.util.Map arg2, java.lang.String arg3) {
    }

    public static void onPause(android.content.Context arg0) {
    }

    public static void onResume(android.content.Context arg0) {
    }

    public static void onSettingKeyUpdate(android.content.Context arg0, com.oplus.statistics.data.SettingKeyDataBean arg1) {
    }

    public static void onSettingKeyUpdate(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.util.List arg3) {
    }

    public static boolean onSpecialAppStart(android.content.Context arg0, int arg1) {
        return false;
    }

    public static void onStaticDataUpdate(android.content.Context arg0, com.oplus.statistics.data.PeriodDataBean arg1) {
    }

    public static void onStaticDataUpdate(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.util.Map arg3) {
    }

    public static void onStaticEvent(android.content.Context arg0, int arg1, int arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, java.util.Map arg6) {
    }

    public static java.lang.String p(int arg0) {
        return "";
    }

    public static java.lang.String q(com.oplus.statistics.data.PeriodDataBean arg0) {
        return "";
    }

    public static void r(com.oplus.statistics.data.CommonBean arg0) {
    }

    public static void removeSsoID(android.content.Context arg0) {
    }

    public static java.lang.String s(boolean arg0) {
        return "";
    }

    public static void setDebug(boolean arg0) {
    }

    public static void setSessionTimeOut(android.content.Context arg0, int arg1) {
    }

    public static void setSsoID(android.content.Context arg0, java.lang.String arg1) {
    }

    public static java.lang.String t(int arg0) {
        return "";
    }

    public static java.lang.String u() {
        return "";
    }

    public static void v(com.oplus.statistics.data.CommonBean arg0) {
    }

    public static java.lang.String w(java.lang.String arg0, java.lang.String arg1) {
        return "";
    }

    public static java.lang.String x() {
        return "";
    }

    public static java.lang.String y(java.lang.String arg0) {
        return "";
    }

    public static java.lang.String z(int arg0, int arg1) {
        return "";
    }
}
