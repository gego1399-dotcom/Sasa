package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class BLn implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f35201W = LazyKt.lazy(pva.f37898b);

    /* renamed from: b, reason: collision with root package name */
    public final lhI f35202b;

    public BLn(lhI lhi) {
        this.f35202b = lhi;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35201W.getValue();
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
            Boolean PqK = this.f35202b.PqK();
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f35201W.getValue(), PqK, new pFh(new gmy(PqK))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
