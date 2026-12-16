package com.coloros.eventhub.sdk.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArraySet;

public final class EventRequestConfig implements Parcelable {
    public static final Parcelable.Creator<EventRequestConfig> CREATOR = new Parcelable.Creator<EventRequestConfig>() {
        @Override
        public EventRequestConfig createFromParcel(Parcel source) {
            return new EventRequestConfig(source);
        }

        @Override
        public EventRequestConfig[] newArray(int size) {
            return new EventRequestConfig[size];
        }
    };

    private final ArraySet<DeviceEvent> events = new ArraySet<>();

    public EventRequestConfig() {}

    public EventRequestConfig(Parcel source) {
        ArraySet<?> values = source.readArraySet(DeviceEvent.class.getClassLoader());
        if (values != null) {
            for (Object value : values) {
                if (value instanceof DeviceEvent) events.add((DeviceEvent) value);
            }
        }
    }

    public ArraySet<DeviceEvent> getDeviceEventSet() {
        return events;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeArraySet(events);
    }

    public EventRequestConfig(android.util.ArraySet arg0) { }

    public java.util.HashSet getAllEvents() { return new java.util.HashSet<>(); }
}
