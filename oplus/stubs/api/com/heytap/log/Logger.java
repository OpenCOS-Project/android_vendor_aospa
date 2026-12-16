package com.heytap.log;

import android.content.Context;

import com.heytap.log.config.DynConfigManager;
import com.heytap.log.config.MultiConfigManager;
import com.heytap.log.core.LoganConfig;
import com.heytap.log.dto.TraceConfigDto;
import com.heytap.log.nx.obus.StatisticsManager;
import com.heytap.log.nx.obus.TaskStatisicsBean;
import com.heytap.log.strategy.KitConfigHelper;
import com.heytap.log.uploader.UploadManager;

import java.io.File;

public final class Logger {
    private static final ISimpleLog SILENT = (tag, message) -> {};
    private Settings mSettings;
    private boolean mDebug;

    public Logger() {}

    public ISimpleLog getSimpleLog() { return SILENT; }
    public void init(Settings settings) { mSettings = settings; }
    public void setDebug(boolean enabled) { mDebug = enabled; }
    public boolean isDebug() { return mDebug; }
    public void debug(String tag, String message) {}
    public void flush(boolean force) {}
    public void exit() {}
    public void quit() {}
    public void closeCollects() {}
    public void initCollects() {}
    public void deleteLogFile() {}
    public File[] getAllFiles() { return new File[0]; }
    public String getBaseInfo() { return ""; }
    public Context getContext() { return mSettings != null ? mSettings.getContext() : null; }
    public Settings getLogConfig() { return mSettings; }
    public int getSecQueueSize() { return 0; }
    public void setSecQueueSize(int size) {}
    public void disSecQueueSize() {}
    public void inSecQueueSize() {}
    public boolean isPrint() { return false; }
    public void setLogPrint(boolean enabled) {}
    public void setProcessName(String name) {}
    public void setFlushCallback(Settings.IFlushCallback callback) {}
    public Settings.IFlushCallback getFlushCallback() { return null; }
    public void setReporterListener(UploadManager.ReportUploaderListener listener) {}
    public void setUploaderListener(UploadManager.UploaderListener listener) {}
    public void checkOPushDataContent(String content) {}
    public void checkMultiUploadForCdnSilent(String name,
            UploadManager.UploadCheckerForCdnListener listener) {}
    public void innerCheckMultiUploadForCdn(String name) {}
    public void updateLogConfig(String config) {}
    public void initObus(Context context) {}
    public void reportUpload(int code, String name,
            UploadManager.ReportUploaderListener listener) {}
    public void reportUpload(String a, String b, long c, long d, boolean e, String f,
            String g, String h, String i) {}
    public void uploadMulti(String a, String b, long c, long d, boolean e, String f,
            UploadManager.UploaderListener listener) {}
    public void innerMultiUpload(TraceConfigDto dto, boolean force) {}
    public void reportStatistic(Context context, String name, TaskStatisicsBean bean) {}
    public Builder newBuilder() { return new Builder(); }
    public LoganConfig getConfig() { return new LoganConfig(); }
    public DynConfigManager getDynConfigManager() { return new DynConfigManager(); }
    public KitConfigHelper getKitStrategyHelper() { return new KitConfigHelper(); }
    public MultiConfigManager getMultiConfMgr() { return new MultiConfigManager(); }
    public StatisticsManager getStatisticsManager() { return new StatisticsManager(); }
    public UploadManager getUploadManager() { return new UploadManager(); }

    public static final class Builder {
        public Logger build() { return new Logger(); }
    
    public java.lang.String createPathWithProcessName(android.content.Context arg0, java.lang.String arg1) { return ""; }

    public com.heytap.log.Settings mSettings = null;

    public com.heytap.log.Logger.Builder consoleLogLevel(int arg0) { return this; }
    public com.heytap.log.Logger create(android.content.Context arg0) { return null; }
    public com.heytap.log.Logger.Builder fileExpireDays(int arg0) { return this; }
    public com.heytap.log.Logger.Builder fileLogLevel(int arg0) { return this; }
    public com.heytap.log.Logger.Builder logFilePath(java.lang.String arg0) { return this; }
    public com.heytap.log.Logger.Builder logNamePrefix(java.lang.String arg0) { return this; }
    public com.heytap.log.Logger.Builder mmapCacheDir(java.lang.String arg0) { return this; }
    public com.heytap.log.Logger.Builder setFirstCacheSize(int arg0) { return this; }
    public com.heytap.log.Logger.Builder setIFlushCallback(com.heytap.log.Settings.IFlushCallback arg0) { return this; }
    public com.heytap.log.Logger.Builder setImeiProvider(com.heytap.log.Settings.IImeiProvider arg0) { return this; }
    public com.heytap.log.Logger.Builder setNxClient(com.heytap.log.nx.http.INxHttpClient arg0) { return this; }
    public com.heytap.log.Logger.Builder setOpenIdProvider(com.heytap.log.Settings.IOpenIdProvider arg0) { return this; }
    public com.heytap.log.Logger.Builder setProcessName(java.lang.String arg0) { return this; }
    public com.heytap.log.Logger.Builder setRegion(java.lang.String arg0) { return this; }
    public com.heytap.log.Logger.Builder setTimerCheckParam(com.heytap.log.core.bean.TimerCheckParam arg0) { return this; }
    public com.heytap.log.Logger.Builder setTracePkg(java.lang.String arg0) { return this; }
}

    public void a(java.lang.String arg0) {  }

    public void a(java.lang.String arg0, java.lang.String arg1) {  }

    public void a(java.lang.String arg0, java.lang.String arg1, java.util.HashMap arg2) {  }

    public static android.content.Context access$000(com.heytap.log.Logger arg0) { return null; }

    public static com.heytap.log.Settings access$100(com.heytap.log.Logger arg0) { return null; }

    public static com.heytap.log.uploader.UploadManager access$200(com.heytap.log.Logger arg0) { return null; }

    public static com.heytap.log.config.MultiConfigManager access$400(com.heytap.log.Logger arg0) { return null; }

    public void b(java.lang.String arg0, java.lang.String arg1) {  }

    public void c(java.lang.String arg0, java.lang.String arg1) {  }


    public void d(java.lang.String arg0, java.lang.String arg1) {  }

    public void e() {  }

    public void e(java.lang.String arg0, java.lang.String arg1) {  }

    public void f(boolean arg0) {  }

    public android.content.Context g() { return null; }

    public com.heytap.log.Settings h() { return null; }

    public void h(java.lang.String arg0, java.lang.String arg1) {  }

    public void i(com.heytap.log.Settings arg0) {  }

    public void i(java.lang.String arg0, java.lang.String arg1) {  }

    public void j(com.heytap.log.dto.TraceConfigDto arg0) {  }

    public void j(java.lang.String arg0) {  }

    public boolean k() { return false; }

    public void k(com.heytap.log.Settings arg0) {  }

    public void k(com.heytap.log.dto.TraceConfigDto arg0) {  }

    public void l() {  }

    public void m() {  }

    public void m(android.content.Context arg0, java.lang.String arg1, com.heytap.log.nx.obus.TaskStatisicsBean arg2) {  }

    public void n(android.content.Context arg0, java.lang.String arg1, com.heytap.log.nx.obus.TaskStatisicsBean arg2) {  }

    public void o(java.lang.String arg0, java.lang.String arg1) {  }

    public void p(java.lang.String arg0, java.lang.String arg1) {  }






    public void v(java.lang.String arg0, java.lang.String arg1) {  }

    public void w(java.lang.String arg0, java.lang.String arg1) {  }

    public static java.lang.String SUFFIX_PN = null;

    public static java.lang.String TAG = null;

    public boolean discreteEnable;

    public static int[] encryptIV = null;

    public com.heytap.log.Settings.IFlushCallback flushCallback;

    public android.content.Context g;

    public boolean h;

    public com.heytap.log.Settings k;

    public java.lang.String mBaseInfo;

    public com.heytap.log.core.LoganConfig mConfig;

    public android.content.Context mContext;

    public com.heytap.log.config.DynConfigManager mDynConfigManager;

    public static boolean mLogPrint = false;

    public com.heytap.log.config.MultiConfigManager mMultiConfigManager;

    public com.heytap.log.nx.obus.StatisticsManager mStatisticsManager;

    public com.heytap.log.uploader.UploadManager mUploadManager;

    public java.util.concurrent.atomic.AtomicInteger p;

    public static int[] q = null;

    public boolean sIsDebug;

    public java.util.concurrent.atomic.AtomicInteger secQueueSize;

    public static com.heytap.log.appender.LogAppender access$300(com.heytap.log.Logger arg0) { return null; }

    public com.heytap.log.uploader.g j() { return null; }

    public com.heytap.log.log.f i() { return null; }

    public void o(java.lang.String arg0, java.lang.String arg1, long arg2, long arg3, boolean arg4, java.lang.String arg5, com.heytap.log.config.b arg6) {  }

    public void n(java.lang.String arg0, java.lang.String arg1, long arg2, long arg3, boolean arg4, com.heytap.log.uploader.d arg5) {  }

    public com.heytap.log.collect.ActivityLifeMonitor mActivityMonitor = null;

    public com.heytap.log.collect.auto.NetworkChangeCollect mNetworkChangeMonitor = null;

    public com.heytap.log.collect.auto.CrashCollect mCrashHandler = null;

    public com.heytap.log.log.LogProcessor mLogProcessor = null;

    public com.heytap.log.appender.LogAppender mLogAppender = null;

    public com.heytap.log.log.SimpleLog mSimpleLog = null;

    public static com.heytap.log.collect.auto.ActionCollect actionCollect = null;

    public com.heytap.log.log.ICollectLog mCollectLog = null;

    public com.heytap.log.util.LogUtils logUtils = null;

    public com.heytap.log.nx.obus.b l = null;

    public com.heytap.log.uploader.g a = null;

    public com.heytap.log.collect.auto.b e = null;

    public com.heytap.log.collect.a d = null;

    public com.heytap.log.config.c m = null;

    public com.heytap.log.strategy.d n = null;

    public com.heytap.log.log.a f = null;

    public com.heytap.log.log.f c = null;

    public com.heytap.log.config.a j = null;

    public com.heytap.log.util.j o = null;

    public com.heytap.log.appender.b b = null;

    public com.heytap.log.core.c i = null;




















}
