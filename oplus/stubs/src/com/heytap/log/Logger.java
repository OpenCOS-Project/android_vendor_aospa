package com.heytap.log;

import com.heytap.log.uploader.UploadManager;

public final class Logger {
    private static final ISimpleLog SILENT = (tag, message) -> {};

    public Logger() {}

    public ISimpleLog getSimpleLog() {
        return SILENT;
    }

    public void init(Settings settings) {}

    public void reportUpload(int code, String name, UploadManager.ReportUploaderListener listener) {}
}
