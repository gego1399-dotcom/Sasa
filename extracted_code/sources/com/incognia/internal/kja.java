package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class kja implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f37568W = LazyKt.lazy(dQ7.f37105b);

    /* renamed from: b, reason: collision with root package name */
    public final Ssq f37569b;

    public kja(Ssq ssq) {
        this.f37569b = ssq;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37568W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        fKw fkw;
        try {
            Result.Companion companion = Result.INSTANCE;
            String str = (String) this.f37568W.getValue();
            Ssq ssq = this.f37569b;
            synchronized (ssq) {
                try {
                    if (ssq.PqK == null) {
                        ssq.PqK = ssq.f9(ssq.olU);
                    }
                    fkw = ssq.PqK;
                } catch (Throwable unused) {
                    fkw = null;
                }
            }
            m66constructorimpl = Result.m66constructorimpl(new eG(str, fkw));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
