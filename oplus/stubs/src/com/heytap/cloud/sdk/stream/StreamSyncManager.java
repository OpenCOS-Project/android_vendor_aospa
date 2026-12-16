package com.heytap.cloud.sdk.stream;

public final class StreamSyncManager {
    private static final StreamSyncManager INSTANCE = new StreamSyncManager();

    public static StreamSyncManager getInstance() {
        return INSTANCE;
    }

    public static int getCloudSDKVersionCode() {
        return 0;
    }

    public void bindSyncServiceBlock() {  }

    public static boolean access$202(com.heytap.cloud.sdk.stream.StreamSyncManager arg0, boolean arg1) { return false; }

    public static java.lang.Object access$000(com.heytap.cloud.sdk.stream.StreamSyncManager arg0) { return null; }

    public static com.heytap.cloud.sdk.stream.IStreamSyncRemoteAidl access$102(com.heytap.cloud.sdk.stream.StreamSyncManager arg0, com.heytap.cloud.sdk.stream.IStreamSyncRemoteAidl arg1) { return null; }

    public static com.heytap.cloud.sdk.stream.IConnectionCallback access$300(com.heytap.cloud.sdk.stream.StreamSyncManager arg0) { return null; }

    public com.heytap.cloud.sdk.stream.StreamSyncManager.DuplicateMessageChecker mRecoverySequeMsgChecker = null;

    public com.heytap.cloud.sdk.stream.StreamSyncManager.CloudSyncConnectionHooker mConnectionHooker = null;

    public com.heytap.cloud.sdk.stream.StreamSyncManager.DuplicateMessageChecker mBackupSequeMsgChecker = null;

    public boolean isCancelBind = false;

    public boolean mIsServiceConnected = false;

    public com.heytap.cloud.sdk.stream.StreamSyncManager.DuplicateMessageChecker mBackupMsgChecker = null;

    public com.heytap.cloud.sdk.stream.StreamSyncManager.DuplicateMessageChecker mCancelUploadMsgChecker = null;

    public android.content.Context mContext = null;

    public com.heytap.cloud.sdk.stream.StreamSyncManager.DuplicateMessageChecker mRecoveryFromErrorMsgChecker = null;

    public com.heytap.cloud.sdk.stream.IConnectionCallback mConnectionCallback = null;

    public com.heytap.cloud.sdk.stream.StreamSyncManager.DuplicateMessageChecker mCancelDownloadMsgChecker = null;

    public com.heytap.cloud.sdk.stream.StreamSyncManager.DuplicateMessageChecker mRecoveryMsgChecker = null;

    public com.heytap.cloud.sdk.stream.IStreamSyncRemoteAidl mCloudAgent = null;

    public java.lang.Object mServiceConnectLock = null;

    public boolean mInited = false;

    public static com.heytap.cloud.sdk.stream.StreamSyncManager sInstance = null;

    public static class CloudSyncConnectionHooker {
        public CloudSyncConnectionHooker() { }
    
    public CloudSyncConnectionHooker(com.heytap.cloud.sdk.stream.StreamSyncManager arg0) { }
    public void onServiceConnected(android.content.ComponentName arg0, android.os.IBinder arg1) {  }
    public void onServiceDisconnected(android.content.ComponentName arg0) {  }
    public com.heytap.cloud.sdk.stream.StreamSyncManager this$0;
}

    public static class DuplicateMessageChecker {
        public DuplicateMessageChecker() { }
    
    public DuplicateMessageChecker(com.heytap.cloud.sdk.stream.StreamSyncManager arg0, long arg1) { }
    public boolean checkIsDuplicate() { return false; }
    public long mIntervalTime = 0;
    public long mLastClickTime = 0;
}

    public boolean backup(java.lang.String arg0) { return false; }
    public boolean backup(java.lang.String arg0, java.util.List arg1) { return false; }
    public boolean cancelDownloadFiles(java.lang.String arg0, java.util.List arg1, boolean arg2) { return false; }
    public boolean cancelUploadFiles(java.lang.String arg0, java.util.List arg1, boolean arg2) { return false; }
    public boolean downloadForegroundFiles(java.lang.String arg0, java.util.List arg1) { return false; }
    public android.os.Bundle getDeviceInfo() { return null; }
    public long getRetryDeltaTime(int arg0) { return 0; }
    public android.os.Bundle getSupportModule(java.lang.String arg0) { return null; }
    public int hadLoginTv(java.lang.String arg0) { return 0; }
    public void init(android.content.Context arg0, com.heytap.cloud.sdk.stream.IConnectionCallback arg1) {  }
    public boolean isLogin() { return false; }
    public boolean isSupported(java.lang.String arg0, java.lang.String arg1) { return false; }
    public void login() {  }
    public boolean modifySwitchState(java.lang.String arg0, int arg1) { return false; }
    public boolean recovery(java.lang.String arg0) { return false; }
    public boolean recovery(java.lang.String arg0, java.util.List arg1) { return false; }
    public boolean recoveryFile(java.lang.String arg0) { return false; }
    public boolean recoveryFromError(java.lang.String arg0) { return false; }
    public void resLogout() {  }
    public void resign() {  }
    public boolean retrySync(java.lang.String arg0) { return false; }
    public void shutdown() {  }
    public boolean syncIgnorePower(java.lang.String arg0) { return false; }
    public boolean syncIgnoreTemperature(java.lang.String arg0) { return false; }
    public static java.lang.String ACTION_REMOTE_CALL_SYNC_SERVICE = "";
    public static int FIVE_MINS = 0;
    public static int FIVE_MINS_TIME_BOUND = 0;
    public static int ONE_MIN = 0;
    public static int ONE_MIN_TIME_BOUND = 0;
    public static int SERVICE_CONNECT_RETRY_DURATION = 0;
    public static int SERVICE_CONNECT_RETRY_TIMES = 0;
    public static java.lang.String TAG = "";
    public static java.lang.String TEST_PACKAGE_NAME = "";
    public static int THIRTY_MINS = 0;
    public static int THREE_MINS = 0;
    public static int THREE_MINS_TIME_BOUND = 0;
    public static long TIME_INTERVAL_BACKUP = 0;
    public static long TIME_INTERVAL_RECOVERY = 0;
    public static long TIME_INTERVAL_RECOVERY_FROM_ERROR = 0;
    public static int TWO_MINS = 0;
    public static int TWO_MINS_TIME_BOUND = 0;
    public void cancelBind() {  }
    public static long TIME_INTERVAL_CANCEL = 0;
}
