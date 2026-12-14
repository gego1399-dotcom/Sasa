package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class SCk implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f36379W = LazyKt.lazy(uf.f38286b);

    /* renamed from: b, reason: collision with root package name */
    public final q8 f36380b;

    public SCk(q8 q8Var) {
        this.f36380b = q8Var;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36379W.getValue();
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
            String b7 = this.f36380b.b("stay_on_while_plugged_in");
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f36379W.getValue(), b7, new Hnm(new bCX(b7))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
