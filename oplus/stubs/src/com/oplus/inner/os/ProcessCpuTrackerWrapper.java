package com.oplus.inner.os;

import com.android.internal.os.ProcessCpuTracker;

public final class ProcessCpuTrackerWrapper {
    private final ProcessCpuTracker tracker;

    public ProcessCpuTrackerWrapper(boolean includeThreads) {
        tracker = new ProcessCpuTracker(includeThreads);
    }

    public void update() {
        tracker.update();
    }
}
