package com.oplus.telephony;

import android.content.Context;
import android.os.Handler;
import android.os.Message;

public final class RadioManager {
    private RadioManager() {}

    public static RadioManager createForSlotId(Context context, int slotId) {
        return new RadioManager();
    }

    public CarrierLockInfo getCarrierLockInfo() {
        return new CarrierLockInfo();
    }

    public void registerSubsysServiceUpNotification(Handler handler, int what) {}

    public void getChannelLockSupportStatus(Message message) {}
}
