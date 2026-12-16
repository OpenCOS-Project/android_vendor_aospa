package com.oplus.tbl.exoplayer2.upstream;

import java.util.Map;

public interface HttpDataSource extends DataSource {
    final class RequestProperties {
    public void clearAndSet(java.util.Map arg0) {  }

    public void remove(java.lang.String arg0) {  }

    public void clear() {  }

    public java.util.Map getSnapshot() { return new java.util.HashMap<>(); }

    public void set(java.lang.String arg0, java.lang.String arg1) {  }

    public java.util.Map requestProperties = null;

    public java.util.Map requestPropertiesSnapshot = null;

    public void set(java.util.Map arg0) {  }
}

    interface Factory extends DataSource.Factory {
        @Override
        HttpDataSource createDataSource();
        RequestProperties getDefaultRequestProperties();
        Factory setDefaultRequestProperties(Map<String, String> properties);
    }

    abstract class BaseFactory implements Factory {
        private final RequestProperties properties = new RequestProperties();

        @Override
        public HttpDataSource createDataSource() {
            return createDataSourceInternal(properties);
        }

        protected abstract HttpDataSource createDataSourceInternal(RequestProperties properties);

        @Override
        public RequestProperties getDefaultRequestProperties() {
            return properties;
        }

        @Override
        public Factory setDefaultRequestProperties(Map<String, String> headers) {
            return this;
        }
    
    public com.oplus.tbl.exoplayer2.upstream.HttpDataSource.RequestProperties defaultRequestProperties = null;
}

    int getResponseCode();
    void setRequestProperty(String name, String value);
    void clearRequestProperty(String name);
    void clearAllRequestProperties();

    static boolean c(java.lang.String arg0) { return false; }

    static boolean lambda$static$0(java.lang.String arg0) { return false; }

    static boolean a(java.lang.String arg0) { return false; }

    static boolean b(java.lang.String arg0) { return false; }

    default void close() throws java.io.IOException {  }
    default java.util.Map getResponseHeaders() { return new java.util.HashMap<>(); }
    default long open(com.oplus.tbl.exoplayer2.upstream.DataSpec arg0) throws java.io.IOException { return 0; }
    default int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException { return 0; }
}
