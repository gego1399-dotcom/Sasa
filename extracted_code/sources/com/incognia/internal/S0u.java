package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class S0u implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f36369W = LazyKt.lazy(hCK.f37317b);

    /* renamed from: b, reason: collision with root package name */
    public final CF f36370b;

    public S0u(CF cf2) {
        this.f36370b = cf2;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36369W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            this.f36370b.getClass();
            String f92 = CF.f9();
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f36369W.getValue(), f92, new Hnm(new nv6(f92))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
