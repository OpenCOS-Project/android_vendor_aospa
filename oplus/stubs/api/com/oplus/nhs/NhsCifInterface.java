package com.oplus.nhs;

import android.os.IBinder;

public class NhsCifInterface {
    public static NhsCifInterface getInstance() {
        return null;
    }

    public IBinder getModemAciMessengerBinder() {
        return null;
    }

    public boolean handleModemAciAlarm(String alarm) {
        return false;
    }

    public boolean isAvailable() { return false; }
    public boolean reportNecEvent(int arg0, int arg1, android.os.Bundle arg2) { return false; }
    public static com.oplus.nhs.NhsCifInterface sInstance;
    public static java.lang.Object sLock;
    public static boolean sMadeDefault = false;
}
