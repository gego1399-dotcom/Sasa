package com.incognia.internal;

import dg.C2971b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class lG implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f37606W;

    /* renamed from: b, reason: collision with root package name */
    public final lhI f37607b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f37608f9 = LazyKt.lazy(yp.f38701b);

    public lG(lhI lhi, pl2 pl2Var) {
        this.f37607b = lhi;
        this.f37606W = pl2Var;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37608f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return false;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        this.f37606W.b(new C2971b(24, wa2, this));
    }

    public static final void b(Function1 function1, lG lGVar) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(new KB((String) lGVar.f37608f9.getValue(), lGVar.f37607b.W()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        function1.invoke(Result.m65boximpl(m66constructorimpl));
    }
}
