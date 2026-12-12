package com.oplus.inner.bluetooth;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothDevice;

public final class BluetoothA2dpWrapper {
    public static boolean connect(BluetoothA2dp profile, BluetoothDevice device) {
        return profile.connect(device);
    }

    public static boolean disconnect(BluetoothA2dp profile, BluetoothDevice device) {
        return profile.disconnect(device);
    }

    public static BluetoothDevice getActiveDevice(BluetoothA2dp profile) {
        return profile.getActiveDevice();
    }

    public static boolean setActiveDevice(BluetoothA2dp profile, BluetoothDevice device) {
        return profile.setActiveDevice(device);
    }
}
