package com.oplus.inner.bluetooth;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothDevice;

import java.lang.reflect.Method;

public final class BluetoothA2dpWrapper {
    private static Object invoke(BluetoothA2dp profile, String name, Class<?>[] types,
            Object... args) {
        try {
            Method method = BluetoothA2dp.class.getMethod(name, types);
            return method.invoke(profile, args);
        } catch (ReflectiveOperationException e) {
            return null;
        }
    }

    public static boolean connect(BluetoothA2dp profile, BluetoothDevice device) {
        Object result = invoke(profile, "connect", new Class<?>[]{BluetoothDevice.class}, device);
        return result instanceof Boolean && (Boolean) result;
    }

    public static boolean disconnect(BluetoothA2dp profile, BluetoothDevice device) {
        Object result = invoke(profile, "disconnect", new Class<?>[]{BluetoothDevice.class},
                device);
        return result instanceof Boolean && (Boolean) result;
    }

    public static BluetoothDevice getActiveDevice(BluetoothA2dp profile) {
        Object result = invoke(profile, "getActiveDevice", new Class<?>[0]);
        return result instanceof BluetoothDevice ? (BluetoothDevice) result : null;
    }

    public static boolean setActiveDevice(BluetoothA2dp profile, BluetoothDevice device) {
        Object result = invoke(profile, "setActiveDevice", new Class<?>[]{BluetoothDevice.class},
                device);
        return result instanceof Boolean && (Boolean) result;
    }
}
