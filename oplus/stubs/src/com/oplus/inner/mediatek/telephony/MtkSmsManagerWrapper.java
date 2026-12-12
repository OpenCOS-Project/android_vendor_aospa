package com.oplus.inner.mediatek.telephony;

import android.app.PendingIntent;
import android.os.Bundle;
import android.telephony.SmsManager;
import java.util.ArrayList;
import java.util.List;

public final class MtkSmsManagerWrapper {
    private static final MtkSmsManagerWrapper UNAVAILABLE = new MtkSmsManagerWrapper();

    public static MtkSmsManagerWrapper getDefault() {
        return UNAVAILABLE;
    }

    public static MtkSmsManagerWrapper getSmsManagerForSubscriptionId(int subscriptionId) {
        return UNAVAILABLE;
    }

    public ArrayList<String> divideMessage(String text, int encoding) {
        return new ArrayList<>();
    }

    public ArrayList<MtkSmsMessageWrapper> getAllMessagesFromIcc() {
        return new ArrayList<>();
    }

    public MtkIccSmsStorageStatusWrapper getSmsSimMemoryStatus() {
        return new MtkIccSmsStorageStatusWrapper(null);
    }

    public int copyTextMessageToIccCard(String serviceCenter, String address, List<String> parts,
            int status, long timestamp) {
        return SmsManager.RESULT_ERROR_GENERIC_FAILURE;
    }

    private static void fail(PendingIntent sent) {
        if (sent == null) return;
        try {
            sent.send(SmsManager.RESULT_ERROR_GENERIC_FAILURE);
        } catch (PendingIntent.CanceledException ignored) {}
    }

    private static void failAll(List<PendingIntent> sent) {
        if (sent != null) {
            for (PendingIntent part : sent) fail(part);
        }
    }

    public void sendDataMessage(String destination, String serviceCenter, short port, short sourcePort,
            byte[] data, PendingIntent sent, PendingIntent delivery) {
        fail(sent);
    }

    public void sendMultipartTextMessageWithEncodingType(String destination, String serviceCenter,
            ArrayList<String> parts, int encoding, ArrayList<PendingIntent> sent,
            ArrayList<PendingIntent> delivery) {
        failAll(sent);
    }

    public void sendMultipartTextMessageWithExtraParams(String destination, String serviceCenter,
            ArrayList<String> parts, Bundle parameters, ArrayList<PendingIntent> sent,
            ArrayList<PendingIntent> delivery) {
        failAll(sent);
    }
}
