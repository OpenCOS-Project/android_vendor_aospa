package com.oplus.inner.content;

import android.content.Context;
import android.view.Display;
import java.io.File;

public final class ContextWrapper {
    public static Context createCredentialProtectedStorageContext(Context context) {
        return context.createCredentialProtectedStorageContext();
    }

    public static Display getDisplay(Context context) {
        return context.getDisplay();
    }

    public static File getSharedPreferencesPath(Context context, String name) {
        return context.getSharedPreferencesPath(name);
    }
}
