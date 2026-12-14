package com.braze.requests;

import Rh.C;
import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public abstract class c {
    public static void a(Object obj, Function0 function0) {
        try {
            function0.invoke();
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, obj, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new X5.b(0, obj), 4, (Object) null);
        }
    }

    public static final String a(Object obj) {
        return C.m(obj, "Encountered exception while parsing server response for ");
    }
}
