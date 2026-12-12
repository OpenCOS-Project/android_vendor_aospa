package com.oppo.os;

import android.os.Parcel;
import android.os.Parcelable;

public final class WaveformEffect implements Parcelable {
    public static final Parcelable.Creator<WaveformEffect> CREATOR = new Parcelable.Creator<WaveformEffect>() {
        @Override
        public WaveformEffect createFromParcel(Parcel source) {
            return new WaveformEffect(source);
        }

        @Override
        public WaveformEffect[] newArray(int size) {
            return new WaveformEffect[size];
        }
    };

    private final int effectType;
    private final int strength;
    private final boolean loop;
    private final int ringtoneType;
    private final boolean customized;
    private final String ringtonePath;
    private final boolean useStrengthSetting;
    private final boolean asynchronous;
    private final int usageHint;

    private WaveformEffect(int type) {
        effectType = type;
        strength = -1;
        loop = false;
        ringtoneType = -1;
        customized = false;
        ringtonePath = "";
        useStrengthSetting = true;
        asynchronous = false;
        usageHint = 0;
    }

    private WaveformEffect(Parcel source) {
        effectType = source.readInt();
        strength = source.readInt();
        loop = source.readBoolean();
        ringtoneType = source.readInt();
        customized = source.readBoolean();
        ringtonePath = source.readString();
        useStrengthSetting = source.readBoolean();
        asynchronous = source.readBoolean();
        usageHint = source.readInt();
    }

    public int getEffectType() {
        return effectType;
    }

    public static final class Builder {
        private int effectType = -1;

        public Builder() {}

        public Builder setEffectType(int type) {
            effectType = type;
            return this;
        }

        public WaveformEffect build() {
            return new WaveformEffect(effectType);
        }
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(effectType);
        dest.writeInt(strength);
        dest.writeBoolean(loop);
        dest.writeInt(ringtoneType);
        dest.writeBoolean(customized);
        dest.writeString(ringtonePath);
        dest.writeBoolean(useStrengthSetting);
        dest.writeBoolean(asynchronous);
        dest.writeInt(usageHint);
    }
}
