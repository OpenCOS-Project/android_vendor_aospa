package com.heytap.baselib.utils;

import android.content.Context;

public final class ClientIdUtils {
    public static final ClientIdUtils INSTANCE = new ClientIdUtils();

    public String getClientId(Context context) {
        return "";
    }
    public java.util.Map buildIdMap(android.content.Context context) {
        return new java.util.HashMap<>();
    }

    public void writeLocalId(android.content.Context arg0, java.lang.String arg1) {  }

    public java.lang.String readLocalIdFromMcsControlPullMsgInfoFilePath() { return ""; }

    public com.heytap.baselib.utils.IDResult getLocalId(android.content.Context arg0) { return new com.heytap.baselib.utils.IDResult() {}; }

    public java.lang.String refreshClientIdForImei(android.content.Context arg0) { return ""; }

    public com.heytap.baselib.utils.IDResult obtainClientId(android.content.Context arg0, boolean arg1) { return new com.heytap.baselib.utils.IDResult() {}; }

    public com.heytap.baselib.utils.IDResult readLocalIdFromSdcard(android.content.Context arg0) { return new com.heytap.baselib.utils.IDResult() {}; }

    public com.heytap.baselib.utils.IDResult getClientIdWithRetCode(android.content.Context arg0) { return new com.heytap.baselib.utils.IDResult() {}; }

    public com.heytap.baselib.utils.IDResult getIMEI(android.content.Context arg0) { return new com.heytap.baselib.utils.IDResult() {}; }

    public com.heytap.baselib.utils.IDResult getClientIdFromSdcard(android.content.Context arg0) { return new com.heytap.baselib.utils.IDResult() {}; }

    public com.heytap.baselib.utils.IDResult obtainPhoneClientId(android.content.Context arg0, boolean arg1) { return new com.heytap.baselib.utils.IDResult() {}; }

    public com.heytap.baselib.utils.IDResult result = new com.heytap.baselib.utils.IDResult() {};

    public static java.lang.String EMPTY_ID = "";

    public static java.lang.String NAME_CLIENT_INFO = "";

    public static java.lang.String KEY_CLIENT_ID = "";

    public java.lang.String MCS_HIDDEN_FILE_STORAGE_PATH = "";

    public java.lang.String localIdCache = "";

    public static java.lang.String KEY_LOCAL_ID = "";

    public static java.lang.String EXTRAS_KEY_CLIENT_ID = "";

    public java.lang.String MCS_CONTROL_PULL_MSG_INFO_FILE_PATH = "";

    public java.lang.String CLIENT_INFO_FILE_PATH = "";

    public java.lang.String refreshClientId(android.content.Context arg0) { return ""; }
    public java.lang.String tryNewClientId(android.content.Context arg0) { return ""; }
    public static java.lang.String EXTRAS_KEY_GEN = "";
}
