package com.oplus.inner.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;

public final class BluetoothHeadsetWrapper {
    public static boolean connect(BluetoothHeadset profile, BluetoothDevice device) {
        return profile.connect(device);
    }

    public static boolean disconnect(BluetoothHeadset profile, BluetoothDevice device) {
        return profile.disconnect(device);
    }

    public static BluetoothDevice getActiveDevice(BluetoothHeadset profile) {
        return profile.getActiveDevice();
    }

    public static int getPriority(BluetoothHeadset profile, BluetoothDevice device) {
        return profile.getConnectionPolicy(device);
    }

    public static boolean setPriority(BluetoothHeadset profile, BluetoothDevice device, int priority) {
        return profile.setConnectionPolicy(device, priority);
    }
}
