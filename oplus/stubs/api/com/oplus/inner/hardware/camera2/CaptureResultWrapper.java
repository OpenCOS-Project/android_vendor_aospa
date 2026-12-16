package com.oplus.inner.hardware.camera2;

import android.hardware.camera2.CaptureResult;

public final class CaptureResultWrapper {
    public static CaptureResult.Key<?> captureResultKey(String name, Class<?> type) {
        return new CaptureResult.Key<>(name, type);
    }

    public static CaptureResult.Key<?> captureResultKey(String name, Class<?> type, long vendorId) {
        return new CaptureResult.Key<>(name, type, vendorId);
    }
}
