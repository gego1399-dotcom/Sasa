package com.braze.support.delegates;

import Rj.x;
import com.braze.support.BrazeLogger;
import d6.C2868a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class a implements Nj.a {

    /* renamed from: a, reason: collision with root package name */
    public Object f25336a;

    public static final String a(Object obj, x xVar) {
        return "Cannot assign " + obj + " to only-set-once property " + xVar.getName();
    }

    @Override // Nj.a
    public final Object getValue(Object thisRef, x property) {
        Intrinsics.d(thisRef, "thisRef");
        Intrinsics.d(property, "property");
        return this.f25336a;
    }

    public final void setValue(Object thisRef, x property, Object obj) {
        Intrinsics.d(thisRef, "thisRef");
        Intrinsics.d(property, "property");
        Object obj2 = this.f25336a;
        if (obj2 == null) {
            this.f25336a = obj;
        } else {
            if (Intrinsics.areEqual(obj2, obj)) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C2868a(0, obj, property), 7, (Object) null);
        }
    }
}
