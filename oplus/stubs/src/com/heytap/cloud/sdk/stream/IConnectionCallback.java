package com.heytap.cloud.sdk.stream;

public interface IConnectionCallback {

    default void onServiceConnected(android.content.ComponentName arg0, android.os.IBinder arg1) {  }
    default void onServiceDisconnected(android.content.ComponentName arg0) {  }
}
