package com.oplus.inner.os;

import android.os.FileUtils;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;

public final class FileUtilsWrapper {
    public static boolean copyFile(File source, File destination) {
        return FileUtils.copyFile(source, destination);
    }

    public static String readTextFile(File file, int max, String ellipsis) throws IOException {
        return FileUtils.readTextFile(file, max, ellipsis);
    }

    public static int setPermissions(FileDescriptor file, int mode, int uid, int gid) {
        return FileUtils.setPermissions(file, mode, uid, gid);
    }
}
