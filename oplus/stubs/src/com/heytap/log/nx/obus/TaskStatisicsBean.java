package com.heytap.log.nx.obus;

public class TaskStatisicsBean {

    public TaskStatisicsBean(int arg0, long arg1, java.lang.String arg2, java.lang.String arg3, int arg4, java.lang.String arg5, long arg6) {}

    public TaskStatisicsBean(long arg0, java.lang.String arg1, java.lang.String arg2, int arg3, java.lang.String arg4, long arg5) {}

    public TaskStatisicsBean(long arg0, java.lang.String arg1, java.lang.String arg2, int arg3, java.lang.String arg4, long arg5, int arg6) {}

    public static void fillExtraData(android.content.Context arg0, com.heytap.log.nx.obus.TaskStatisicsBean arg1) {  }

    public void setTaskChannel(int arg0) {  }

    public void setTaskType(int arg0) {  }

    public java.lang.String toString() { return null; }

    public static int TASK_CHANNEL_PULL = 0;

    public static int TASK_CHANNEL_PUSH = 0;

    public static int TASK_TYPE_ACTIVE = 0;

    public static int TASK_TYPE_REPORT = 0;

    public long free_space;

    public java.lang.String h_business;

    public int h_error_code;

    public java.lang.String h_error_msg;

    public long h_file_size;

    public int h_status;

    public long hlog_sdk_ver;

    public int kit_ver;

    public int msp_ver;

    public int taskType;

    public int task_channel;

    public java.lang.String track_id;

    public java.lang.String track_pkg;

    public int track_pkg_ver;
}
