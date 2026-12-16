package com.heytap.log;

import com.heytap.log.uploader.UploadManager;

public final class Logger {
    private static final ISimpleLog SIMPLE_LOG = new ISimpleLog() { };

    public Logger() { }

    public void flush(boolean arg0) { }

    public ISimpleLog getSimpleLog() { return SIMPLE_LOG; }

    public void init(Settings arg0) { }

    public void reportUpload(int arg0, String arg1,
            UploadManager.ReportUploaderListener arg2) { }
}
