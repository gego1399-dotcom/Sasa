package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class xB implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f38606W = LazyKt.lazy(ptb.f37895b);

    /* renamed from: b, reason: collision with root package name */
    public final N4 f38607b;

    public xB(N4 n42) {
        this.f38607b = n42;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38606W.getValue();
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
            m66constructorimpl = Result.m66constructorimpl(new X4J((String) this.f38606W.getValue(), new uK(this.f38607b.W(), this.f38607b.b())));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
