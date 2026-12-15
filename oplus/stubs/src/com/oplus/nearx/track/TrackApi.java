package com.oplus.nearx.track;

/** @hide */
public class TrackApi {
    public static final Companion Companion = new Companion();

    public static class c {
    }

    public static class Companion {
        public static void a(android.app.Application application, c config) {
        }

        public TrackApi getInstance(long id) {
            return new TrackApi();
        }

        public void staticInitIfUninitialized(android.app.Application application,
                StaticConfig config) {
        }
    }

    public static class Config {
        public static class Builder {
            public Builder(String arg0, String arg1) {
            }

            public Config build() {
                return new Config();
            }
        }
    }

    public static class StaticConfig {
        public static class Builder {
            public Builder(String arg0) {
            }

            public StaticConfig build() {
                return new StaticConfig();
            }

            public Builder enableLog(boolean arg0) {
                return this;
            }

            public Builder enableTrackInCurrentProcess(boolean arg0) {
                return this;
            }

            public Builder setStorageFilePrefix(String arg0) {
                return this;
            }

            public Builder defaultToDeviceProtectedStorage(boolean arg0) {
                return this;
            }

        }
    }

    public static TrackApi getInstance(long id) {
        return new TrackApi();
    }

    public static void staticInitIfUninitialized(android.app.Application application,
            StaticConfig config) {
    }

    public static void a(android.app.Application application, c config) {
    }

    public static void m(boolean arg0) {
    }

    public boolean init(Config config) {
        return false;
    }

    public void track(String arg0, String arg1, java.util.Map arg2) {
    }
}
