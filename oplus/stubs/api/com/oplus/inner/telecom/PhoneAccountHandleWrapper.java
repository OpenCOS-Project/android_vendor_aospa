package com.oplus.inner.telecom;

import android.app.ActivityThread;
import android.content.Context;
import android.telecom.PhoneAccountHandle;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;

public final class PhoneAccountHandleWrapper {
    public static int getSubId(PhoneAccountHandle handle) {
        Context context = ActivityThread.currentApplication();
        if (context == null || handle == null) return SubscriptionManager.INVALID_SUBSCRIPTION_ID;
        TelephonyManager manager = context.getSystemService(TelephonyManager.class);
        return manager == null ? SubscriptionManager.INVALID_SUBSCRIPTION_ID
                : manager.getSubscriptionId(handle);
    }

    public static int getSlotId(PhoneAccountHandle handle) {
        int subId = getSubId(handle);
        return SubscriptionManager.isValidSubscriptionId(subId)
                ? SubscriptionManager.getSlotIndex(subId) : SubscriptionManager.INVALID_SIM_SLOT_INDEX;
    }
}
