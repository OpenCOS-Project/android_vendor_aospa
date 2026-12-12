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
    }
}
