package com.oplus.inner.app.usage;

import android.app.usage.NetworkStats;
import android.app.usage.NetworkStatsManager;
import android.net.ConnectivityManager;
import android.os.RemoteException;

public final class NetworkStatsManagerWrapper {
    private static long bytes(NetworkStatsManager manager, int network, String subscriber,
            long start, long end) throws RemoteException {
        NetworkStats.Bucket usage = manager.querySummaryForDevice(network, subscriber, start, end);
        return usage == null ? 0L : usage.getRxBytes() + usage.getTxBytes();
    }

    public static long querySummaryForDeviceWithMobileAllTemplate(NetworkStatsManager manager,
            String subscriber, long start, long end) throws RemoteException {
        return bytes(manager, ConnectivityManager.TYPE_MOBILE, subscriber, start, end);
    }

    public static long querySummaryForDeviceWithWifiTemplate(NetworkStatsManager manager,
            long start, long end) throws RemoteException {
        return bytes(manager, ConnectivityManager.TYPE_WIFI, null, start, end);
    }
}
