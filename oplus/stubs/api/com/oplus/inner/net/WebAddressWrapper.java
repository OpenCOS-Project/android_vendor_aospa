package com.oplus.inner.net;

import android.net.WebAddress;

public final class WebAddressWrapper {
    private final WebAddress address;

    public WebAddressWrapper(String url) {
        address = new WebAddress(url);
    }

    public String getHost() {
        return address.getHost();
    }

    public String getPath() {
        return address.getPath();
    }

    public String getScheme() {
        return address.getScheme();
    }

    public void setPath(String path) {
        address.setPath(path);
    }

    @Override
    public String toString() {
        return address.toString();
    }
}
