package com.oplus.inner.content.pm;

import android.content.pm.PackageInstaller;
import android.os.IBinder;
import android.os.IInterface;

public final class PackageInstallerWrapper {
    public static IInterface getPackageInstaller(PackageInstaller installer) {
        return null;
    }

    public static void setPackageInstaller(PackageInstaller installer, IBinder binder) {}

    public static final class SessionWrapper {
        public static IInterface getSession(PackageInstaller.Session session) {
            return null;
        }

        public static void setSession(PackageInstaller.Session session, IBinder binder) {}
    }
}
