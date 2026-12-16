package com.heytap.usercenter.accountsdk.http;

public final class AccountNameTask {
    public interface onReqAccountCallback {
        void onReqStart();
        void onReqLoading();
        void onReqFinish(Object result);
    }
}
