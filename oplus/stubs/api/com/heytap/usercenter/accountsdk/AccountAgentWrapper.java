package com.heytap.usercenter.accountsdk;

import android.content.Context;
import android.os.Handler;
import com.heytap.service.accountsdk.IStatistics;
import com.heytap.usercenter.accountsdk.http.AccountNameTask.onReqAccountCallback;
import com.heytap.usercenter.accountsdk.model.AccountEntity;
import com.nearme.aidl.UserEntity;
import com.platform.usercenter.tools.env.IEnvConstant;

public class AccountAgentWrapper implements AccountAgentInterface {
    public static final String TAG = "AccountAgentWrapper";
    public Handler mLocalReqHandlerRef;
    public int mVersionCode;

    public AccountAgentWrapper() {}

    @Override
    public String getToken(Context context, String appId) {
        return "";
    }

    @Override
    public void getSignInAccount(Context context, String appId, onReqAccountCallback callback) {
        if (callback != null) {
            callback.onReqStart();
            callback.onReqFinish(null);
        }
    }

    @Override
    public void reqSignInAccount(Context context, String appId, onReqAccountCallback callback) {
        getSignInAccount(context, appId, callback);
    }

    public boolean isSingleUserVersion(Context context) {
        return false;
    }

    public int getVersionCode(Context context) {
        return 0;
    }

    @Override
    public AccountEntity getAccountEntity(Context context, String appId) {
        return null;
    }

    @Override
    public AccountResult getAccountResult(Context context, String appId) {
        return null;
    }

    @Override
    public String getAccountName(Context context, String appId) {
        return "";
    }

    @Override
    public String getUserName(Context context, String appId) {
        return "";
    }

    @Override
    public boolean hasUserCenterApp(Context context) {
        return false;
    }

    @Override
    public void init(Context context, IStatistics statistics, IEnvConstant environment) {}

    @Override
    public boolean isLogin(Context context, String appId) {
        return false;
    }

    public boolean isMultiAccountVersion(Context context) {
        return false;
    }

    public boolean isShowLoginPage() {
        return false;
    }

    @Override
    public boolean isSupportAccountCountry(Context context) {
        return false;
    }

    @Override
    public boolean isVersionUpV320(Context context) {
        return false;
    }

    public void jumpToUserCenter(Context context, String appId) {}

    public Handler provideHandler(Handler handler, int what) {
        return handler;
    }

    @Override
    public String reqAccountCountry(Context context) {
        return "";
    }

    @Override
    public void reqLogout(Context context, String appId) {}

    @Override
    public void reqReSignin(Context context, Handler handler, String appId) {}

    @Override
    public void reqToken(Context context, Handler handler, String appId) {}

    @Override
    public void sendSingleReqMessage(UserEntity user) {}

    public void sendUserMessage(Handler handler, UserEntity user) {}

    @Override
    public void startAccountSettingActivity(Context context, String appId) {}
}
