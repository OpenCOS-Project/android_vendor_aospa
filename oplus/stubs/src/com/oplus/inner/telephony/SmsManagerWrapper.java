package com.oplus.inner.telephony;

import android.telephony.SmsManager;

public final class SmsManagerWrapper {
    public static boolean copyMessageToIcc(SmsManager manager, byte[] smsc, byte[] pdu, int status) {
        return manager.copyMessageToIcc(smsc, pdu, status);
    }

    public static boolean deleteMessageFromIcc(SmsManager manager, int index) {
        return manager.deleteMessageFromIcc(index);
    }
}
