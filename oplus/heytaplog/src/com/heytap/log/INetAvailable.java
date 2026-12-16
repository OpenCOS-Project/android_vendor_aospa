package com.heytap.log;

public interface INetAvailable {
    boolean isNetworkAvailable();

    default boolean a() { return false; }

    default boolean b() { return false; }
}
