package com.oplus.inner.content.pm;

import android.app.ActivityThread;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.IPackageDataObserver;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import com.oplus.inner.os.storage.VolumeInfoWrapper;
import java.util.List;

public final class PackageManagerWrapper {
    public interface IPackageDataObserverWrapper {
        void onRemoveCompleted(String packageName, boolean succeeded);
    }

    private static IPackageDataObserver observer(IPackageDataObserverWrapper callback) {
        return new IPackageDataObserver.Stub() {
            @Override
            public void onRemoveCompleted(String name, boolean succeeded) {
                if (callback != null) callback.onRemoveCompleted(name, succeeded);
            }
        };
    }

    public static void deleteApplicationCacheFiles(Context context, String name,
            IPackageDataObserverWrapper callback) {
        context.getPackageManager().deleteApplicationCacheFiles(name, observer(callback));
    }

    public static void deleteApplicationCacheFilesAsUser(Context context, String name, int userId,
            IPackageDataObserverWrapper callback) {
        context.getPackageManager().deleteApplicationCacheFilesAsUser(name, userId, observer(callback));
    }

    public static ComponentName getHomeActivities(PackageManager manager, List<ResolveInfo> activities) {
        return manager.getHomeActivities(activities);
    }

    public static int installExistingPackageAsUser(String name, int reason, int userId) {
        try {
            return ActivityThread.getPackageManager().installExistingPackageAsUser(name, userId,
                    0, reason, null);
        } catch (RemoteException failure) {
            return PackageManager.INSTALL_FAILED_INTERNAL_ERROR;
        }
    }

    public static int movePackage(PackageManager manager, String name, VolumeInfoWrapper volume) {
        return manager.movePackage(name, volume.unwrap());
    }

    public static void clearCachedIconForActivity(PackageManager manager, ComponentName activity) {}

    public static Drawable getUxIconDrawable(PackageManager manager, Drawable icon, boolean adaptive) {
        return icon;
    }

    public static Drawable getUxIconDrawable(PackageManager manager, String name, Drawable icon,
            boolean adaptive) {
        return icon;
    }
}
