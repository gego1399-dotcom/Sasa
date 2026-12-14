package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class Ct0 implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f35279W = LazyKt.lazy(i7I.f37398b);

    /* renamed from: b, reason: collision with root package name */
    public final H53 f35280b;

    public Ct0(H53 h53) {
        this.f35280b = h53;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35279W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        String str;
        H53 h53;
        RUd rUd;
        try {
            Result.Companion companion = Result.INSTANCE;
            str = (String) this.f35279W.getValue();
            h53 = this.f35280b;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (CnH.b(CnH.f35271b, 24, 0, 2)) {
            rUd = new Wk(h53.f35607b, h53.f35606W).b();
            m66constructorimpl = Result.m66constructorimpl(new k5V(str, rUd));
            Bo7.b(m66constructorimpl, wa2);
            Unit unit = Unit.INSTANCE;
        }
        rUd = null;
        m66constructorimpl = Result.m66constructorimpl(new k5V(str, rUd));
        Bo7.b(m66constructorimpl, wa2);
        Unit unit2 = Unit.INSTANCE;
    }
}
