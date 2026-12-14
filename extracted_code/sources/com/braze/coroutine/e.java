package com.braze.coroutine;

import Aj.k;
import com.braze.support.BrazeLogger;
import dl.C3027D;
import dl.InterfaceC3028E;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class e extends Aj.a implements InterfaceC3028E {
    public e(C3027D c3027d) {
        super(c3027d);
    }

    @Override // dl.InterfaceC3028E
    public final void handleException(k kVar, Throwable th2) {
        try {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f.f24376a, BrazeLogger.Priority.f25326E, th2, false, (Function0) new d(th2), 4, (Object) null);
            com.braze.events.d dVar = f.f24377b;
            if (dVar != null) {
                dVar.b(th2, Throwable.class);
            }
        } catch (Exception unused) {
        }
    }
}
