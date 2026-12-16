package com.heytap.log.nx.obus;

public class StatisticsManager {

    public static com.heytap.log.nx.obus.StatisticsManager getInstance(android.content.Context arg0) { return null; }

    public static java.lang.String getMessageFromThrowable(java.lang.Throwable arg0) { return null; }

    public void init(boolean arg0) {  }

    public void reportStatistic(long arg0, java.lang.String arg1, java.lang.String arg2, java.util.Map arg3) {  }

    public void reportStatistic(android.content.Context arg0, java.lang.String arg1, com.heytap.log.nx.obus.TaskStatisicsBean arg2) {  }

    public void setEnableLog(boolean arg0) {  }

    public static int APP_ID = 0;

    public static int[] APP_KEY = null;

    public static int[] APP_SECRET = null;

    public static java.lang.String MSG_DRS_NOT_ACCESS = null;

    public static long STATISTICS_MODULE_ID = 0;

    public static java.lang.String TAG = null;

    public android.content.Context appContext;

    public boolean enableLog;

    public boolean isImplements;

    public boolean isInit;

    public com.heytap.log.Logger logger;

    public android.content.Context mContext;

    public static com.heytap.log.nx.obus.StatisticsManager sInstance = null;

    public StatisticsManager() {}

    public void init(com.heytap.log.nx.obus.StatConfigInfo arg0) {  }

    public java.util.Map convBeanToMap(com.heytap.log.nx.obus.TaskStatisicsBean arg0) { return new java.util.HashMap<>(); }

    public boolean checkAccessClass() { return false; }

    public StatisticsManager(com.heytap.log.Logger arg0, com.heytap.log.nx.obus.StatConfigInfo arg1) { }

    public void disableAfterNoClassDefFound(java.lang.NoClassDefFoundError arg0) {  }

    public void ensureInit() {  }

    public StatisticsManager(android.content.Context arg0) { }

    public com.heytap.log.nx.obus.StatConfigInfo configInfo = null;

    public java.util.Map getReportMap(com.heytap.log.nx.obus.TaskStatisicsBean arg0) { return new java.util.HashMap<>(); }
}
