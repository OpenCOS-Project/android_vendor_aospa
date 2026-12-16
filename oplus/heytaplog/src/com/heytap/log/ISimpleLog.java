package com.heytap.log;

public interface ISimpleLog {
    default void d(String tag, String message) { }
    default void d(String tag, String message, boolean arg2) { }
    default void e(String tag, String message) { }
    default void e(String tag, String message, boolean arg2) { }
    default void i(String tag, String message) { }
    default void i(String tag, String message, boolean arg2) { }
    default void v(String tag, String message) { }
    default void v(String tag, String message, boolean arg2) { }
    default void w(String tag, String message) { }
    default void w(String tag, String message, boolean arg2) { }
}
