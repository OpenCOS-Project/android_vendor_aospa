package com.oplus.inner.net.wifi;

import android.net.wifi.WifiManager;

public final class WifiManagerWrapper {
    public interface ActionListenerWrapper {
        void onSuccess();
        void onFailure(int reason);
    }

    private static WifiManager.ActionListener adapt(ActionListenerWrapper listener) {
        if (listener == null) return null;
        return new WifiManager.ActionListener() {
            @Override
            public void onSuccess() {
                listener.onSuccess();
            }

            @Override
            public void onFailure(int reason) {
                listener.onFailure(reason);
            }
        };
    }

    public static void connect(WifiManager manager, int networkId, ActionListenerWrapper listener) {
        manager.connect(networkId, adapt(listener));
    }

    public static void forget(WifiManager manager, int networkId, ActionListenerWrapper listener) {
        manager.forget(networkId, adapt(listener));
    }

    public static int getWifiApState(WifiManager manager) {
        return manager.getWifiApState();
    }
}
