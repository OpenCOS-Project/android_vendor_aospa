package com.heytap.log;

public interface INetAvailable {
    boolean isNetworkAvailable();

    default boolean b() { return false; }

    default boolean a() { return false; }
}
