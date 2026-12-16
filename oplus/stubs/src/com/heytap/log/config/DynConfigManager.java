package com.heytap.log.config;

public class DynConfigManager {

    public DynConfigManager() {}

    public DynConfigManager(com.heytap.log.Logger arg0) {}

    public boolean checkCheckTimes() { return false; }

    public void clearKitHistoryZipFiles() {  }

    public void createDefaultConfig(int arg0, int arg1) {  }

    public java.lang.String getBaggageInfos() { return null; }

    public java.lang.String getBaggageInfos(java.lang.String arg0) { return null; }

    public com.heytap.log.dto.TraceConfigDto getConfigDto() { return null; }

    public com.heytap.log.dto.TraceConfigDto getDefaultConfigDto() { return null; }

    public java.lang.String getLogPathToZip(com.heytap.log.Settings arg0) { return null; }

    public java.lang.String getLogPathToZip(com.heytap.log.Settings arg0, com.heytap.log.dto.TraceConfigDto arg1) { return null; }

    public java.lang.String getNxLogConfig() { return null; }

    public int getPriority() { return 0; }

    public java.lang.String getSpanContext() { return null; }

    public long getZipMaxFile() { return 0; }

    public boolean identityKeyWords(java.lang.String arg0, java.lang.String arg1) { return false; }

    public void init(int arg0, int arg1, com.heytap.log.core.bean.TimerCheckParam arg2) {  }

    public void isCheckConfig() {  }

    public boolean isPrint(int arg0) { return false; }

    public boolean isShow(int arg0) { return false; }

    public long remainCheckTimes() { return 0; }

    public void setCheckConfig(boolean arg0) {  }

    public void setConfigDto(com.heytap.log.dto.TraceConfigDto arg0) {  }

    public static java.lang.String CACHE_NX_DIR_KEY = null;

    public int DEFAULT_PER_DAY;

    public static java.lang.String DYN_CONFIG_KEY = null;

    public static java.lang.String DYN_KEYWORD_CONFIG_KEY = null;

    public java.lang.String DYN_NX_CONFIG_KEY;

    public static java.lang.String DYN_PERSIS_CONFIG_KEY = null;

    public static java.lang.String EFFORT = null;

    public static int HLOG_VAL = 0;

    public static java.lang.String LOG_NX_DIR_KEY = null;

    public java.lang.String MAX_TIME_PER_DAY;

    public static java.lang.String TAG = null;

    public java.lang.String commons;

    public boolean isAutoUpload;

    public boolean isCheckConfig;

    public boolean isImplementOtel;

    public com.heytap.log.Logger logger;

    public com.heytap.log.dto.TraceConfigDto mConfigDto;

    public com.heytap.log.dto.TraceConfigDto mDefaultConfigDto;

    public int priority;

    public com.heytap.log.ISimpleLog simpleLog;

    public void deleteDirZips(java.lang.String arg0, long arg1) {  }

    public static boolean isThisDay(long arg0) { return false; }

    public com.heytap.log.config.IDynConfig iDynConfig = null;

    public com.heytap.log.config.IDynConfig getiDynConfig() { return null; }
    public void setiDynConfig(com.heytap.log.config.IDynConfig arg0) {  }
}
