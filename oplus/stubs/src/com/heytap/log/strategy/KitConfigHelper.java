package com.heytap.log.strategy;

public class KitConfigHelper {

    public KitConfigHelper() {}

    public static java.lang.String access$000() { return null; }

    public static void access$000(com.heytap.log.strategy.KitConfigHelper arg0, android.content.Context arg1, java.lang.String arg2) {  }

    public static long access$100() { return 0; }

    public static boolean access$100(com.heytap.log.strategy.KitConfigHelper arg0, android.content.Context arg1) { return false; }

    public static boolean access$102(com.heytap.log.strategy.KitConfigHelper arg0, boolean arg1) { return false; }

    public static boolean access$200(com.heytap.log.strategy.KitConfigHelper arg0, android.content.Context arg1) { return false; }

    public static void access$200(com.heytap.log.strategy.KitConfigHelper arg0, android.content.Context arg1, java.lang.String arg2) {  }

    public static void access$300(com.heytap.log.strategy.KitConfigHelper arg0, android.content.Context arg1) {  }

    public static void access$300(com.heytap.log.strategy.KitConfigHelper arg0, android.content.Context arg1, java.lang.String arg2) {  }

    public static void access$400(com.heytap.log.strategy.KitConfigHelper arg0, android.content.Context arg1) {  }

    public static boolean access$402(com.heytap.log.strategy.KitConfigHelper arg0, boolean arg1) { return false; }

    public static boolean access$502(com.heytap.log.strategy.KitConfigHelper arg0, boolean arg1) { return false; }

    public void add(java.lang.String arg0, com.heytap.log.Logger arg1) {  }

    public static void debug(java.lang.String arg0, java.lang.String arg1) {  }

    public static void doSynKitStrategyConfig(java.lang.String arg0) {  }

    public static void doSynKitTaskConfigs(java.lang.String arg0) {  }

    public static com.heytap.log.strategy.KitConfigHelper getInstance() { return null; }

    public com.heytap.log.Logger getLogger(java.lang.String arg0) { return null; }

    public boolean getStrategyMode(android.content.Context arg0) { return false; }

    public void init(android.content.Context arg0) {  }

    public boolean isCanAccessKit() { return false; }

    public boolean isCanUseKitMode() { return false; }

    public boolean isKitIpcAllowed(android.content.Context arg0) { return false; }

    public void raiseUploadTask(java.lang.String arg0, java.lang.String arg1) {  }

    public void reQueryKitConfig(android.content.Context arg0, java.lang.String arg1) {  }

    public void setDiableMode(boolean arg0) {  }

    public void syncKitConfigs(android.content.Context arg0) {  }

    public void unRegisterBroadcast(android.content.Context arg0) {  }

    public static java.lang.String KIT_STRATEGY_KEY = null;

    public static java.lang.String KIT_STRATEGY_PREV_TIME_KEY = null;

    public java.util.Map LoggerMap;

    public static long MILLIONS_TIME_UNIT = 0;

    public static int SEND_SYNC_KIT_CHANGE_MSG_INTERVAL = 0;

    public static java.lang.String SETTINGS_FULL_CONFIG_KEY = null;

    public static java.lang.String SETTINGS_KIT_LAST_START_TS_KEY = null;

    public static java.lang.String SETTINGS_KIT_START_INTERVAL_MS_KEY = null;

    public static java.lang.String SETTINGS_SALVAGE_CONFIG_KEY = null;

    public static java.lang.String TAG = null;

    public boolean canAccessKit;

    public boolean canUseKitMode;

    public android.content.Context context;

    public boolean diableMode;

    public static com.heytap.log.strategy.KitConfigHelper instance = null;

    public java.util.concurrent.atomic.AtomicBoolean isAlreadyReg;

    public java.util.concurrent.atomic.AtomicBoolean isInit;

    public boolean checkSimplifiedConfigMatch(android.content.Context arg0, java.lang.String arg1) { return false; }

    public java.lang.String loadSalvageConfigFromSettings(android.content.Context arg0) { return ""; }

    public static boolean checkKitClass() { return false; }

    public void syncKitModeWithAppStatus(android.content.Context arg0) {  }

    public com.heytap.log.strategy.CctrlStrategyEntity getStrategyConfig() { return null; }

    public com.heytap.log.strategy.CctrlStrategyEntity flushStrategyConfig() { return null; }

    public void flushConfigEffot(java.lang.String arg0) {  }

    public void reQueryKitConfig(android.content.Context arg0) {  }

    public void dynRegisterBroadcast(android.content.Context arg0) {  }

    public void syncConfigs(android.content.Context arg0, java.lang.String arg1) {  }

    public void syncConfigs(android.content.Context arg0) {  }

    public long readSettingsLong(android.content.Context arg0, java.lang.String arg1, long arg2) { return 0L; }

    public boolean canUseKitMode(android.content.Context arg0) { return false; }

    public boolean isAllowedBySp(java.lang.String arg0) { return false; }

    public static com.heytap.log.strategy.CctrlStrategyEntity convStrategyJsonToEntity(java.lang.String arg0) { return null; }

    public boolean hasLocalTaskByTraceId(long arg0, java.lang.String arg1) { return false; }

    public com.heytap.log.strategy.CctrlStrategyEntity loadStrategyEntity() { return null; }

    public boolean canAccessKit(android.content.Context arg0) { return false; }

    public boolean mspCanSupportService(android.content.Context arg0) { return false; }

    public java.lang.String filterConfigForCurrentApp(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2) { return ""; }

    public void reportSettingsRevTask(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2) {  }

    public boolean isFullConfig(java.lang.String arg0) { return false; }

    public java.lang.String loadFullConfigFromSettings(android.content.Context arg0) { return ""; }

    public void handleSalvageConfig(android.content.Context arg0, java.lang.String arg1) {  }

    public com.heytap.log.strategy.CctrlStrategyEntity strategyEntity = null;

    public com.heytap.log.brd.KitBrdcast kitBrdcast = null;

}
