package com.oplus.customize.coreapp.configmanager.configprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;

public final class AppFeatureProvider extends ContentProvider {
    private static final String PREVENT_MODE_DEFAULT_OFF =
            "com.android.systemui.prevent_mode_default_off";
    private static final String[] COLUMNS = {"_id", "featurename", "parameters", "lists"};

    @Override
    public boolean onCreate() {
        return true;
    }

    private static boolean requestsPreventMode(String selection, String[] selectionArgs) {
        if (selectionArgs != null) {
            for (String feature : selectionArgs) {
                if (PREVENT_MODE_DEFAULT_OFF.equals(feature)) {
                    return true;
                }
            }
        }
        return selection == null || (selection.startsWith("featurename in(")
                && selection.contains("'" + PREVENT_MODE_DEFAULT_OFF + "'"));
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs,
            String sortOrder) {
        String[] columns = projection == null || projection.length == 0 ? COLUMNS : projection;
        MatrixCursor cursor = new MatrixCursor(columns, 1);
        if (requestsPreventMode(selection, selectionArgs)) {
            MatrixCursor.RowBuilder row = cursor.newRow();
            for (String column : columns) {
                switch (column) {
                    case "_id":
                        row.add(1);
                        break;
                    case "featurename":
                        row.add(PREVENT_MODE_DEFAULT_OFF);
                        break;
                    case "parameters":
                        row.add("boolean:true");
                        break;
                    case "lists":
                        row.add("");
                        break;
                    default:
                        row.add(null);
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
