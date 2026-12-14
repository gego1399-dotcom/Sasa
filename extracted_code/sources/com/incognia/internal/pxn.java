package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* loaded from: classes.dex */
public final class pxn implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f37901b = LazyKt.lazy(DDN.f35306b);

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37901b.getValue();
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
            m66constructorimpl = Result.m66constructorimpl(new kIx((String) this.f37901b.getValue(), CollectionsKt.Y(QHn.f36286b.b(), QHn.f36285W.b(), QHn.f36287f9.b())));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
