package com.oplus.statistics;

public final class OTrackConfig {
    private OTrackConfig() {}

    public static final class Builder {
        public Builder() {}

        public OTrackConfig build() {
            return new OTrackConfig();
        }
    
    public int a;

    private java.lang.String appName;

    public int b;

    public java.lang.String c;

    public java.lang.String d;

    public java.lang.String e;

    private int env;

    private int headerFlag;

    private java.lang.String packageName;

    private java.lang.String versionName;

    public static int access$000(com.oplus.statistics.OTrackConfig.Builder arg0) {
        return 0;
    }

    public static java.lang.String access$100(com.oplus.statistics.OTrackConfig.Builder arg0) {
        return "";
    }

    public static java.lang.String access$200(com.oplus.statistics.OTrackConfig.Builder arg0) {
        return "";
    }

    public static java.lang.String access$300(com.oplus.statistics.OTrackConfig.Builder arg0) {
        return "";
    }

    public static int access$400(com.oplus.statistics.OTrackConfig.Builder arg0) {
        return 0;
    }

    public com.oplus.statistics.OTrackConfig.Builder enableGuidHeader() {
        return this;
    }

    public com.oplus.statistics.OTrackConfig.Builder enableImeiHeader() {
        return this;
    }

    public com.oplus.statistics.OTrackConfig.Builder enablePcbaHeader() {
        return this;
    }

    public com.oplus.statistics.OTrackConfig.Builder setAppName(java.lang.String arg0) {
        this.appName = arg0;
        return this;
    }

    public com.oplus.statistics.OTrackConfig.Builder setEnv(int arg0) {
        this.env = arg0;
        return this;
    }

    public com.oplus.statistics.OTrackConfig.Builder setPackageName(java.lang.String arg0) {
        this.packageName = arg0;
        return this;
    }

    public com.oplus.statistics.OTrackConfig.Builder setVersionName(java.lang.String arg0) {
        this.versionName = arg0;
        return this;
    }

    public com.oplus.statistics.OTrackConfig.Builder h(java.lang.String arg0) { return this; }

    public static int a(com.oplus.statistics.OTrackConfig.Builder arg0) { return 0; }

    public com.oplus.statistics.OTrackConfig f() { return null; }

    public static java.lang.String d(com.oplus.statistics.OTrackConfig.Builder arg0) { return ""; }

    public com.oplus.statistics.OTrackConfig.Builder i(java.lang.String arg0) { return this; }

    public static int e(com.oplus.statistics.OTrackConfig.Builder arg0) { return 0; }

    public com.oplus.statistics.OTrackConfig.Builder g(java.lang.String arg0) { return this; }

    public static java.lang.String b(com.oplus.statistics.OTrackConfig.Builder arg0) { return ""; }

    public static java.lang.String c(com.oplus.statistics.OTrackConfig.Builder arg0) { return ""; }





    public static java.lang.String g(com.oplus.statistics.OTrackConfig.Builder arg0) { return ""; }

    public static boolean f(com.oplus.statistics.OTrackConfig.Builder arg0) { return false; }


    public boolean imeiHeaderEnabled = false;

    public boolean pcbaHeaderEnabled = false;

    public boolean guidHeaderEnabled = false;

}

    public static final com.oplus.statistics.OTrackConfig DUMMY = null;

    public static final int ENV_DEBUG = 1;

    public static final int ENV_RELEASE = 0;

    public static final int HEADER_FLAG_GUID = 4;

    public static final int HEADER_FLAG_IMEI = 1;

    public static final int HEADER_FLAG_PCBA = 2;

    public int a;

    public int b;

    public java.lang.String c;

    public java.lang.String d;

    public java.lang.String e;

    private java.lang.String mAppName;

    private int mEnv;

    private int mHeaderFlag;

    private java.lang.String mPackageName;

    private java.lang.String mVersionName;

    private OTrackConfig(com.oplus.statistics.OTrackConfig.Builder arg0) {
    }

    public java.lang.String getAppName() {
        return mAppName;
    }

    public int getEnv() {
        return mEnv;
    }

    public int getHeaderFlag() {
        return mHeaderFlag;
    }

    public java.lang.String getPackageName() {
        return mPackageName;
    }

    public java.lang.String getVersionName() {
        return mVersionName;
    }




    public OTrackConfig(com.oplus.statistics.OTrackConfig.Builder arg0, com.oplus.statistics.a arg1) { }

    public java.lang.String e() { return ""; }

    public OTrackConfig(com.oplus.statistics.OTrackConfig.b arg0, com.oplus.statistics.OTrackConfig.a arg1) { }

    public java.lang.String a() { return ""; }

    public int c() { return 0; }

    public java.lang.String d() { return ""; }

    public void f(java.lang.String arg0) {  }

    public int b() { return 0; }

    public OTrackConfig(com.oplus.statistics.OTrackConfig.b arg0) { }



    public OTrackConfig(com.oplus.statistics.OTrackConfig.Builder arg0, int arg1) { }

    public com.oplus.drs.statistics.OTrackConfig toDrsConfig() { return null; }

    public static com.oplus.statistics.OTrackConfig f = null;

    public static class a { public a() { } }
    public static class b { public b() { } 
    public com.oplus.statistics.OTrackConfig f() { return null; }
    public com.oplus.statistics.OTrackConfig.b j(java.lang.String arg0) { return this; }
    public com.oplus.statistics.OTrackConfig.b g(java.lang.String arg0) { return this; }
    public com.oplus.statistics.OTrackConfig.b h(int arg0) { return this; }
    public com.oplus.statistics.OTrackConfig.b i(java.lang.String arg0) { return this; }
    public static int a(com.oplus.statistics.OTrackConfig.b arg0) { return 0; }
    public static java.lang.String b(com.oplus.statistics.OTrackConfig.b arg0) { return ""; }
    public static java.lang.String c(com.oplus.statistics.OTrackConfig.b arg0) { return ""; }
    public static java.lang.String d(com.oplus.statistics.OTrackConfig.b arg0) { return ""; }
    public static int e(com.oplus.statistics.OTrackConfig.b arg0) { return 0; }
    public com.oplus.statistics.OTrackConfig.b l(java.lang.String arg0) { return this; }
    public com.oplus.statistics.OTrackConfig.b m(java.lang.String arg0) { return this; }
    public com.oplus.statistics.OTrackConfig.b g() { return this; }
    public com.oplus.statistics.OTrackConfig.b h() { return this; }
    public com.oplus.statistics.OTrackConfig.b i() { return this; }
    public com.oplus.statistics.OTrackConfig.b k(int arg0) { return this; }
}

    public void setAppName(java.lang.String arg0) {  }
    public void setPackageName(java.lang.String arg0) {  }
    public void setVersionName(java.lang.String arg0) {  }
    public void g(java.lang.String arg0) {  }
    public void h(java.lang.String arg0) {  }
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public int j = 0;
    public int k = 0;
    public java.lang.String TAG = "";
}
