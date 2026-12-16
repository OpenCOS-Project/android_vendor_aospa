package com.oplus.inner.os;

import android.os.Parcel;
import android.util.ArraySet;

public final class ParcelWrapper {
    public static ArraySet<?> readArraySet(Parcel parcel, ClassLoader loader) {
        return parcel.readArraySet(loader);
    }

    public static String[] readStringArray(Parcel parcel) {
        return parcel.createStringArray();
    }

    public static void writeArraySet(Parcel parcel, ArraySet<?> values) {
        parcel.writeArraySet(values);
    }
}
