package com.oplus.inner.os.storage;

import android.os.storage.StorageVolume;

public final class StorageVolumeWrapper {
    public static String getPath(StorageVolume volume) {
        return volume.getPath();
    }

    public static int getFatVolumeId(StorageVolume volume) {
        return volume.getFatVolumeId();
    }

    public static int getReadOnlyType(StorageVolume volume) {
        return 0;
    }
}
