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
    
    public com.oppo.os.WaveformEffect.Builder setUsageHint(int arg0) { return this; }

    public com.oppo.os.WaveformEffect.Builder setIsRingtoneCustomized(boolean arg0) { return this; }

    public com.oppo.os.WaveformEffect.Builder setRingtoneVibrateType(int arg0) { return this; }

    public com.oppo.os.WaveformEffect.Builder setRingtoneFilePath(java.lang.String arg0) { return this; }

    public com.oppo.os.WaveformEffect.Builder setEffectLoop(boolean arg0) { return this; }

    public boolean mEffectLoop = false;

    public int mEffectType = 0;

    public int mRingtoneVibrateType = 0;

    public int mEffectStrength = 0;

    public boolean mStrengthSettingEnabled = false;

    public java.lang.String mRingtoneFilePath = "";

    public boolean mIsRingtoneCustomized = false;

    public boolean mAsynchronous = false;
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

    public static int access$002(com.oppo.os.WaveformEffect arg0, int arg1) { return 0; }

    public java.lang.String getRingtoneFilePath() { return ""; }

    public static int access$000(com.oppo.os.WaveformEffect arg0) { return 0; }

    public static boolean access$502(com.oppo.os.WaveformEffect arg0, boolean arg1) { return false; }

    public static int access$402(com.oppo.os.WaveformEffect arg0, int arg1) { return 0; }

    public boolean getStrengthSettingEnabled() { return false; }

    public boolean getIsRingtoneCustomized() { return false; }

    public static java.lang.String access$602(com.oppo.os.WaveformEffect arg0, java.lang.String arg1) { return ""; }

    public boolean getEffectLoop() { return false; }

    public static boolean access$302(com.oppo.os.WaveformEffect arg0, boolean arg1) { return false; }

    public int getEffectStrength() { return 0; }

    public WaveformEffect() { this(-1); }

    public static boolean access$702(com.oppo.os.WaveformEffect arg0, boolean arg1) { return false; }

    public static int access$202(com.oppo.os.WaveformEffect arg0, int arg1) { return 0; }

    public int getRingtoneVibrateType() { return 0; }

    public static boolean access$802(com.oppo.os.WaveformEffect arg0, boolean arg1) { return false; }

    public static android.util.SparseIntArray WAVEFORMINDEX_EFFECTS = null;

    public static android.util.ArrayMap RINGTONE_FILENAME_TITLE = null;

    public static android.util.ArrayMap RINGTONE_TITLE_EFFECTS = null;

    public static android.util.SparseLongArray WAVEFORM_EFFECT_DURATION = null;

    public static android.util.SparseIntArray RTPINDEX_EFFECTS = null;
}
