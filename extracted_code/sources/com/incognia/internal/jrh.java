package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class jrh implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f37514W = LazyKt.lazy(kg2.f37565b);

    /* renamed from: b, reason: collision with root package name */
    public final q8 f37515b;

    public jrh(q8 q8Var) {
        this.f37515b = q8Var;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37514W.getValue();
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
            String W5 = this.f37515b.W("android_id");
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) wGk.PqK.getValue(), W5, new Hnm(new v(W5))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
