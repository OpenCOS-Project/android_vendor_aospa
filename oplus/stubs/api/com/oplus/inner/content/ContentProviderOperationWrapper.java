package com.oplus.inner.content;

import android.content.ContentProviderOperation;

public final class ContentProviderOperationWrapper {
    public static int getType(ContentProviderOperation operation) {
        return operation.getType();
    }
}
