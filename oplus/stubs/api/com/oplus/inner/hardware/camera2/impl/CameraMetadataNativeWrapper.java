package com.oplus.inner.hardware.camera2.impl;

import android.hardware.camera2.CaptureResult;
import java.util.concurrent.ConcurrentHashMap;

public final class CameraMetadataNativeWrapper {
    public static int copyBuf(Object metadata, long destination) {
        return -1;
    }

    public static int getBufSize(Object metadata) {
        return 0;
    }

    public static long getMetadataPtr(Object metadata) {
        return 0L;
    }

    public static ConcurrentHashMap<?, ?> getVendorTagId(CaptureResult result) {
        return new ConcurrentHashMap<>();
    }
}
