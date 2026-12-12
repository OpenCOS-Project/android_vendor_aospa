package com.oplus.inner.os.storage;

import android.app.ActivityThread;
import android.content.Context;
import android.os.storage.StorageManager;
import android.os.storage.VolumeInfo;

public final class StorageManagerWrapper {
    public static void registerListener(Context context, StorageEventListenerWrapper listener) {
        context.getSystemService(StorageManager.class).registerListener(listener);
    }

    public static void unregisterListener(Context context, StorageEventListenerWrapper listener) {
        context.getSystemService(StorageManager.class).unregisterListener(listener);
    }

    public static VolumeInfoWrapper getSDCardVolumeInfo() {
        Context context = ActivityThread.currentApplication();
        if (context == null) return null;
        StorageManager manager = context.getSystemService(StorageManager.class);
        if (manager == null) return null;
        for (VolumeInfo volume : manager.getVolumes()) {
            if (volume.getType() == VolumeInfo.TYPE_PUBLIC && volume.getDisk() != null
                    && volume.getDisk().isSd()) {
                return new VolumeInfoWrapper(volume);
            }
        }
        return null;
    }
}
