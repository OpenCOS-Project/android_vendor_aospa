package com.oplus.inner.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothStatusCodes;
import android.os.ParcelUuid;

public final class BluetoothAdapterWrapper {
    public static int getConnectionState(BluetoothAdapter adapter) {
        return adapter.getConnectionState();
    }

    public static ParcelUuid[] getUuids(BluetoothAdapter adapter) {
        return adapter.getUuids();
    }

    public static boolean setScanMode(BluetoothAdapter adapter, int mode) {
        return adapter.setScanMode(mode) == BluetoothStatusCodes.SUCCESS;
    }
}
