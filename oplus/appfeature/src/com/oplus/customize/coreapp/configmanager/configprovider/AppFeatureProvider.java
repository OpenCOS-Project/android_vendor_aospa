package com.oplus.customize.coreapp.configmanager.configprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;

public final class AppFeatureProvider extends ContentProvider {
    private static final String[] COLUMNS = {"_id", "featurename", "parameters", "lists"};

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs,
            String sortOrder) {
        String[] columns = projection == null || projection.length == 0 ? COLUMNS : projection;
        return new MatrixCursor(columns, 1);
    }

    @Override
    public String getType(Uri uri) {
        return "vnd.android.cursor.dir/vnd.oplus.appfeature";
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public Bundle call(String method, String arg, Bundle extras) {
        return new Bundle();
    }
}
