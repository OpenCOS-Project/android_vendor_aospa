package com.oplus.tbl.exoplayer2.upstream;

public final class DataSpec {
    public com.oplus.tbl.exoplayer2.upstream.DataSpec.Builder buildUpon() { return null; }

    public boolean isFlagSet(int arg0) { return false; }

    public static java.lang.String getStringForHttpMethod(int arg0) { return ""; }

    public DataSpec(android.net.Uri arg0, long arg1, int arg2, byte[] arg3, java.util.Map arg4, long arg5, long arg6, java.lang.String arg7, int arg8, java.lang.Object arg9) { }

    public com.oplus.tbl.exoplayer2.upstream.DataSpec subrange(long arg0) { return this; }

    public DataSpec(android.net.Uri arg0, long arg1, long arg2, java.lang.String arg3, int arg4) { }

    public DataSpec(android.net.Uri arg0, int arg1, byte[] arg2, long arg3, long arg4, long arg5, java.lang.String arg6, int arg7, java.util.Map arg8) { }

    public DataSpec(android.net.Uri arg0) { }


    public DataSpec(android.net.Uri arg0, long arg1, long arg2) { }

    public DataSpec(android.net.Uri arg0, long arg1, long arg2, java.lang.String arg3) { }

    public com.oplus.tbl.exoplayer2.upstream.DataSpec subrange(long arg0, long arg1) { return this; }

    public com.oplus.tbl.exoplayer2.upstream.DataSpec withUri(android.net.Uri arg0) { return this; }

    public java.lang.String getHttpMethodString() { return ""; }

    public DataSpec(android.net.Uri arg0, int arg1, byte[] arg2, long arg3, long arg4, long arg5, java.lang.String arg6, int arg7) { }

    public DataSpec(android.net.Uri arg0, long arg1, long arg2, long arg3, java.lang.String arg4, int arg5) { }

    public DataSpec(android.net.Uri arg0, byte[] arg1, long arg2, long arg3, long arg4, java.lang.String arg5, int arg6) { }

    public long uriPositionOffset = 0L;

    public java.util.Map httpRequestHeaders = null;

    public java.lang.String key = "";

    public long absoluteStreamPosition = 0L;

    public long length = 0L;

    public int flags = 0;

    public java.lang.Object customData = null;

    public android.net.Uri uri = null;

    public byte[] httpBody = null;

    public long position = 0L;

    public int httpMethod = 0;

    public static class Builder {
        public Builder() { }
        public com.oplus.tbl.exoplayer2.upstream.DataSpec build() { return null; }
    }
}
