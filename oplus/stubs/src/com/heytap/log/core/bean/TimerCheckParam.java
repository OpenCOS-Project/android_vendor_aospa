package com.heytap.log.core.bean;

public class TimerCheckParam {

    public TimerCheckParam() {}

    public long getDelayRetrySecond() { return 0; }

    public int getTimesPerDay() { return 0; }

    public boolean isEnableDelayRetry() { return false; }

    public boolean isEnableTimerCheck() { return false; }

    public void setDelayRetrySecond(long arg0) {  }

    public void setEnableDelayRetry(boolean arg0) {  }

    public void setEnableTimerCheck(boolean arg0) {  }

    public void setTimesPerDay(int arg0) {  }

    public long delayRetrySecond;

    public boolean enableDelayRetry;

    public boolean enableTimerCheck;

    public int timesPerDay;
}
