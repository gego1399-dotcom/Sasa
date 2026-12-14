package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class mBO implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f37680W = LazyKt.lazy(jsr.f37518b);

    /* renamed from: b, reason: collision with root package name */
    public final CF f37681b;

    public mBO(CF cf2) {
        this.f37681b = cf2;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37680W.getValue();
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
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f37680W.getValue(), this.f37681b.b(), new Hnm(new TSr(this.f37681b.b()))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
