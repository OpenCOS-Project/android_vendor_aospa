package com.heytap.usercenter.accountsdk.model;

public class BasicUserInfo implements java.io.Serializable {
    public static final String TAG = "BasicUserInfo";
    public String accountName = "";
    public String avatarUrl = "";
    public String boundEmail = "";
    public String boundPhone = "";
    public String classifyByAge = "";
    public String country = "";
    public String countryCallingCode = "";
    public String gender = "";
    public String jsonString = "";
    public String registerTime = "";
    public String ssoid = "";
    public String status = "";
    public String userName = "";
    public boolean userNameNeedModify;
    public long validTime;

    public BasicUserInfo() {}

    public String getAccountName() {
        return accountName;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public String getBoundEmail() {
        return boundEmail;
    }

    public String getBoundPhone() {
        return boundPhone;
    }

    public String getClassifyByAge() {
        return classifyByAge;
    }

    public String getCountry() {
        return country;
    }

    public String getCountryCallingCode() {
        return countryCallingCode;
    }

    public String getGender() {
        return gender;
    }

    public String getJsonString() {
        return jsonString;
    }

    public String getRegisterTime() {
        return registerTime;
    }

    public String getSsoid() {
        return ssoid;
    }

    public String getStatus() {
        return status;
    }

    public String getUserName() {
        return userName;
    }

    public boolean isUserNameNeedModify() {
        return userNameNeedModify;
    }

    public long getValidTime() {
        return validTime;
    }

    public static BasicUserInfo fromJson(String json) {
        return null;
    }

    public String toJson() {
        return "{}";
    }
}
