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
    public LoganConfig getConfig() { return null; }
    public DynConfigManager getDynConfigManager() { return null; }
    public KitConfigHelper getKitStrategyHelper() { return null; }
    public MultiConfigManager getMultiConfMgr() { return null; }
    public StatisticsManager getStatisticsManager() { return null; }
    public UploadManager getUploadManager() { return null; }

    public static final class Builder {
        public Logger build() { return new Logger(); }
    }
}
