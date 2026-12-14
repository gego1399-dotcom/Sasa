package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class a0F implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f36872W = LazyKt.lazy(VW.f36571b);

    /* renamed from: b, reason: collision with root package name */
    public final wE f36873b;

    public a0F(wE wEVar) {
        this.f36873b = wEVar;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36872W.getValue();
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
            m66constructorimpl = Result.m66constructorimpl(new o0((String) this.f36872W.getValue(), this.f36873b.b()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
