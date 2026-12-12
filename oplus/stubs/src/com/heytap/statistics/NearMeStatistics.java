package com.heytap.statistics;

import android.content.Context;
import com.heytap.statistics.event.BaseEvent;

public final class NearMeStatistics {
    public static boolean isSwitchOn(Context context) {
        return false;
    }

    public static void onBaseEvent(Context context, int code, BaseEvent event) {}
}
