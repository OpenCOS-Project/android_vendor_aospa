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

    public Builder(com.oppo.os.WaveformEffect arg0) { }
    public com.oppo.os.WaveformEffect.Builder setEffectStrength(int arg0) { return this; }
    public com.oppo.os.WaveformEffect.Builder setStrengthSettingEnabled(boolean arg0) { return this; }
    public com.oppo.os.WaveformEffect.Builder setAsynchronous(boolean arg0) { return this; }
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

    public static android.util.SparseIntArray WAVEFORMINDEX_EFFECTS = new android.util.SparseIntArray();

    public static android.util.ArrayMap RINGTONE_FILENAME_TITLE = new android.util.ArrayMap();

    public static android.util.ArrayMap RINGTONE_TITLE_EFFECTS = new android.util.ArrayMap();

    public static android.util.SparseLongArray WAVEFORM_EFFECT_DURATION = new android.util.SparseLongArray();

    public static android.util.SparseIntArray RTPINDEX_EFFECTS = new android.util.SparseIntArray();

    public boolean equals(java.lang.Object arg0) { return false; }
    public static java.lang.String getRingtoneTitle(java.lang.String arg0) { return ""; }
    public static int getRingtoneWaveFormEffect(java.lang.String arg0) { return 0; }
    public long[] getWaveFormDurationArray() { return new long[0]; }
    public long[] getWaveFormDurationArray(int arg0) { return new long[0]; }
    public int[] getWaveFormIndexArray() { return new int[0]; }
    public int[] getWaveFormIndexArray(int arg0) { return new int[0]; }
    public int getWaveFormNodeType() { return 0; }
    public int hashCode() { return 0; }
    public java.lang.String toString() { return ""; }
    public static int EFFECT_CUSTOMIZED_CONFLICT = 0;
    public static int EFFECT_CUSTOMIZED_CONVERGE = 0;
    public static int EFFECT_CUSTOMIZED_RUSH_LEFT_TO_RIGHT = 0;
    public static int EFFECT_CUSTOMIZED_SPREAD_OUT = 0;
    public static int EFFECT_CUSTOMIZED_THREE_DIMENSION_TOUCH = 0;
    public static int EFFECT_INVALID = 0;
    public static int EFFECT_MODERATE_SHORT_VIBRATE_ONCE = 0;
    public static int EFFECT_MODERATE_SHORT_VIBRATE_TRIPLE = 0;
    public static int EFFECT_MODERATE_SHORT_VIBRATE_TWICE = 0;
    public static int EFFECT_NOTIFICATION_HEARTBEAT = 0;
    public static int EFFECT_NOTIFICATION_RAPID = 0;
    public static int EFFECT_NOTIFICATION_REMIND = 0;
    public static int EFFECT_NOTIFICATION_STREAK = 0;
    public static int EFFECT_NOTIFICATION_SYMPHONIC = 0;
    public static int EFFECT_RINGTONE_ABOUT_SCHOOL = 0;
    public static int EFFECT_RINGTONE_BLISS = 0;
    public static int EFFECT_RINGTONE_BRIGHT = 0;
    public static int EFFECT_RINGTONE_CHILDHOOD = 0;
    public static int EFFECT_RINGTONE_COMMUTING = 0;
    public static int EFFECT_RINGTONE_DREAM = 0;
    public static int EFFECT_RINGTONE_FIREFLY = 0;
    public static int EFFECT_RINGTONE_FUN = 0;
    public static int EFFECT_RINGTONE_GATHERING = 0;
    public static int EFFECT_RINGTONE_GAZE = 0;
    public static int EFFECT_RINGTONE_GLITTERING = 0;
    public static int EFFECT_RINGTONE_GRANULES = 0;
    public static int EFFECT_RINGTONE_HARP = 0;
    public static int EFFECT_RINGTONE_HEARTY = 0;
    public static int EFFECT_RINGTONE_IMPRESSION = 0;
    public static int EFFECT_RINGTONE_INGENIOUS = 0;
    public static int EFFECT_RINGTONE_INSTANT = 0;
    public static int EFFECT_RINGTONE_JOY = 0;
    public static int EFFECT_RINGTONE_LAKESIDE = 0;
    public static int EFFECT_RINGTONE_LIFESTYLE = 0;
    public static int EFFECT_RINGTONE_MEMORIES = 0;
    public static int EFFECT_RINGTONE_MESSY = 0;
    public static int EFFECT_RINGTONE_MUSIC = 0;
    public static int EFFECT_RINGTONE_NIGHT = 0;
    public static int EFFECT_RINGTONE_NOVIBRATE = 0;
    public static int EFFECT_RINGTONE_OVERTONE = 0;
    public static int EFFECT_RINGTONE_PASSIONATE = 0;
    public static int EFFECT_RINGTONE_PERCUSSION = 0;
    public static int EFFECT_RINGTONE_PLAYGROUND = 0;
    public static int EFFECT_RINGTONE_PURE = 0;
    public static int EFFECT_RINGTONE_RECEIVE = 0;
    public static int EFFECT_RINGTONE_RELAX = 0;
    public static int EFFECT_RINGTONE_REMINISCENCE = 0;
    public static int EFFECT_RINGTONE_RIPPLE = 0;
    public static int EFFECT_RINGTONE_SILENCE = 0;
    public static int EFFECT_RINGTONE_SILENCE_FROM_AFAR = 0;
    public static int EFFECT_RINGTONE_SIMPLE = 0;
    public static int EFFECT_RINGTONE_SPLASH = 0;
    public static int EFFECT_RINGTONE_STARS = 0;
    public static int EFFECT_RINGTONE_SUMMER = 0;
    public static int EFFECT_RINGTONE_TOYS = 0;
    public static int EFFECT_RINGTONE_TRAVEL = 0;
    public static int EFFECT_RINGTONE_VISION = 0;
    public static int EFFECT_SGAME_DOUBLE_KILL = 0;
    public static int EFFECT_SGAME_FIRST_BLOOD = 0;
    public static int EFFECT_SGAME_GODLIKE = 0;
    public static int EFFECT_SGAME_KILLING_SPREE = 0;
    public static int EFFECT_SGAME_LEGENDARY = 0;
    public static int EFFECT_SGAME_PANTA_KILL = 0;
    public static int EFFECT_SGAME_RAMPAGE = 0;
    public static int EFFECT_SGAME_TRIBLE_KILL = 0;
    public static int EFFECT_SGAME_ULTRA_KILL = 0;
    public static int EFFECT_SGAME_UNSTOPPABLE = 0;
    public static int EFFECT_VIBRATE_WITH_RINGTONE = 0;
    public static int EFFECT_WEAKEST_SHORT_VIBRATE_ONCE = 0;
    public static int EFFECT_WEAK_SHORT_VIBRATE_ONCE = 0;
    public static int RTP_INDEX_ABOUT_SCHOOL = 0;
    public static int RTP_INDEX_BLISS = 0;
    public static int RTP_INDEX_BRIGHT = 0;
    public static int RTP_INDEX_CHILDHOOD = 0;
    public static int RTP_INDEX_COMMUTING = 0;
    public static int RTP_INDEX_DREAM = 0;
    public static int RTP_INDEX_ERROR_MESSAGE = 0;
    public static int RTP_INDEX_FIREFLY = 0;
    public static int RTP_INDEX_FUN = 0;
    public static int RTP_INDEX_GATHERING = 0;
    public static int RTP_INDEX_GAZE = 0;
    public static int RTP_INDEX_GLITTERING = 0;
    public static int RTP_INDEX_GRANULES = 0;
    public static int RTP_INDEX_HARP = 0;
    public static int RTP_INDEX_HEARTBEAT = 0;
    public static int RTP_INDEX_HEARTY = 0;
    public static int RTP_INDEX_IMPRESSION = 0;
    public static int RTP_INDEX_INGENIOUS = 0;
    public static int RTP_INDEX_INSTANT = 0;
    public static int RTP_INDEX_JOY = 0;
    public static int RTP_INDEX_LAKESIDE = 0;
    public static int RTP_INDEX_LIFESTYLE = 0;
    public static int RTP_INDEX_MEMORIES = 0;
    public static int RTP_INDEX_MESSY = 0;
    public static int RTP_INDEX_MUSIC = 0;
    public static int RTP_INDEX_NIGHT = 0;
    public static int RTP_INDEX_OVERTONE = 0;
    public static int RTP_INDEX_PASSIONATE = 0;
    public static int RTP_INDEX_PERCUSSION = 0;
    public static int RTP_INDEX_PLAYGROUND = 0;
    public static int RTP_INDEX_PURE = 0;
    public static int RTP_INDEX_RAPID = 0;
    public static int RTP_INDEX_RECEIVE = 0;
    public static int RTP_INDEX_RELAX = 0;
    public static int RTP_INDEX_REMIND = 0;
    public static int RTP_INDEX_REMINISCENCE = 0;
    public static int RTP_INDEX_RIPPLE = 0;
    public static int RTP_INDEX_SGAME_DOUBLE_KILL = 0;
    public static int RTP_INDEX_SGAME_FIRST_BLOOD = 0;
    public static int RTP_INDEX_SGAME_GODLIKE = 0;
    public static int RTP_INDEX_SGAME_KILLING_SPREE = 0;
    public static int RTP_INDEX_SGAME_LEGENDARY = 0;
    public static int RTP_INDEX_SGAME_PANTA_KILL = 0;
    public static int RTP_INDEX_SGAME_RAMPAGE = 0;
    public static int RTP_INDEX_SGAME_TRIBLE_KILL = 0;
    public static int RTP_INDEX_SGAME_ULTRA_KILL = 0;
    public static int RTP_INDEX_SGAME_UNSTOPPABLE = 0;
    public static int RTP_INDEX_SILENCE = 0;
    public static int RTP_INDEX_SILENCE_FROM_AFAR = 0;
    public static int RTP_INDEX_SIMPLE = 0;
    public static int RTP_INDEX_SPLASH = 0;
    public static int RTP_INDEX_SPREAD_OUT = 0;
    public static int RTP_INDEX_STARS = 0;
    public static int RTP_INDEX_STREAK = 0;
    public static int RTP_INDEX_SUMMER = 0;
    public static int RTP_INDEX_SYMPHONIC = 0;
    public static int RTP_INDEX_TOYS = 0;
    public static int RTP_INDEX_TRAVEL = 0;
    public static int RTP_INDEX_VISION = 0;
    public static int STRENGTH_LIGHT = 0;
    public static int STRENGTH_MEDIUM = 0;
    public static int STRENGTH_STRONG = 0;
    public static java.lang.String TAG = "";
    public static int WAVEFORM_INDEX_MODERATE_SHORT = 0;
    public static int WAVEFORM_INDEX_RUSH_LEFT_TO_RIGHT = 0;
    public static int WAVEFORM_INDEX_THREE_DIMENSION_TOUCH = 0;
    public static int WAVEFORM_INDEX_WEAKEST_SHORT = 0;
    public static int WAVEFORM_INDEX_WEAK_SHORT = 0;
    public static int WAVEFORM_NODE_INVALID = 0;
    public static int WAVEFORM_NODE_RAM = 0;
    public static int WAVEFORM_NODE_RTP = 0;
    public static int WAVEFORM_INDEX_CONFLICT = 0;
    public static int WAVEFORM_INDEX_CONVERGE = 0;
    public boolean getAsynchronous() { return false; }
    public int EFFECT_CUSTOMIZED_ATTACH_TO_MIDDLE = 0;
    public int EFFECT_CUSTOMIZED_BREATHE_SPREAD_OUT = 0;
    public int EFFECT_CUSTOMIZED_LONG_VIBRATE = 0;
    public int EFFECT_CUSTOMIZED_STRONG_GRANULAR = 0;
    public int EFFECT_CUSTOMIZED_STRONG_ONE_SENCOND = 0;
    public int EFFECT_CUSTOMIZED_STRONG_POINTFOUR_SENCOND = 0;
    public int EFFECT_CUSTOMIZED_WEAK_GRANULAR = 0;
    public int RTP_INDEX_ATTACH_TO_MIDDLE = 0;
    public int RTP_INDEX_BREATHE_SPREAD_OUT = 0;
    public int RTP_INDEX_LONG_VIBRATE = 0;
    public int RTP_INDEX_STRONG_ONE_SENCOND = 0;
    public int RTP_INDEX_STRONG_POINTFOUR_SENCOND = 0;
    public int WAVEFORM_INDEX_STRONG_GRANULAR = 0;
    public int WAVEFORM_INDEX_WEAK_GRANULAR = 0;
}
