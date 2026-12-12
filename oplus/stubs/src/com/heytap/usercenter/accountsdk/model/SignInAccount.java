package com.heytap.usercenter.accountsdk.model;

public class SignInAccount {
    public String deviceId = "";
    public String resultCode = "";
    public String resultMsg = "";
    public String token = "";
    public boolean isLogin;
    public BasicUserInfo userInfo;

    public SignInAccount() {}

    public String getDeviceId() {
        return deviceId;
    }

    public String getResultCode() {
        return resultCode;
    }

    public String getResultMsg() {
        return resultMsg;
    }

    public String getToken() {
        return token;
    }

    public boolean isLogin() {
        return isLogin;
    }

    public BasicUserInfo getUserInfo() {
        return userInfo;
    }
}
