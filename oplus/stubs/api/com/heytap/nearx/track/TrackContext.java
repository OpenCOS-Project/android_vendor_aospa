package com.heytap.nearx.track;

public final class TrackContext {
    public static final Companion Companion = new Companion();

    public static final class Companion {
        private final TrackContext context = new TrackContext();

        public TrackContext get(long id) {
            return context;
        }
    }

    public void recordException(com.heytap.nearx.track.internal.db.ExceptionEntity arg0) {  }

    public void setExceptionProcess(com.heytap.nearx.track.IExceptionProcess arg0) {  }

    public void setConfig(com.heytap.nearx.track.TrackContext.ContextConfig arg0) {  }

    public void setNetworkAdapter(com.heytap.nearx.track.INetworkAdapter arg0) {  }

    public void removeExceptionProcess() {  }

    public void startUpload() {  }

    public static class ContextConfig {
        public ContextConfig() { }
    }

    public static com.heytap.nearx.track.TrackContext get(long arg0) { return null; }
}
