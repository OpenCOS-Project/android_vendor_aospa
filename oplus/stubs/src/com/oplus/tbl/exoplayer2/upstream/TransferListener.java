package com.oplus.tbl.exoplayer2.upstream;

public interface TransferListener {
    default void onTransferEnd(com.oplus.tbl.exoplayer2.upstream.DataSource arg0, com.oplus.tbl.exoplayer2.upstream.DataSpec arg1, boolean arg2) {  }

    default void onTransferStart(com.oplus.tbl.exoplayer2.upstream.DataSource arg0, com.oplus.tbl.exoplayer2.upstream.DataSpec arg1, boolean arg2) {  }

    default void onTransferInitializing(com.oplus.tbl.exoplayer2.upstream.DataSource arg0, com.oplus.tbl.exoplayer2.upstream.DataSpec arg1, boolean arg2) {  }

    default void onBytesTransferred(com.oplus.tbl.exoplayer2.upstream.DataSource arg0, com.oplus.tbl.exoplayer2.upstream.DataSpec arg1, boolean arg2, int arg3) {  }
}
