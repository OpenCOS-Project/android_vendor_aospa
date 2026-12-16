package com.heytap.log;

import android.content.Context;

public final class Settings {
    public interface ICustomIDProvider {
        default String getCustomID() { return ""; }
    }

    public interface IImeiProvider {
        default String getImei() { return ""; }
    }

    public interface IOpenIdProvider {
        default String getDuid() { return ""; }
        default String getGuid() { return ""; }
        default String getOuid() { return ""; }
    }

    public interface IFlushCallback {
        default void flushAllProcess() { }
    }

    public static final class Builder {
        public Builder(Context context, String arg1, String arg2, String arg3,
                ICustomIDProvider arg4, IOpenIdProvider arg5) { }

        public Builder(Context context, String arg1, String arg2, String arg3,
                IImeiProvider arg4, IOpenIdProvider arg5) { }

        public Settings build() { return new Settings(); }

        public Settings build(Context context) { return new Settings(); }

        public Builder consoleLogLevel(int arg0) { return this; }

        public Builder fileExpireDays(int arg0) { return this; }

        public Builder fileLogLevel(int arg0) { return this; }

        public Builder setDebug(boolean arg0) { return this; }

        public Builder setNetAvailable(INetAvailable arg0) { return this; }

        public Builder setRegion(String arg0) { return this; }

        public Builder setTracePkg(String arg0) { return this; }
    }
}
