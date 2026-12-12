package com.heytap.nearx.track;

public final class TrackContext {
    public static final Companion Companion = new Companion();

    public static final class Companion {
        private final TrackContext context = new TrackContext();

        public TrackContext get(long id) {
            return context;
        }
    }
}
