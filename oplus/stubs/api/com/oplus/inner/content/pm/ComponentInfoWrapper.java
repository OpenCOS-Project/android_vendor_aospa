package com.oplus.inner.content.pm;

import android.content.ComponentName;
import android.content.pm.ComponentInfo;

public final class ComponentInfoWrapper {
    public static ComponentName getComponentName(ComponentInfo info) {
        return info.getComponentName();
    }
}
