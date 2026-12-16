package com.oplus.inner.view.accessibility;

import android.view.accessibility.AccessibilityNodeInfo;

public final class AccessibilityNodeInfoWrapper {
    public static CharSequence getRealClassName(AccessibilityNodeInfo node) {
        return node.getClassName();
    }
}
