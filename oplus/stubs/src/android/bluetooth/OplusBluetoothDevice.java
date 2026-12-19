package android.bluetooth;

public final class OplusBluetoothDevice {
    private final BluetoothDevice mDevice;

    public OplusBluetoothDevice(BluetoothDevice device) {
        mDevice = device;
    }

    public int getOplusBluetoothClass() {
        try {
            BluetoothClass bluetoothClass = mDevice.getBluetoothClass();
            return bluetoothClass != null ? bluetoothClass.getDeviceClass() : 0;
        } catch (SecurityException e) {
            return 0;
        }
    }

    public String getDeviceModel() {
        return null;
    }

    public int getDeviceVendorId() {
        return -1;
    }

    public boolean cancelConnection() {
        return false;
    }

    public int[] getBatteryInfo() {
        return null;
    }

    public long getConnectionTime() {
        return 0L;
    }

    public int getLEACoexistMode() {
        return 0;
    }

    public int getLossLessMode() {
        return 0;
    }

    public boolean isAbsoluteVolumeOn() {
        return false;
    }

    public boolean checkIsAirpodsDevice() {
        return false;
    }

    public boolean isPreferAbsoluteVolumeOff() {
        return false;
    }

    public boolean isSupportAbsoluteVolume() {
        return false;
    }

    public void setAbsoluteVolumeOn(boolean on) {
    }
}
