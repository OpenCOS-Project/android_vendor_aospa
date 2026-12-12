package com.oplus.inner.telephony;

import android.telephony.SubscriptionManager;

public final class SubscriptionManagerWrapper {
    public static int getActiveDataSubscriptionId() {
        return SubscriptionManager.getActiveDataSubscriptionId();
    }
}
