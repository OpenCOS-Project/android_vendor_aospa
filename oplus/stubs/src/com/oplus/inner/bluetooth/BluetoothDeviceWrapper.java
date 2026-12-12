package com.oplus.inner.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothStatusCodes;

public final class BluetoothDeviceWrapper {
    public static String getAliasName(BluetoothDevice device) {
        String alias = device.getAlias();
        return alias == null ? device.getName() : alias;
    }

    public static boolean setAlias(BluetoothDevice device, String alias) {
        return device.setAlias(alias) == BluetoothStatusCodes.SUCCESS;
    }

    public static int getBatteryLevel(BluetoothDevice device) {
        return device.getBatteryLevel();
    }

    public static int getMessageAccessPermission(BluetoothDevice device) {
        return device.getMessageAccessPermission();
    }

    public static int getPhonebookAccessPermission(BluetoothDevice device) {
        return device.getPhonebookAccessPermission();
    }

    public static boolean setMessageAccessPermission(BluetoothDevice device, int permission) {
        return device.setMessageAccessPermission(permission);
    }

    public static boolean setPhonebookAccessPermission(BluetoothDevice device, int permission) {
        return device.setPhonebookAccessPermission(permission);
    }

    public static boolean isBondingInitiatedLocally(BluetoothDevice device) {
        return device.isBondingInitiatedLocally();
    }

    public static boolean isConnected(BluetoothDevice device) {
        return device.isConnected();
    }
}
