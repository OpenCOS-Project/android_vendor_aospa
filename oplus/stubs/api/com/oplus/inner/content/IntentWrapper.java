package com.oplus.inner.content;

import android.content.Intent;
import android.os.Process;
import android.os.UserHandle;

public final class IntentWrapper {
    private static final String FLAGS = "com.oplus.extra.OPLUS_FLAGS";
    private static final String USER = "com.oplus.extra.OPLUS_USER_ID";
    private static final String GAME = "com.oplus.extra.IS_FROM_GAME_SPACE";

    public static int getCallingUid(Intent intent) {
        return Process.INVALID_UID;
    }

    public static int getIsFromGameSpace(Intent intent) {
        return intent.getIntExtra(GAME, 0);
    }

    public static void setIsFromGameSpace(Intent intent, int value) {
        intent.putExtra(GAME, value);
    }

    public static int getOplusFlags(Intent intent) {
        return intent.getIntExtra(FLAGS, 0);
    }

    public static void setOplusFlags(Intent intent, int flags) {
        intent.putExtra(FLAGS, flags);
    }

    public static int getOplusUserId(Intent intent) {
        return intent.getIntExtra(USER, UserHandle.USER_NULL);
    }

    public static void setOplusUserId(Intent intent, int userId) {
        intent.putExtra(USER, userId);
    }
}
