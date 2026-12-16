package com.heytap.log.uploader;

public final class UploadManager {
    public interface ReportUploaderListener {
    default void onReporterFailed(java.lang.String arg0, com.heytap.log.uploader.UploadManager.ReportBody arg1) {  }

    default void onReporterSuccess(com.heytap.log.uploader.ResponseWrapper arg0) {  }
}

    public interface UploaderListener {
    default void onUploaderSuccess() {  }

    default void onUploaderFailed(java.lang.String arg0) {  }
}

    public interface UploadCheckerForCdnListener {
    default void onDontNeedUpload(java.lang.String arg0) {  }

    default void onNeedUpload(com.heytap.log.dto.TraceConfigDto arg0) {  }
}

    public static com.heytap.log.Logger access$000(com.heytap.log.uploader.UploadManager arg0) { return null; }

    public static void access$1100(com.heytap.log.uploader.UploadManager arg0, java.lang.String arg1, com.heytap.log.uploader.UploadManager.UploadCheckerForCdnListener arg2, android.content.Context arg3) {  }

    public static int access$1300(com.heytap.log.uploader.UploadManager arg0) { return 0; }

    public static int access$1302(com.heytap.log.uploader.UploadManager arg0, int arg1) { return 0; }

    public static int access$1308(com.heytap.log.uploader.UploadManager arg0) { return 0; }

    public static com.heytap.log.Settings access$300(com.heytap.log.uploader.UploadManager arg0) { return null; }

    public static java.lang.String access$400(com.heytap.log.uploader.UploadManager arg0) { return null; }

    public static com.heytap.log.config.DynConfigManager access$500(com.heytap.log.uploader.UploadManager arg0) { return null; }

    public void effortConfig(java.lang.String arg0) {  }

    public com.heytap.log.uploader.UploadManager.ReportUploaderListener getReporterListener() { return null; }

    public com.heytap.log.uploader.UploadManager.UploaderListener getUploaderListener() { return null; }

    public void quitThread() {  }

    public void sendMessageForMultiUploadCheckerForCdn(java.lang.String arg0, com.heytap.log.uploader.UploadManager.UploadCheckerForCdnListener arg1) {  }

    public void sendMessageWhetherForUpload() {  }

    public void sendSyncKitChangeMessage(long arg0) {  }

    public void setReporterListener(com.heytap.log.uploader.UploadManager.ReportUploaderListener arg0) {  }

    public void setUploaderListener(com.heytap.log.uploader.UploadManager.UploaderListener arg0) {  }

    public static java.lang.String CDN_CHECK_CONFIG = null;

    public static long FRESH_ZIP_TIME = 0;

    public static java.lang.String REPORT_TAG = null;

    public java.lang.String TAG;

    public static java.lang.String UPLOAD_TAG = null;

    public boolean isUploadThreadLive;

    public int mCheckUploadTime;

    public int mCount;

    public com.heytap.log.config.DynConfigManager mDynConfigManager;

    public java.lang.String mEncryptedImei;

    public java.lang.String mEncryptedOpenId;

    public java.lang.String mGzPath;

    public com.heytap.log.ISimpleLog mLog;

    public com.heytap.log.Logger mLogger;

    public com.heytap.log.nx.http.INxHttpClient mNxHttpClient;

    public java.lang.String mPrevImei;

    public java.lang.String mPrevOpenId;

    public com.heytap.log.uploader.UploadManager.ReportUploaderListener mReportUploaderListener;

    public com.heytap.log.Settings mSettings;

    public android.os.HandlerThread mUploadThread;

    public com.heytap.log.uploader.UploadManager.UploaderListener mUploaderListener;

    public long prevCheckUploadTime;

    public java.lang.String zipLogPath;

    public UploadManager() {}


    public java.util.List checkMultiCdnConfigDto(java.util.List arg0) { return new java.util.ArrayList<>(); }

    public void initThread(com.heytap.log.Settings arg0) {  }

    public static void access$900(com.heytap.log.uploader.UploadManager arg0, com.heytap.log.uploader.UploadManager.UploadMultiBody arg1) {  }


    public void reportUploadSuccess(com.heytap.log.uploader.ResponseWrapper arg0) {  }

    public java.lang.String makeOpenId(com.heytap.log.Settings.IOpenIdProvider arg0) { return ""; }

    public void doReportUpload(com.heytap.log.uploader.UploadManager.ReportBody arg0, int arg1, java.io.File arg2) {  }

    public UploadManager(com.heytap.log.Settings arg0, com.heytap.log.config.DynConfigManager arg1, com.heytap.log.log.SimpleLog arg2, com.heytap.log.Logger arg3) { }

    public void sendMessageForMultiUpload(com.heytap.log.uploader.UploadManager.UploadMultiBody arg0, long arg1) {  }

    public java.lang.String getEncryptedOpenId(java.lang.String arg0) { return ""; }


    public void uploadMultiFile(com.heytap.log.uploader.UploadManager.UploadMultiBody arg0) {  }


    public boolean verifyId(com.heytap.log.Settings arg0) { return false; }

    public java.lang.String getEncryptedImei(java.lang.String arg0) { return ""; }

    public void setIAppender(com.heytap.log.appender.ILogAppender arg0) {  }

    public void reportUploadFailed(com.heytap.log.uploader.UploadManager.ReportBody arg0, int arg1, java.lang.String arg2) {  }

    public java.lang.String makeImeiFromSettings(com.heytap.log.Settings arg0) { return ""; }

    public void doMultiUpload(com.heytap.log.uploader.UploadManager.UploadMultiBody arg0, int arg1, java.io.File arg2) {  }

    public void doStatusReportForCdn(com.heytap.log.uploader.UploadManager.StatusReportBody arg0) {  }

    public static void access$100(com.heytap.log.uploader.UploadManager arg0, com.heytap.log.uploader.UploadManager.UploadMultiBody arg1, int arg2, java.io.File arg3) {  }

    public void uploadSuccess() {  }

    public static void access$700(com.heytap.log.uploader.UploadManager arg0, com.heytap.log.uploader.UploadManager.ReportBody arg1, int arg2, java.lang.String arg3) {  }

    public static void access$600(com.heytap.log.uploader.UploadManager arg0, com.heytap.log.uploader.UploadManager.ReportBody arg1, int arg2, java.io.File arg3) {  }

    public void uploadErrorCode(com.heytap.log.uploader.UploadManager.UploadBody arg0, int arg1, java.lang.String arg2) {  }

    public void sendStatusReportMessage(java.lang.String arg0) {  }

    public void uploadMultiFailed(com.heytap.log.uploader.UploadManager.UploadMultiBody arg0, int arg1, java.lang.String arg2) {  }

    public void reportErrorCode(com.heytap.log.uploader.UploadManager.ReportBody arg0, int arg1, java.lang.String arg2) {  }

    public static com.heytap.log.discrete.Discrete access$1000(com.heytap.log.uploader.UploadManager arg0) { return null; }

    public void uploadEnd() {  }

    public void sendMessageForReport(com.heytap.log.uploader.UploadManager.ReportBody arg0, int arg1) {  }

    public static void access$800(com.heytap.log.uploader.UploadManager arg0, com.heytap.log.uploader.UploadManager.ReportBody arg1) {  }

    public static void access$200(com.heytap.log.uploader.UploadManager arg0, com.heytap.log.uploader.UploadManager.UploadMultiBody arg1, int arg2, java.lang.String arg3) {  }

    public java.util.List parserCDNConfig(android.content.Context arg0, com.heytap.log.nx.http.NxResponse arg1) { return new java.util.ArrayList<>(); }

    public static void access$1200(com.heytap.log.uploader.UploadManager arg0, com.heytap.log.uploader.UploadManager.StatusReportBody arg1) {  }

    public void doMultiUploadCheckerForCdn(java.lang.String arg0, com.heytap.log.uploader.UploadManager.UploadCheckerForCdnListener arg1, android.content.Context arg2) {  }

    public void reportUploadFile(com.heytap.log.uploader.UploadManager.ReportBody arg0) {  }

    public boolean resolveStreamUpload() { return false; }

    public java.lang.String makeImei(com.heytap.log.Settings.ICustomIDProvider arg0) { return ""; }

    public com.heytap.log.discrete.Discrete mDiscrete = null;

    public com.heytap.log.log.SimpleLog mSimpleLog = null;

    public com.heytap.log.uploader.UploadManager.UploadHandler mHandler = null;

    public com.heytap.log.appender.ILogAppender mAppender = null;

    public static class ReportBody {
        public ReportBody() { }
    
    public java.lang.String specificId = "";
    public java.lang.String business = "";
    public long endTime = 0;
    public long startTime = 0;
    public java.lang.String MDPName = "";
    public java.lang.String MDPValue = "";
    public java.lang.String reportReason = "";
    public java.lang.String subType = "";
    public boolean useWifi = false;
    public ReportBody(java.lang.String arg0, long arg1, long arg2, boolean arg3, java.lang.String arg4, java.lang.String arg5, java.lang.String arg6, java.lang.String arg7, java.lang.String arg8) { }
}

    public static class StatusReportBody {
        public StatusReportBody() { }
    
    public StatusReportBody(java.lang.String arg0, int arg1, java.lang.String arg2, java.lang.String arg3) { }
    public int levelStatusCode = 0;
    public java.lang.String levelStatusMsg = "";
    public java.lang.String traceId = "";
    public java.lang.String subBusiness = "";
    public java.lang.String imei = "";
    public java.lang.String openId = "";
}

    public static class UploadBody {
        public UploadBody() { }
    
    public java.lang.String tracePkg = "";
    public UploadBody(java.lang.String arg0, long arg1, long arg2, boolean arg3, java.lang.String arg4, java.lang.String arg5) { }
}

    public static class UploadHandler {
        public UploadHandler() { }
    
    public UploadHandler(com.heytap.log.uploader.UploadManager arg0, android.os.Looper arg1, com.heytap.log.Settings arg2) { }
    public void handleMessage(android.os.Message arg0) {  }
    public com.heytap.log.Settings settings;
    public com.heytap.log.uploader.UploadManager this$0;
    public UploadHandler(com.heytap.log.uploader.UploadManager arg0, android.os.Looper arg1) { }
}

    public static class UploadMultiBody {
        public UploadMultiBody() { }
    
    public UploadMultiBody(java.lang.String arg0, long arg1, long arg2, boolean arg3, java.lang.String arg4, java.lang.String arg5) { }
    public java.lang.String toString() { return ""; }
}

    public boolean checkHistoryTraceId(long arg0) { return false; }
}
