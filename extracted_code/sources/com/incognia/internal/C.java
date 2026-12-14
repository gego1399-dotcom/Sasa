package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class C implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f35219W = LazyKt.lazy(UN.f36498b);

    /* renamed from: b, reason: collision with root package name */
    public final q8 f35220b;

    public C(q8 q8Var) {
        this.f35220b = q8Var;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35219W.getValue();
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
            String b7 = this.f35220b.b("always_finish_activities");
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f35219W.getValue(), b7, new Hnm(new vj(b7))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
