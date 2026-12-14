package org.chromium.net.impl;

import org.chromium.net.CallbackException;

/* loaded from: classes4.dex */
class AndroidCallbackExceptionWrapper extends CallbackException {
    public AndroidCallbackExceptionWrapper(android.net.http.CallbackException callbackException) {
        super(callbackException.getMessage(), callbackException.getCause());
    }
}
