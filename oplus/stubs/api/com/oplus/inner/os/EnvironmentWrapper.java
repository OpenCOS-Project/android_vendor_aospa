package com.oplus.inner.os;

import android.os.Environment;
import java.io.File;

public final class EnvironmentWrapper {
    public static File getVendorDirectory() {
        return Environment.getVendorDirectory();
    }
}
