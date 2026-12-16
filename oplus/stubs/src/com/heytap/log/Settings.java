package com.heytap.log;

import android.content.Context;

import com.heytap.log.core.bean.TimerCheckParam;
import com.heytap.log.nx.http.INxHttpClient;

public final class Settings {
    public interface ICustomIDProvider {}
    public interface IImeiProvider {}
    public interface IOpenIdProvider {
        String getDuid();
        String getGuid();
        String getOuid();
    }
    public interface IFlushCallback {}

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
    public String getSdcardDirection(Context context) { return ""; }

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
    }
}
