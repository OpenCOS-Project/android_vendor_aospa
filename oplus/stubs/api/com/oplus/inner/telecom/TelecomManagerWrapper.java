package com.oplus.inner.telecom;

import android.os.Bundle;
import android.telecom.TelecomManager;

public final class TelecomManagerWrapper {
    public static void oplusCancelMissedCallsNotification(TelecomManager manager, Bundle options) {
        if (options == null || options.isEmpty()) manager.cancelMissedCallsNotification();
    }

    public static String oplusInteractWithTelecomService(TelecomManager manager, int action,
            String argument) {
        return "";
    }
}
