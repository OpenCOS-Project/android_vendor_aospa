package com.oplus.inner.mediatek.telephony;

import android.telephony.SmsMessage;

public final class MtkSmsMessageWrapper {
    public static int[] calculateLength(CharSequence text, boolean use7bitOnly) {
        return SmsMessage.calculateLength(text, use7bitOnly);
    }

    public String getDestinationAddress() {
        return "";
    }

    public String getDisplayMessageBody() {
        return "";
    }

    public String getDisplayOriginatingAddress() {
        return "";
    }

    public int getIndexOnIcc() {
        return -1;
    }

    public SmsMessage.MessageClass getMessageClass() {
        return SmsMessage.MessageClass.UNKNOWN;
    }

    public String getServiceCenterAddress() {
        return "";
    }

    public long getTimestampMillis() {
        return 0L;
    }

    public boolean isStatusReportMessage() {
        return false;
    }
}
