package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class EV implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f35404W = LazyKt.lazy(gv8.f37294b);

    /* renamed from: b, reason: collision with root package name */
    public final TI9 f35405b;

    public EV(TI9 ti9) {
        this.f35405b = ti9;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35404W.getValue();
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
            m66constructorimpl = Result.m66constructorimpl(new chP((String) this.f35404W.getValue(), (fKN) this.f35405b.f36447f9.getValue()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
