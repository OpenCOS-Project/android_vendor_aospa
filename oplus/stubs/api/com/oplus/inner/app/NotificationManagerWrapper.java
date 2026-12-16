package com.oplus.inner.app;

import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.pm.ParceledListSlice;
import android.os.RemoteException;
import java.util.Collections;
import java.util.List;

public final class NotificationManagerWrapper {
    public static void createNotificationChannelGroups(String pkg, List<NotificationChannelGroup> groups)
            throws RemoteException {
        NotificationManager.getService().createNotificationChannelGroups(pkg, new ParceledListSlice<>(groups));
    }

    public static List<NotificationChannelGroup> getNotificationChannelGroups(String pkg)
            throws RemoteException {
        ParceledListSlice<NotificationChannelGroup> groups =
                NotificationManager.getService().getNotificationChannelGroups(pkg);
        return groups == null ? Collections.emptyList() : groups.getList();
    }
}
