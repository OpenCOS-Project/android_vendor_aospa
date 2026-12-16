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
    }

    public static class DuplicateMessageChecker {
        public DuplicateMessageChecker() { }
    }
}
