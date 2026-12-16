package com.oplus.inner.net;

import android.net.ConnectivityManager;
import android.os.Handler;
import java.util.Collections;
import java.util.List;

public final class ConnectivityManagerWrapper {
    public interface OnStartTetheringCallbackWrapper {
        void onTetheringStarted();
        void onTetheringFailed();
    }

    public static List<String> readArpFile(ConnectivityManager manager) {
        return Collections.emptyList();
    }

    public static void startTethering(ConnectivityManager manager, int type, boolean showUi,
            OnStartTetheringCallbackWrapper callback, Handler handler) {
        manager.startTethering(type, showUi, new ConnectivityManager.OnStartTetheringCallback() {
            @Override
            public void onTetheringStarted() {
                if (callback != null) callback.onTetheringStarted();
            }

            @Override
            public void onTetheringFailed() {
                if (callback != null) callback.onTetheringFailed();
            }
        }, handler);
    }
}
