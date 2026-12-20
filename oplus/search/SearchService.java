package com.android.settings.intelligence;

import android.app.Service;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class SearchService extends Service {
    private static final String SETTINGS = "com.android.settings";
    private static final String CONTRACT = "com.android.settings.intelligence.search.";
    private static final String MANAGER = CONTRACT + "external.ISettingsSearchManager";
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile List<Entry> index = List.of();

    private static String normalize(String text) {
        return Normalizer.normalize(text, Normalizer.Form.NFD)
                .replaceAll("[\\p{M}\\p{Pd}\\s]", "").toLowerCase(Locale.ROOT);
    }

    private static final class Entry {
        final String title;
        final String terms;
        final Intent intent;

        Entry(String title, String keywords, Intent intent) {
            this.title = title;
            this.terms = normalize(title + " " + keywords);
            this.intent = intent;
        }

        void write(Parcel out) {
            out.writeInt(1);
            TextUtils.writeToParcel(title, out, 0);
            TextUtils.writeToParcel(null, out, 0);
            TextUtils.writeToParcel(SETTINGS, out, 0);
            out.writeStringList(List.of());
            out.writeDouble(0);
            out.writeInt(0);
            out.writeString(CONTRACT + "ResultPayload");
            out.writeParcelable(intent, 0);
            out.writeString(null);
            out.writeString(intent.toUri(0));
            for (int i = 0; i < 15; i++) out.writeString(null);
            out.writeByte((byte) 0);
            out.writeInt(0);
            out.writeInt(0);
            out.writeFloat(0);
            out.writeString(intent.toUri(0));
            out.writeString(null);
            out.writeString(null);
        }
    }

    private synchronized void rebuild() {
        PackageManager pm = getPackageManager();
        LinkedHashMap<String, Entry> rows = new LinkedHashMap<>();
        try {
            for (ActivityInfo info : pm.getPackageInfo(SETTINGS,
                    PackageManager.GET_ACTIVITIES | PackageManager.GET_META_DATA).activities) {
                if (!info.enabled || !info.exported || info.labelRes == 0 || info.metaData == null
                        || !info.metaData.containsKey("com.android.settings.FRAGMENT_CLASS")) continue;
                String title = info.loadLabel(pm).toString();
                Intent intent = new Intent().setClassName(SETTINGS, info.name);
                rows.putIfAbsent(title, new Entry(title, "", intent));
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("SettingsSearch", "Settings missing", e);
        }
        try (Cursor c = getContentResolver().query(
                Uri.parse("content://com.android.settings/settings/indexables_raw"),
                null, null, null, null)) {
            while (c != null && c.moveToNext()) {
                String title = c.getString(1);
                String action = c.getString(9);
                if (TextUtils.isEmpty(title) || TextUtils.isEmpty(action)) continue;
                Intent intent = new Intent(action).setPackage(SETTINGS);
                if (!TextUtils.isEmpty(c.getString(11))) intent.setClassName(SETTINGS, c.getString(11));
                if (intent.resolveActivity(pm) != null) {
                    rows.put(title, new Entry(title, TextUtils.isEmpty(c.getString(5)) ? "" : c.getString(5), intent));
                }
            }
        } catch (RuntimeException e) {
            Log.w("SettingsSearch", "Failed to read raw index", e);
        }
        index = new ArrayList<>(rows.values());
    }

    private void notifyFinished(IBinder callback) {
        if (callback == null) return;
        Parcel data = Parcel.obtain();
        Parcel reply = Parcel.obtain();
        try {
            data.writeInterfaceToken(CONTRACT + "external.ISettingsSearchIndexingCallback");
            callback.transact(1, data, reply, 0);
            reply.readException();
        } catch (RemoteException e) {
            Log.w("SettingsSearch", "Index callback disconnected", e);
        } finally {
            data.recycle();
            reply.recycle();
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return new Binder() {
            @Override
            protected boolean onTransact(int code, Parcel data, Parcel reply, int flags)
                    throws RemoteException {
                if (code == INTERFACE_TRANSACTION) {
                    reply.writeString(MANAGER);
                    return true;
                }
                if (code < 1 || code > 24) return super.onTransact(code, data, reply, flags);
                data.enforceInterface(MANAGER);
                if (code == 1) {
                    data.readInt();
                    IBinder callback = data.readStrongBinder();
                    worker.execute(() -> {
                        rebuild();
                        notifyFinished(callback);
                    });
                    reply.writeNoException();
                } else if (code == 2) {
                    String query = data.readString();
                    String term = query == null ? "" : normalize(query);
                    if (index.isEmpty()) rebuild();
                    List<Entry> matches = new ArrayList<>();
                    for (Entry row : index) {
                        if (!term.isEmpty() && row.terms.contains(term)) matches.add(row);
                        if (matches.size() == 50) break;
                    }
                    reply.writeNoException();
                    reply.writeInt(matches.size());
                    for (Entry row : matches) row.write(reply);
                } else {
                    reply.writeNoException();
                    reply.writeInt(0);
                }
                return true;
            }
        };
    }

    @Override
    public void onDestroy() {
        worker.shutdown();
        super.onDestroy();
    }
}
