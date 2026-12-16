package com.heytap.log;

import android.content.Context;

import com.heytap.log.core.bean.TimerCheckParam;
import com.heytap.log.nx.http.INxHttpClient;

public final class Settings {
    public interface ICustomIDProvider {
    default java.lang.String getCustomID() { return ""; }
}
    public interface IImeiProvider {
    default java.lang.String getImei() { return ""; }
}
    public interface IOpenIdProvider {
        String getDuid();
        String getGuid();
        String getOuid();
    }
    public interface IFlushCallback {
    default void flushAllProcess() {  }
}

    private Context mContext;
    private boolean mDebug;
    private int mConsoleLogLevel;
    private int mFileLogLevel;
    private String mPath = "";
    private String mRegion = "";
    private String mBusiness = "";
    private String mCacheDir = "";
    private int mEnv;
    private int mFileExpireDays;
    private int mFisrtCacheSize;
    private int mLoganMMapLength;
    private long mMaxFile;
    private long mMaxQueue;
    private long mMinSDCard;
    private long mAllLogsFileSize;
    private String mMdpName = "";
    private String mMdpSecret = "";
    private String mNamePrefix = "";
    private String mNxLogKey = "";
    private String mSubType = "";
    private String mTracePkg = "";
    private String mUploadPath = "";
    private ICustomIDProvider mCustomIdProvider;
    private IImeiProvider mImeiProvider;
    private IOpenIdProvider mOpenIdProvider;
    private IFlushCallback mFlushCallback;
    private TimerCheckParam mTimerCheckParam;
    private INxHttpClient mNxHttpClient;
    private INetAvailable mNetAvailable;
    private boolean mEnableNet;
    private boolean mEnableRegNet;
    private boolean mEnableStreamUpload;
    private boolean mEnableOBus;
    private boolean mEnableDog4;

    public void setDebug(boolean enabled) { mDebug = enabled; }
    public boolean isDebug() { return mDebug; }
    public void setConsoleLogLevel(int level) { mConsoleLogLevel = level; }
    public int getConsoleLogLevel() { return mConsoleLogLevel; }
    public void setFileLogLevel(int level) { mFileLogLevel = level; }
    public int getFileLogLevel() { return mFileLogLevel; }
    public String getPath() { return mPath; }
    public void setPath(String path) { mPath = path; }
    public String getRegion() { return mRegion; }
    public void setRegion(String region) { mRegion = region; }
    public String getBusiness() { return mBusiness; }
    public void setBusiness(String business) { mBusiness = business; }
    public String getCacheDir() { return mCacheDir; }
    public void setCacheDir(String dir) { mCacheDir = dir; }
    public int getEnv() { return mEnv; }
    public void setEnv(int env) { mEnv = env; }
    public int getFileExpireDays() { return mFileExpireDays; }
    public void setFileExpireDays(int days) { mFileExpireDays = days; }
    public int getFisrtCacheSize() { return mFisrtCacheSize; }
    public void setFisrtCacheSize(int size) { mFisrtCacheSize = size; }
    public int getLoganMMapLength() { return mLoganMMapLength; }
    public void setLoganMMapLength(int length) { mLoganMMapLength = length; }
    public long getMaxFile() { return mMaxFile; }
    public void setMaxFile(long value) { mMaxFile = value; }
    public long getMaxQueue() { return mMaxQueue; }
    public void setMaxQueue(long value) { mMaxQueue = value; }
    public long getMinSDCard() { return mMinSDCard; }
    public void setMinSDCard(long value) { mMinSDCard = value; }
    public long getAllLogsFileSize() { return mAllLogsFileSize; }
    public void setAllLogsFileSize(long value) { mAllLogsFileSize = value; }
    public String getMdpName() { return mMdpName; }
    public void setMdpName(String name) { mMdpName = name; }
    public String getMdpSecret() { return mMdpSecret; }
    public void setMdpSecret(String secret) { mMdpSecret = secret; }
    public String getNamePrefix() { return mNamePrefix; }
    public void setNamePrefix(String prefix) { mNamePrefix = prefix; }
    public String getNxLogKey() { return mNxLogKey; }
    public void setNxLogKey(String key) { mNxLogKey = key; }
    public String getSubType() { return mSubType; }
    public void setSubType(String type) { mSubType = type; }
    public String getTracePkg() { return mTracePkg; }
    public void setTracePkg(String pkg) { mTracePkg = pkg; }
    public String getUploadPath() { return mUploadPath; }
    public void setUploadPath(String path) { mUploadPath = path; }
    public Context getContext() { return mContext; }
    public void setContext(Context context) { mContext = context; }
    public ICustomIDProvider getCustomIdProvider() { return mCustomIdProvider; }
    public void setCustomIdProvider(ICustomIDProvider provider) { mCustomIdProvider = provider; }
    public IImeiProvider getImeiProvider() { return mImeiProvider; }
    public void setImeiProvider(IImeiProvider provider) { mImeiProvider = provider; }
    public IOpenIdProvider getOpenIdProvider() { return mOpenIdProvider; }
    public void setOpenIdProvider(IOpenIdProvider provider) { mOpenIdProvider = provider; }
    public IFlushCallback getFlushCallback() { return mFlushCallback; }
    public void setFlushCallback(IFlushCallback callback) { mFlushCallback = callback; }
    public TimerCheckParam getTimerCheckParam() { return mTimerCheckParam; }
    public void setTimerCheckParam(TimerCheckParam param) { mTimerCheckParam = param; }
    public INxHttpClient getNxHttpClient() { return mNxHttpClient; }
    public INxHttpClient getiNxHttpClient() { return mNxHttpClient; }
    public void setNxHttpClient(INxHttpClient client) { mNxHttpClient = client; }
    public INetAvailable getiNetAvailable() { return mNetAvailable; }
    public void setiNetAvailable(INetAvailable available) { mNetAvailable = available; }
    public boolean isEnableNet() { return mEnableNet; }
    public void setEnableNet(boolean enabled) { mEnableNet = enabled; }
    public boolean isEnableRegNet() { return mEnableRegNet; }
    public void setEnableRegNet(boolean enabled) { mEnableRegNet = enabled; }
    public boolean isEnableStreamUpload() { return mEnableStreamUpload; }
    public void setEnableStreamUpload(boolean enabled) { mEnableStreamUpload = enabled; }
    public boolean isEnableOBus() { return mEnableOBus; }
    public void setEnableOBus(boolean enabled) { mEnableOBus = enabled; }
    public boolean isEnableDog4() { return mEnableDog4; }
    public void setEnableDog4(boolean enabled) { mEnableDog4 = enabled; }
    public String getCopyDirection(Context context) { return ""; }
    public static String getSdcardDirection(Context context) { return ""; }

    public static final class Builder {
        private final Settings mSettings = new Settings();

        public Builder(Context context, String app, String key, String name,
                ICustomIDProvider id, IOpenIdProvider openId) {
            mSettings.mContext = context;
            mSettings.mCustomIdProvider = id;
            mSettings.mOpenIdProvider = openId;
        }

        public Builder(Context context, String app, String key, String name,
                IImeiProvider imei, IOpenIdProvider openId) {
            mSettings.mContext = context;
            mSettings.mImeiProvider = imei;
            mSettings.mOpenIdProvider = openId;
        }

        public Builder consoleLogLevel(int level) { mSettings.mConsoleLogLevel = level; return this; }
        public Builder fileExpireDays(int days) { mSettings.mFileExpireDays = days; return this; }
        public Builder fileLogLevel(int level) { mSettings.mFileLogLevel = level; return this; }
        public Builder setDebug(boolean enabled) { mSettings.mDebug = enabled; return this; }
        public Builder setTracePkg(String name) { mSettings.mTracePkg = name; return this; }
        public Builder setRegion(String region) { mSettings.mRegion = region; return this; }
        public Builder setNetAvailable(INetAvailable availability) {
            mSettings.mNetAvailable = availability;
            return this;
        }
        public Builder logNamePrefix(String prefix) { mSettings.mNamePrefix = prefix; return this; }
        public Builder setProcessName(String name) { return this; }
        public Builder enableNet(boolean enabled) { mSettings.mEnableNet = enabled; return this; }
        public Builder enableRegNet(boolean enabled) { mSettings.mEnableRegNet = enabled; return this; }
        public Builder enableStreamUpload(boolean enabled) {
            mSettings.mEnableStreamUpload = enabled;
            return this;
        }
        public Builder setEnableDog4(boolean enabled) { mSettings.mEnableDog4 = enabled; return this; }
        public Builder setEnv(int env) { mSettings.mEnv = env; return this; }
        public Builder setFisrtCacheSize(int size) { mSettings.mFisrtCacheSize = size; return this; }
        public Builder setFlushCallback(IFlushCallback callback) {
            mSettings.mFlushCallback = callback;
            return this;
        }
        public Builder setLoganMMapLength(int length) {
            mSettings.mLoganMMapLength = length;
            return this;
        }
        public Builder setMaxFile(long value) { mSettings.mMaxFile = value; return this; }
        public Builder setMaxQueue(long value) { mSettings.mMaxQueue = value; return this; }
        public Builder setMinSDCard(long value) { mSettings.mMinSDCard = value; return this; }
        public Builder setAllLogsFileSize(long value) {
            mSettings.mAllLogsFileSize = value;
            return this;
        }
        public Builder setNxClient(INxHttpClient client) {
            mSettings.mNxHttpClient = client;
            return this;
        }
        public Builder setTimerCheckParam(TimerCheckParam param) {
            mSettings.mTimerCheckParam = param;
            return this;
        }
        public String generateIsolatedPaths(Settings settings) { return ""; }
        public Settings checkParam(Settings settings, Context context) { return settings; }
        public Builder j(int value) { return this; }
        public Builder h(String value) { return this; }
        public Builder l(String value) { return this; }
        public Builder m(String value) { return this; }
        public String g(Settings settings) { return ""; }
        public Settings build() { return mSettings; }
        public Settings build(Context context) { mSettings.mContext = context; return mSettings; }
    
    public com.heytap.log.Settings a(android.content.Context arg0) { return null; }

    public com.heytap.log.Settings a() { return null; }


    public void c(java.lang.String arg0) {  }

    public void d(java.lang.String arg0) {  }

    public void b(int arg0) {  }

    public void b(java.lang.String arg0) {  }


    public com.heytap.log.Settings a = null;
}


    public static java.lang.String access$000(android.content.Context arg0) { return null; }

    public static void access$000(com.heytap.log.Settings arg0, java.lang.String arg1) {  }

    public static void access$100(com.heytap.log.Settings arg0, java.lang.String arg1) {  }

    public static void access$200(com.heytap.log.Settings arg0, java.lang.String arg1) {  }

    public static void access$300(com.heytap.log.Settings arg0, com.heytap.log.INetAvailable arg1) {  }

    public static java.lang.String access$400(android.content.Context arg0) { return null; }

    public static void access$500(com.heytap.log.Settings arg0, java.lang.String arg1) {  }

    public static void access$600(com.heytap.log.Settings arg0, com.heytap.log.nx.http.INxHttpClient arg1) {  }

    public static void access$700(com.heytap.log.Settings arg0, com.heytap.log.core.bean.TimerCheckParam arg1) {  }

    public static void access$800(com.heytap.log.Settings arg0, long arg1) {  }

    public com.heytap.log.INetAvailable b() { return null; }

    public com.heytap.log.INetAvailable c() { return null; }

    public void setiNxHttpClient(com.heytap.log.nx.http.INxHttpClient arg0) {  }

    public int A;

    public static java.lang.String TAG = null;

    public android.content.Context a;

    public long allLogsFileSize;

    public java.lang.String b;

    public java.lang.String business;

    public java.lang.String c;

    public java.lang.String cacheDir;

    public int consoleLogLevel;

    public android.content.Context context;

    public java.lang.String d;

    public java.lang.String e;

    public boolean enableDog4;

    public boolean enableNet;

    public boolean enableOBus;

    public boolean enableRegNet;

    public boolean enableStreamUpload;

    public int env;

    public com.heytap.log.Settings.IOpenIdProvider f;

    public int fileExpireDays;

    public int fileLogLevel;

    public int fisrtCacheSize;

    public com.heytap.log.Settings.IFlushCallback flushCallback;

    public com.heytap.log.Settings.IImeiProvider g;

    public java.lang.String h;

    public int i;

    public com.heytap.log.Settings.ICustomIDProvider iCustomIDProvider;

    public com.heytap.log.Settings.IImeiProvider iImeiProvider;

    public com.heytap.log.INetAvailable iNetAvailable;

    public com.heytap.log.nx.http.INxHttpClient iNxHttpClient;

    public boolean isDebug;

    public int j;

    public int k;

    public java.lang.String l;

    public java.lang.String mProcessName;

    public long maxQueue;

    public java.lang.String mdpName;

    public java.lang.String mdpSecret;

    public java.lang.String namePrefix;

    public java.lang.String nxLogKey;

    public com.heytap.log.Settings.IOpenIdProvider openIdProvider;

    public long p;

    public java.lang.String path;

    public java.lang.String q;

    public long r;

    public java.lang.String region;

    public boolean s;

    public java.lang.String subType;

    public long t;

    public com.heytap.log.core.bean.TimerCheckParam timerCheckParam;

    public java.lang.String tracePkg;

    public long u;

    public java.lang.String uploadPath;

    public long v;

    public int w;

    public long x;

    public long y;

    public int z;

    public java.lang.String o = "";

    public com.heytap.log.core.bean.c n = null;

    public com.heytap.log.nx.http.c m = null;








    public static java.lang.String a(android.content.Context arg0) { return ""; }
}
