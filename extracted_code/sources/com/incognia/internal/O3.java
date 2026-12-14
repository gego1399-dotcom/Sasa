package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class O3 implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f36074W = LazyKt.lazy(c3.f37015b);

    /* renamed from: b, reason: collision with root package name */
    public final Av7 f36075b;

    public O3(Av7 av7) {
        this.f36075b = av7;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36074W.getValue();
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
            String W5 = this.f36075b.W();
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f36074W.getValue(), W5, new Hnm(new wH(W5))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
