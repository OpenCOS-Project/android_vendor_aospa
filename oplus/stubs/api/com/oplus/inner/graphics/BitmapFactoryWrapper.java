package com.oplus.inner.graphics;

import android.graphics.BitmapFactory;

public final class BitmapFactoryWrapper {
    public static final class OptionsWrapper {
        public static boolean getInPostProc(BitmapFactory.Options options) {
            return false;
        }

        public static void setInPostProc(BitmapFactory.Options options, boolean enabled) {}
    }
}
