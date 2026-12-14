package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class PtL implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f36243W = LazyKt.lazy(Ue.f36514b);

    /* renamed from: b, reason: collision with root package name */
    public final Av7 f36244b;

    public PtL(Av7 av7) {
        this.f36244b = av7;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36243W.getValue();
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
            String sVU = this.f36244b.sVU();
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f36243W.getValue(), sVU, new Hnm(new oym(sVU))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
