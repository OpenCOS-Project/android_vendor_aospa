package com.coloros.eventhub.sdk.aidl;

import android.os.Parcel;
import android.os.Parcelable;

public final class DeviceEvent implements Parcelable {
    public static final Parcelable.Creator<DeviceEvent> CREATOR = new Parcelable.Creator<DeviceEvent>() {
        @Override
        public DeviceEvent createFromParcel(Parcel source) {
            return new DeviceEvent(source);
        }

        @Override
        public DeviceEvent[] newArray(int size) {
            return new DeviceEvent[size];
        }
    };

    private final int eventType;
    private final int eventStateType;

    public DeviceEvent(int eventType, int eventStateType) {
        this.eventType = eventType;
        this.eventStateType = eventStateType;
    }

    public DeviceEvent(Parcel source) {
        this(source.readInt(), source.readInt());
    }

    public int getEventType() {
        return eventType;
    }

    public int getEventStateType() {
        return eventStateType;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(eventType);
        dest.writeInt(eventStateType);
    }
}
