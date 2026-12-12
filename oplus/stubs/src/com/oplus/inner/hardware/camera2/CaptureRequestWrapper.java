package com.oplus.inner.hardware.camera2;

import android.hardware.camera2.CaptureRequest;

public final class CaptureRequestWrapper {
    public static CaptureRequest.Key<?> captureRequestKey(String name, Class<?> type) {
        return new CaptureRequest.Key<>(name, type);
    }

    public static CaptureRequest.Key<?> captureRequestKey(String name, Class<?> type, long vendorId) {
        return new CaptureRequest.Key<>(name, type, vendorId);
    }
}
