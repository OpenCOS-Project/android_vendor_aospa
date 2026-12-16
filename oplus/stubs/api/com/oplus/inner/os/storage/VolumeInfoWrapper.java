package com.oplus.inner.os.storage;

import android.os.storage.VolumeInfo;
import java.io.File;

public final class VolumeInfoWrapper {
    private final VolumeInfo volume;

    public VolumeInfoWrapper(VolumeInfo volume) {
        this.volume = volume;
    }

    public VolumeInfo unwrap() {
        return volume;
    }

    public String getId() {
        return volume.getId();
    }

    public String getFsUuid() {
        return volume.getFsUuid();
    }

    public File getPath() {
        return volume.getPath();
    }

    public String getStringPath() {
        File path = getPath();
        return path == null ? "" : path.getAbsolutePath();
    }

    public boolean isSd() {
        return volume.getDisk() != null && volume.getDisk().isSd();
    }
}
