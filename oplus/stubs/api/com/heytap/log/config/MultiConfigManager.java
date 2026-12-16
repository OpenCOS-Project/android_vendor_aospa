package com.heytap.log.config;

public class MultiConfigManager {

    public MultiConfigManager(com.heytap.log.Logger arg0, java.lang.String arg1) {}

    public static com.heytap.log.Logger access$000(com.heytap.log.config.MultiConfigManager arg0) { return null; }

    public void addPushTaskInfo(java.lang.String arg0) {  }

    public void checkAllPushTask() {  }

    public void checkOPushPushTask(java.lang.String arg0) {  }

    public void clearOldTraceIds() {  }

    public java.lang.String convDtoToJson(com.heytap.log.dto.TraceConfigDto arg0) { return null; }

    public void deleteAllPushTaskInfo() {  }

    public void deletePushTaskInfo(long arg0) {  }

    public void doSynKitTaskConfigs(java.lang.String arg0) {  }

    public void findCurrentTraceDto() {  }

    public void findCurrentTraceDto(long arg0) {  }

    public com.heytap.log.dto.TraceConfigDto findDtoByTraceId(long arg0) { return null; }

    public void flushCurrentTraceDto() {  }

    public java.util.List getLocalTraceList() { return null; }

    public java.lang.String getPkgName() { return null; }

    public boolean isExsitPushTaskDto(com.heytap.log.dto.TraceConfigDto arg0) { return false; }

    public boolean isExsitPushTaskTraceId(long arg0) { return false; }

    public boolean isLocalTaskTraceId(long arg0) { return false; }

    public boolean isValidPushTaskDto(long arg0) { return false; }

    public boolean isValidPushTaskDto(com.heytap.log.dto.TraceConfigDto arg0) { return false; }

    public boolean isValidPushTaskDto(java.lang.String arg0) { return false; }

    public boolean isValidPushTaskTraceId(long arg0) { return false; }

    public void markPushTaskFinish(long arg0) {  }

    public void markPushTaskFinish(com.heytap.log.dto.TraceConfigDto arg0) {  }

    public void markPushTaskFinish(java.lang.String arg0) {  }

    public void noFindAndDeleteLocalTaskInfo(java.util.List arg0) {  }

    public com.heytap.log.dto.TraceConfigDto parserJsonToDto(java.lang.String arg0) { return null; }

    public com.heytap.log.dto.TraceConfigDto parserOpushJsonToDto(java.lang.String arg0) { return null; }

    public void refreshPushTastList() {  }

    public boolean updateMemoryCache() { return false; }

    public void updatePushTaskInfo(com.heytap.log.dto.TraceConfigDto arg0) {  }

    public void updatePushTaskInfo(java.lang.String arg0) {  }

    public void updatePushTaskInfo(java.util.List arg0) {  }

    public static long CHECK_UPLOAD_INTERVAL_TIME = 0;

    public static long DAY = 0;

    public long MAX_PUSH_TIME_DAY;

    public static java.lang.String TAG = null;

    public java.lang.String existPushInfo;

    public boolean existPushInfoChanged;

    public java.lang.String existSpKey;

    public com.heytap.log.Logger logger;

    public java.lang.String pkgName;

    public long prevCheckUploadTime;

    public MultiConfigManager() {}
}
