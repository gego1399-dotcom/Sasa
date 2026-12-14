package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class t2 implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f38142W = LazyKt.lazy(Sj.f36411b);

    /* renamed from: b, reason: collision with root package name */
    public final q8 f38143b;

    public t2(q8 q8Var) {
        this.f38143b = q8Var;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38142W.getValue();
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
            String b7 = CnH.b(CnH.f35271b, 24, 0, 2) ? this.f38143b.b("boot_count") : null;
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f38142W.getValue(), b7, new Hnm(new Ov(b7))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
