package com.heytap.log;

import android.content.Context;

public final class Settings {
    public interface ICustomIDProvider {}

    public interface IImeiProvider {}

    public interface IOpenIdProvider {
        String getDuid();
        String getGuid();
        String getOuid();
    }

    public void setConsoleLogLevel(int level) {}

    public void setFileLogLevel(int level) {}

    public String getPath() {
        return "";
    }

    public static final class Builder {
        public Builder(Context context, String app, String key, String name,
                ICustomIDProvider id, IOpenIdProvider openId) {}

        public Builder(Context context, String app, String key, String name,
                IImeiProvider imei, IOpenIdProvider openId) {}

        public Builder consoleLogLevel(int level) {
            return this;
        }

        public Builder fileExpireDays(int days) {
            return this;
        }

        public Builder fileLogLevel(int level) {
            return this;
        }

        public Builder setDebug(boolean enabled) {
            return this;
        }

        public Builder setTracePkg(String name) {
            return this;
        }

        public Builder setRegion(String region) {
            return this;
        }

        public Builder setNetAvailable(INetAvailable availability) {
            return this;
        }

        public Settings build() {
            return new Settings();
        }

        public Settings build(Context context) {
            return build();
        }
    }
}
