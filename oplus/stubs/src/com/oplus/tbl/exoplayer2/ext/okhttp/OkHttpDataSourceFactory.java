package com.oplus.tbl.exoplayer2.ext.okhttp;

import android.net.Uri;
import com.oplus.tbl.exoplayer2.upstream.DataSpec;
import com.oplus.tbl.exoplayer2.upstream.HttpDataSource;
import com.oplus.tbl.exoplayer2.upstream.TransferListener;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import okhttp3.Call;

public final class OkHttpDataSourceFactory extends HttpDataSource.BaseFactory {
    public OkHttpDataSourceFactory(Call.Factory callFactory, String userAgent) {}

    @Override
    protected HttpDataSource createDataSourceInternal(HttpDataSource.RequestProperties properties) {
        return new UnavailableSource();
    }

    private static final class UnavailableSource implements HttpDataSource {
        @Override
        public long open(DataSpec spec) throws IOException {
            throw new IOException("Network preview is unavailable");
        }

        @Override
        public int read(byte[] buffer, int offset, int length) throws IOException {
            throw new IOException("No network preview is open");
        }

        @Override
        public int getResponseCode() {
            return -1;
        }

        @Override
        public Map<String, List<String>> getResponseHeaders() {
            return Collections.emptyMap();
        }

        @Override
        public Uri getUri() {
            return null;
        }

        @Override
        public void close() {}

        @Override
        public void addTransferListener(TransferListener listener) {}

        @Override
        public void setRequestProperty(String name, String value) {}

        @Override
        public void clearRequestProperty(String name) {}

        @Override
        public void clearAllRequestProperties() {}
    }


    public com.oplus.tbl.exoplayer2.upstream.TransferListener listener = null;

    public java.lang.String userAgent = "";

    public OkHttpDataSourceFactory(okhttp3.Call.Factory arg0) { }
    public OkHttpDataSourceFactory(okhttp3.Call.Factory arg0, java.lang.String arg1, com.oplus.tbl.exoplayer2.upstream.TransferListener arg2) { }
    public okhttp3.Call.Factory callFactory;
}
