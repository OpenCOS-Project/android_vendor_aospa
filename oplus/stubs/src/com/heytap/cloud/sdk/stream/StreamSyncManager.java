package com.heytap.cloud.sdk.stream;

public final class StreamSyncManager {
    private static final StreamSyncManager INSTANCE = new StreamSyncManager();

    public static StreamSyncManager getInstance() {
        return INSTANCE;
    }

    public static int getCloudSDKVersionCode() {
        return 0;
    }
}
