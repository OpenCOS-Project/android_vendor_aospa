package com.oplus.inner.view;

import android.view.WindowManager;

public final class WindowManagerWrapper {
    public static final class LayoutParamsWrapper {
        public static int getHomeAndMenuKeyState(WindowManager.LayoutParams params) {
            return 0;
        }

        public static int getStatusBarStateByWindowManager(WindowManager.LayoutParams params) {
            return 0;
        }

        public static void setHomeAndMenuKeyState(WindowManager.LayoutParams params, int state) {}

        public static void setStatusBarStateByWindowManager(WindowManager.LayoutParams params, int state) {}
    }
}
