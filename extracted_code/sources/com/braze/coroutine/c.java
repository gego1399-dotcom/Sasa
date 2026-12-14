package com.braze.coroutine;

import Aj.k;
import com.braze.support.BrazeLogger;
import dl.C3027D;
import dl.InterfaceC3028E;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class c extends Aj.a implements InterfaceC3028E {
    public c(C3027D c3027d) {
        super(c3027d);
    }

    @Override // dl.InterfaceC3028E
    public final void handleException(k kVar, Throwable th2) {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeCoroutineScope brazeCoroutineScope = BrazeCoroutineScope.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) brazeCoroutineScope, BrazeLogger.Priority.f25326E, th2, false, (Function0) new a(th2), 4, (Object) null);
        if (brazeCoroutineScope.getShouldReRaiseExceptions$android_sdk_base_release()) {
            throw th2;
        }
    }
}
