package com.oplus.inner.os.storage;

import android.os.storage.StorageEventListener;
import android.os.storage.VolumeInfo;

public class StorageEventListenerWrapper extends StorageEventListener {
    public StorageEventListenerWrapper() {}

    @Override
    public void onVolumeStateChanged(VolumeInfo volume, int oldState, int newState) {
        onVolumeStateChanged(new VolumeInfoWrapper(volume), oldState, newState);
    }

    public void onVolumeStateChanged(VolumeInfoWrapper volume, int oldState, int newState) {}
}
