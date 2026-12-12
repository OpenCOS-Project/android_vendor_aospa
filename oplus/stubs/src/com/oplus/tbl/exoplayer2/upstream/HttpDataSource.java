package com.oplus.tbl.exoplayer2.upstream;

import java.util.Map;

public interface HttpDataSource extends DataSource {
    final class RequestProperties {}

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
    }

    int getResponseCode();
    void setRequestProperty(String name, String value);
    void clearRequestProperty(String name);
    void clearAllRequestProperties();
}
