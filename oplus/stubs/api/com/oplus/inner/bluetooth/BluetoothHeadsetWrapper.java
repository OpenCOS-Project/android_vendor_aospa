package com.oplus.inner.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;

import java.lang.reflect.Method;

public final class BluetoothHeadsetWrapper {
    private static Object invoke(BluetoothHeadset profile, String name, Class<?>[] types,
            Object... args) {
        try {
            Method method = BluetoothHeadset.class.getMethod(name, types);
            return method.invoke(profile, args);
        } catch (ReflectiveOperationException e) {
            return null;
        }
    }

    public static boolean connect(BluetoothHeadset profile, BluetoothDevice device) {
        Object result = invoke(profile, "connect", new Class<?>[]{BluetoothDevice.class}, device);
        return result instanceof Boolean && (Boolean) result;
    }

    public static boolean disconnect(BluetoothHeadset profile, BluetoothDevice device) {
        Object result = invoke(profile, "disconnect", new Class<?>[]{BluetoothDevice.class},
                device);
        return result instanceof Boolean && (Boolean) result;
    }

    public static BluetoothDevice getActiveDevice(BluetoothHeadset profile) {
        Object result = invoke(profile, "getActiveDevice", new Class<?>[0]);
        return result instanceof BluetoothDevice ? (BluetoothDevice) result : null;
    }

    public static int getPriority(BluetoothHeadset profile, BluetoothDevice device) {
        Object result = invoke(profile, "getConnectionPolicy",
                new Class<?>[]{BluetoothDevice.class}, device);
        return result instanceof Integer ? (Integer) result : BluetoothHeadset.PRIORITY_OFF;
    }

    public static boolean setPriority(BluetoothHeadset profile, BluetoothDevice device,
            int priority) {
        Object result = invoke(profile, "setConnectionPolicy",
                new Class<?>[]{BluetoothDevice.class, int.class}, device, priority);
        return result instanceof Boolean && (Boolean) result;
    }
}
