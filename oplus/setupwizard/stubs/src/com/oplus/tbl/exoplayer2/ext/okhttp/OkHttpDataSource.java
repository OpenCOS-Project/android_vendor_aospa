package com.oplus.tbl.exoplayer2.ext.okhttp;

import com.oplus.tbl.exoplayer2.upstream.TransferListener;
import okhttp3.CacheControl;
import okhttp3.Call;

public final class OkHttpDataSource {
    private OkHttpDataSource() {}

    public static final class Factory {
        public Factory(Call.Factory callFactory) {}

        public Factory setUserAgent(String userAgent) {
            return this;
        }

        public Factory setTransferListener(TransferListener transferListener) {
            return this;
        }

        public Factory setCacheControl(CacheControl cacheControl) {
            return this;
        }
    
    public com.oplus.tbl.exoplayer2.ext.okhttp.OkHttpDataSource.Factory setDefaultRequestProperties(java.util.Map arg0) { return this; }

    public com.oplus.tbl.exoplayer2.ext.okhttp.OkHttpDataSource createDataSource() { return null; }

    public com.oplus.tbl.exoplayer2.upstream.HttpDataSource.RequestProperties defaultRequestProperties = null;

    public com.oplus.tbl.exoplayer2.upstream.TransferListener transferListener = null;

    public java.lang.String userAgent = "";

    public com.oplus.tbl.exoplayer2.upstream.HttpDataSource.RequestProperties getDefaultRequestProperties() { return null; }
}

    public void closeConnectionQuietly() {  }

    public int readInternal(byte[] arg0, int arg1, int arg2) { return 0; }

    public void skipInternal() {  }

    public boolean opened = false;

    public static byte[] SKIP_BUFFER = null;

    public long bytesToSkip = 0L;

    public com.oplus.tbl.exoplayer2.upstream.DataSpec dataSpec = null;

    public java.io.InputStream responseByteStream = null;

    public long bytesRead = 0L;

    public long bytesSkipped = 0L;

    public long bytesToRead = 0L;

    public com.oplus.tbl.exoplayer2.upstream.HttpDataSource.RequestProperties requestProperties = null;

    public OkHttpDataSource(okhttp3.Call.Factory arg0, java.lang.String arg1, okhttp3.CacheControl arg2, com.oplus.tbl.exoplayer2.upstream.HttpDataSource.RequestProperties arg3) { }
    public long bytesRead() { return 0; }
    public long bytesRemaining() { return 0; }
    public long bytesSkipped() { return 0; }
    public void clearAllRequestProperties() {  }
    public void clearRequestProperty(java.lang.String arg0) {  }
    public void close() {  }
    public int getResponseCode() { return 0; }
    public java.util.Map getResponseHeaders() { return new java.util.HashMap<>(); }
    public android.net.Uri getUri() { return null; }
    public long open(com.oplus.tbl.exoplayer2.upstream.DataSpec arg0) { return 0; }
    public int read(byte[] arg0, int arg1, int arg2) { return 0; }
    public void setRequestProperty(java.lang.String arg0, java.lang.String arg1) {  }
    public OkHttpDataSource(okhttp3.Call.Factory arg0) { }
    public OkHttpDataSource(okhttp3.Call.Factory arg0, java.lang.String arg1) { }
    public okhttp3.CacheControl cacheControl;
    public okhttp3.Call.Factory callFactory;
}
