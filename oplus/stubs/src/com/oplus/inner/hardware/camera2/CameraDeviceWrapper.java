package com.oplus.inner.hardware.camera2;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Handler;
import java.util.List;

public final class CameraDeviceWrapper {
    public static void createCustomCaptureSession(CameraDevice camera, InputConfiguration input,
            List<OutputConfiguration> outputs, int mode, CameraCaptureSession.StateCallback callback,
            Handler handler) throws CameraAccessException {
        camera.createCustomCaptureSession(input, outputs, mode, callback, handler);
    }
}
