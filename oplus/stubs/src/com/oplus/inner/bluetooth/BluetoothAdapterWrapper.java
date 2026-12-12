package com.oplus.inner.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothStatusCodes;
import android.os.ParcelUuid;

import java.lang.reflect.Method;

public final class BluetoothAdapterWrapper {
    private static Object invoke(BluetoothAdapter adapter, String name, Class<?>[] types,
            Object... args) {
        try {
            Method method = BluetoothAdapter.class.getMethod(name, types);
            return method.invoke(adapter, args);
        } catch (ReflectiveOperationException e) {
            return null;
        }
    }

    public static int getConnectionState(BluetoothAdapter adapter) {
        Object result = invoke(adapter, "getConnectionState", new Class<?>[0]);
        return result instanceof Integer ? (Integer) result : BluetoothAdapter.STATE_DISCONNECTED;
    }

    public static ParcelUuid[] getUuids(BluetoothAdapter adapter) {
        Object result = invoke(adapter, "getUuids", new Class<?>[0]);
        return result instanceof ParcelUuid[] ? (ParcelUuid[]) result : new ParcelUuid[0];
    }

    public static boolean setScanMode(BluetoothAdapter adapter, int mode) {
        Object result = invoke(adapter, "setScanMode", new Class<?>[]{int.class}, mode);
        return result instanceof Integer && (Integer) result == BluetoothStatusCodes.SUCCESS;
    }
}
