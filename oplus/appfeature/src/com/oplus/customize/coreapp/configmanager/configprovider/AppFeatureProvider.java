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
        MatrixCursor cursor = new MatrixCursor(columns, 1);
        if (selectionArgs != null) {
            for (String feature : selectionArgs) {
                if ("com.android.systemui.prevent_mode_default_off".equals(feature)) {
                    Object[] row = new Object[columns.length];
                    for (int i = 0; i < columns.length; i++) {
                        switch (columns[i]) {
                            case "_id":
                                row[i] = 1;
                                break;
                            case "featurename":
                                row[i] = feature;
                                break;
                            case "parameters":
                                row[i] = "boolean:true";
                                break;
                            case "lists":
                                row[i] = "";
                                break;
                            default:
                                row[i] = null;
                                break;
                        }
                    }
                    cursor.addRow(row);
                }
            }
        }
        return cursor;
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
