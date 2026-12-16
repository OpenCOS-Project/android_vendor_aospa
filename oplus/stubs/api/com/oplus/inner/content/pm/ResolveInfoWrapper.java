package com.oplus.inner.content.pm;

import android.content.pm.ComponentInfo;
import android.content.pm.ResolveInfo;

public final class ResolveInfoWrapper {
    public static ComponentInfo getComponentInfo(ResolveInfo info) {
        return info.getComponentInfo();
    }
}
