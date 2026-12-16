package com.heytap.log;

import java.io.File;

public final class Nogger {
    public Nogger() {}

    public void init(Settings settings) {}

    public File[] getAllLogFiles() {
        return new File[0];
    }

    public void d(String tag, String message) {}

    public void d(String tag, String message, boolean persist) {}

    public void e(String tag, String message) {}

    public void i(String tag, String message) {}

    public void v(String tag, String message) {}

    public void v(String tag, String message, boolean persist) {}

    public void w(String tag, String message) {}

    public void e(String tag, String message, boolean persist) {}

    public void i(String tag, String message, boolean persist) {}

    public void w(String tag, String message, boolean persist) {}

    public void a(com.heytap.log.Settings arg0) {  }

    public void a(java.lang.String arg0) {  }

    public void a(java.lang.String arg0, java.lang.String arg1) {  }

    public void a(java.lang.String arg0, java.lang.String arg1, java.util.HashMap arg2) {  }

    public void checkOPushDataContent(java.lang.String arg0) {  }

    public void checkUploadForCdn() {  }

    public void d(java.lang.String arg0) {  }

    public void deleteLogFile() {  }

    public void e(java.lang.String arg0) {  }

    public void flush(boolean arg0) {  }

    public com.heytap.log.Logger getLogger() { return new com.heytap.log.Logger(); }

    public void i(java.lang.String arg0) {  }

    public void reportNoWifiUpload(java.lang.String arg0, com.heytap.log.uploader.UploadManager.ReportUploaderListener arg1) {  }

    public void reportUpload(int arg0, java.lang.String arg1, com.heytap.log.uploader.UploadManager.ReportUploaderListener arg2) {  }

    public void reportUpload(int arg0, java.lang.String arg1, boolean arg2, com.heytap.log.uploader.UploadManager.ReportUploaderListener arg3) {  }

    public void reportUpload(long arg0, long arg1, java.lang.String arg2, com.heytap.log.uploader.UploadManager.ReportUploaderListener arg3) {  }

    public void reportUpload(long arg0, long arg1, java.lang.String arg2, boolean arg3, com.heytap.log.uploader.UploadManager.ReportUploaderListener arg4) {  }

    public void reportUpload(java.lang.String arg0, com.heytap.log.uploader.UploadManager.ReportUploaderListener arg1) {  }

    public void setDebug(boolean arg0) {  }

    public void v(java.lang.String arg0) {  }

    public void w(java.lang.String arg0) {  }

    public static long CHECK_UPLOAD_FOR_CDN_INTERVAL = 0;

    public static java.lang.String TAG = null;

    public com.heytap.log.Logger a;

    public long lastCheckUploadForCdnTime;

    public com.heytap.log.Logger logger;

    public com.heytap.log.Settings settings;

    public com.heytap.log.ISimpleLog simpleLog;


    public void flushCachedLogs() {  }


    public void writeCachedLog(com.heytap.log.CachedLogBean arg0) {  }



    public com.heytap.log.LogCacheManager cacheManager = null;

    public com.heytap.log.LogCacheManager c = null;

    public com.heytap.log.log.i b = null;

}
