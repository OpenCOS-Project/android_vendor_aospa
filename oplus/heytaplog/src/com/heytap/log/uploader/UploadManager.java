package com.heytap.log.uploader;

public class UploadManager {
    public static class ReportBody {
    }

    public interface ReportUploaderListener {
        default void onReporterFailed(String arg0, ReportBody arg1) { }

        default void onReporterSuccess(ResponseWrapper arg0) { }
    }

    public interface UploaderListener {
        default void onUploaderSuccess() { }

        default void onUploaderFailed(String arg0) { }
    }

    public interface UploadCheckerForCdnListener {
        default void onDontNeedUpload(String arg0) { }
    }
}
