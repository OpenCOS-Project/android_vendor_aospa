package com.oplus.inner.internal.os;

import android.content.Context;
import com.android.internal.os.PowerProfile;

public final class PowerProfileWrapper {
    public static double getAveragePower(Context context, String key) {
        return new PowerProfile(context).getAveragePower(key);
    }

    public static double getBatteryCapacity(Context context) {
        return new PowerProfile(context).getBatteryCapacity();
    }
}
