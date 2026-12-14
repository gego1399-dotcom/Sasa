package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class aMe implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f36888W = LazyKt.lazy(quh.f37968b);

    /* renamed from: b, reason: collision with root package name */
    public final CF f36889b;

    public aMe(CF cf2) {
        this.f36889b = cf2;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36888W.getValue();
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
            this.f36889b.getClass();
            Integer W5 = CF.W();
            String str = (String) this.f36888W.getValue();
            this.f36889b.getClass();
            m66constructorimpl = Result.m66constructorimpl(new P7R(str, CF.W(), new Jj6(new E5(W5))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
