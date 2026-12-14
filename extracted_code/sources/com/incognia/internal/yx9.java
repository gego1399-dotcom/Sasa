package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class yx9 implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f38708W = LazyKt.lazy(zL.f38731b);

    /* renamed from: b, reason: collision with root package name */
    public final Av7 f38709b;

    public yx9(Av7 av7) {
        this.f38709b = av7;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38708W.getValue();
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
            String f92 = this.f38709b.f9();
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f38708W.getValue(), f92, new Hnm(new RK(f92))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
