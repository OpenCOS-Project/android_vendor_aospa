package com.oplus.osense;

import android.os.Bundle;

public interface IOplusUserAwareManagerExt {
    default boolean releaseSysResource(int handle) {
        return false;
    }

    default boolean removeKeyThread(String name, int pid, int tid) {
        return false;
    }

    default boolean reportAppGlThreadAdded(String name, int pid, int tid, int type) {
        return false;
    }

    default boolean reportAppGlThreadRemoved(String name, int pid, int tid) {
        return false;
    }

    default boolean reportKeyThread(String name, int pid, int tid, int type, Bundle data) {
        return false;
    }

    default boolean requestSysResource(int type, int duration, Bundle data) {
        return false;
    }
}
