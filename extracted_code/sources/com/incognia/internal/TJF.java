package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class TJF implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f36451W = LazyKt.lazy(ji.f37495b);

    /* renamed from: b, reason: collision with root package name */
    public final Z6 f36452b;

    public TJF(Z6 z6) {
        this.f36452b = z6;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36451W.getValue();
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
            m66constructorimpl = Result.m66constructorimpl(new q0e((String) wGk.zX.getValue(), this.f36452b.b()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
