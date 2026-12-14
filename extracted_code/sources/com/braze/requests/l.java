package com.braze.requests;

import B5.C0182h;
import Rh.C;
import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class l {
    public static final String b(String str) {
        return C.p("No RequestEndpointDestination found for name: ", str);
    }

    public final m a(String name) {
        Intrinsics.d(name, "name");
        try {
            return m.valueOf(name);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C0182h(name, 17), 4, (Object) null);
            return null;
        }
    }
}
