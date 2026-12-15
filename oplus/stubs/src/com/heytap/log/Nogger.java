package com.heytap.log;

import java.io.File;

public final class Nogger {
    public Nogger() {}

    public void init(Settings settings) {}

    public File[] getAllLogFiles() {
        return new File[0];
    }

    public void d(String tag, String message) {}

    public void d(String tag, String message, boolean persist) {}

    public void e(String tag, String message) {}

    public void i(String tag, String message) {}

    public void v(String tag, String message) {}

    public void v(String tag, String message, boolean persist) {}

    public void w(String tag, String message) {}

    public void e(String tag, String message, boolean persist) {}

    public void i(String tag, String message, boolean persist) {}

    public void w(String tag, String message, boolean persist) {}
}
