package com.oplus.inner.internal.os;

import android.content.Context;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;

public final class BatteryStatsHelperWrapper {
    public BatteryStatsHelperWrapper(Context context) {}

    public void create(Bundle state) {}

    public void refreshStats(int type, int userId) {}

    public List<BatterySipperWrapper> getUsageList() {
        return Collections.emptyList();
    }
}
