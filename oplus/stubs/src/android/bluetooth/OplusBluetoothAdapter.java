package android.bluetooth;

public final class OplusBluetoothAdapter {
    private static final OplusBluetoothAdapter INSTANCE = new OplusBluetoothAdapter();

    private OplusBluetoothAdapter() {
    }

    public static OplusBluetoothAdapter getOplusBluetoothAdapter() {
        return INSTANCE;
    }

    public Boolean readyToAutoConnect() {
        return Boolean.FALSE;
    }

    public Boolean isHDTSupported(BluetoothDevice device) {
        return Boolean.FALSE;
    }
}
