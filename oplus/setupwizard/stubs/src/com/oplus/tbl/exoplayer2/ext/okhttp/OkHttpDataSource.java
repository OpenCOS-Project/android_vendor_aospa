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
}
