package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class Up5 implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f36528W = LazyKt.lazy(eoX.f37182b);

    /* renamed from: b, reason: collision with root package name */
    public final QiA f36529b;

    public Up5(QiA qiA) {
        this.f36529b = qiA;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36528W.getValue();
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
            m66constructorimpl = Result.m66constructorimpl(new NCT((String) this.f36528W.getValue(), this.f36529b.b()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
