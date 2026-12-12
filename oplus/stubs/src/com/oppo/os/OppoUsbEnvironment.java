package com.oppo.os;

import android.content.Context;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.os.storage.VolumeInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public final class OppoUsbEnvironment {
    public static File getInternalSdDirectory(Context context) {
        return Environment.getExternalStorageDirectory();
    }

    public static String getInternalPath(Context context) {
        return getInternalSdDirectory(context).getAbsolutePath();
    }

    public static String getMultiappSdDirectory() {
        return "/storage/emulated/999";
    }

    private static List<String> removablePaths(Context context, boolean usb) {
        List<String> paths = new ArrayList<>();
        StorageManager manager = context == null ? null : context.getSystemService(StorageManager.class);
        if (manager == null) return paths;
        for (StorageVolume volume : manager.getStorageVolumes()) {
            File directory = volume.getDirectory();
            if (!volume.isRemovable() || directory == null) continue;
            VolumeInfo info = manager.findVolumeById(volume.getId());
            if (info == null || info.getDisk() == null) continue;
            if (usb ? info.getDisk().isUsb() : info.getDisk().isSd()) {
                paths.add(directory.getAbsolutePath());
            }
        }
        return paths;
    }

    public static String getExternalPath(Context context) {
        List<String> cards = removablePaths(context, false);
        return cards.isEmpty() ? "" : cards.get(0);
    }

    public static List<String> getOtgPath(Context context) {
        return removablePaths(context, true);
    }
}
