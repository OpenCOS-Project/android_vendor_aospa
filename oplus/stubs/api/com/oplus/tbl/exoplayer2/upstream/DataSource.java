package com.oplus.tbl.exoplayer2.upstream;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface DataSource extends DataReader {
    interface Factory {
        DataSource createDataSource();
    }

    long open(DataSpec spec) throws IOException;
    void close() throws IOException;
    Uri getUri();
    Map<String, List<String>> getResponseHeaders();
    void addTransferListener(TransferListener listener);


}
