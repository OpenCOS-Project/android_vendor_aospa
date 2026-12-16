package com.heytap.statistics.event;

import java.util.Map;

public final class CustomEvent extends BaseEvent {
    public CustomEvent(String category, String event, Map<?, ?> attributes) {}

    public java.lang.String isValidData() { return ""; }

    public CustomEvent(java.lang.String arg0, java.lang.String arg1, int arg2, java.util.Map arg3) { }

    public CustomEvent(java.lang.String arg0, java.lang.String arg1, int arg2, long arg3, java.util.Map arg4) { }

    public java.util.Map getExtra() { return new java.util.HashMap<>(); }

    public void fire(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, int arg3, long arg4, java.util.Map arg5) {  }
    public void fire(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, int arg3, java.util.Map arg4) {  }
    public void fire(android.content.Context arg0, java.lang.String arg1, java.lang.String arg2, java.util.Map arg3) {  }
    public void setExtra(java.util.Map arg0) {  }
}
