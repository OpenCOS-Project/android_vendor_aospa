package com.oplus.inner.hardware.fingerprint;

import android.hardware.fingerprint.FingerprintManager;

public final class FingerprintManagerWrapper {
    public interface OpticalFingerprintListenerCallbackWrapper {
        void onOpticalFingerprintUpdate(int state);
    }

    public static int getFailedAttempts(FingerprintManager manager) {
        return 0;
    }

    public static long getLockoutAttemptDeadline(FingerprintManager manager) {
        return 0L;
    }

    public static void hideFingerprintIcon(FingerprintManager manager) {}

    public static void showFingerprintIcon(FingerprintManager manager) {}

    public static void regsiterOpticalFingerprintListener(FingerprintManager manager,
            OpticalFingerprintListenerCallbackWrapper callback) {}
}
