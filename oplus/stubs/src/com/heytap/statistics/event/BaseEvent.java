package com.heytap.statistics.event;

public abstract class BaseEvent {
    public BaseEvent(java.lang.String arg0, java.lang.String arg1) { }

    public void setAppId(int arg0) {  }

    public void ensureAddDcsMsgId() {  }

    public long getDuration() { return 0L; }

    public BaseEvent(java.lang.String arg0, java.lang.String arg1, int arg2, long arg3) { }

    public java.lang.String getCategory() { return ""; }

    public java.lang.String isValidData() { return ""; }

    public java.lang.String getName() { return ""; }

    public int getCount() { return 0; }

    public BaseEvent(java.lang.String arg0, java.lang.String arg1, int arg2) { }

    public int getAppId() { return 0; }

    public long duration = 0L;

    public java.lang.String name = "";

    public int mAppId = 0;

    public java.util.Map extra = null;

    public java.lang.String category = "";

    public int count = 0;

    public BaseEvent() { }

    public void end() {  }
    public void fire(android.content.Context arg0) {  }
    public void setCategory(java.lang.String arg0) {  }
    public void setCount(int arg0) {  }
    public void setDuration(long arg0) {  }
    public void setName(java.lang.String arg0) {  }
    public void start() {  }
    public static java.lang.String DEFAULT_CATEGORY = "";
    public static int DEFAULT_COUNT = 0;
    public static int DEFAULT_DURATION = 0;
    public static java.lang.String KEY_DCS_MSG_ID = "";
    public static long TIME_SECONDS_PER_DAY = 0;
}
