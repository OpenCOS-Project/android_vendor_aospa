package com.oplus.inner.internal.policy;

import android.content.Context;
import android.view.Window;
import com.android.internal.policy.PhoneWindow;

public final class PhoneWindowWrapper {
    private final Window window;

    public PhoneWindowWrapper(Context context) {
        window = new PhoneWindow(context);
    }

    public Window getWindow() {
        return window;
    }
}
