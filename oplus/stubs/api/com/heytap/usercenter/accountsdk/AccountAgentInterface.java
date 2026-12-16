package com.heytap.usercenter.accountsdk;

import android.content.Context;
import android.os.Handler;
import com.heytap.service.accountsdk.IStatistics;
import com.heytap.usercenter.accountsdk.http.AccountNameTask.onReqAccountCallback;
import com.heytap.usercenter.accountsdk.model.AccountEntity;
import com.nearme.aidl.UserEntity;
import com.platform.usercenter.tools.env.IEnvConstant;

public interface AccountAgentInterface {
    String getToken(Context context, String appId);
    void getSignInAccount(Context context, String appId, onReqAccountCallback callback);
    void reqSignInAccount(Context context, String appId, onReqAccountCallback callback);

    default AccountEntity getAccountEntity(Context context, String appId) {
        return null;
    }

    default AccountResult getAccountResult(Context context, String appId) {
        return null;
    }

    default String getAccountName(Context context, String appId) {
        return "";
    }

    default String getUserName(Context context, String appId) {
        return "";
    }

    default boolean hasUserCenterApp(Context context) {
        return false;
    }

    default boolean isLogin(Context context, String appId) {
        return false;
    }

    default boolean isSupportAccountCountry(Context context) {
        return false;
    }

    default boolean isVersionUpV320(Context context) {
        return false;
    }

    default String reqAccountCountry(Context context) {
        return "";
    }

    default void init(Context context, IStatistics statistics, IEnvConstant environment) {}

    default void reqLogout(Context context, String appId) {}

    default void reqReSignin(Context context, Handler handler, String appId) {}

    default void reqToken(Context context, Handler handler, String appId) {}

    default void sendSingleReqMessage(UserEntity user) {}

    default void startAccountSettingActivity(Context context, String appId) {}
}
