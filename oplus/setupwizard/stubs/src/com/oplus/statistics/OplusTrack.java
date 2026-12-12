package com.oplus.statistics;

import android.content.Context;
import java.util.Map;

public final class OplusTrack {
    private OplusTrack() {}

    public static void init(Context context, OTrackConfig config) {}

    public static boolean onCommon(Context context, String event, String key, String value,
            Map map) {
        return false;
    }
}
