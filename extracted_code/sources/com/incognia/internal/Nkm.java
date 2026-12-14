package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class Nkm implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final dGS f36040W;

    /* renamed from: b, reason: collision with root package name */
    public final d94 f36041b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f36042f9 = LazyKt.lazy(sX5.f38090b);

    public Nkm(d94 d94Var, dGS dgs) {
        this.f36041b = d94Var;
        this.f36040W = dgs;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36042f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        if (!this.f36040W.b()) {
            Result.Companion companion = Result.INSTANCE;
            wa2.b(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new bJ((String) this.f36042f9.getValue())))).getValue());
            Unit unit = Unit.INSTANCE;
            return;
        }
        try {
            Result.Companion companion2 = Result.INSTANCE;
            String str = (String) this.f36042f9.getValue();
            d94 d94Var = this.f36041b;
            m66constructorimpl = Result.m66constructorimpl(new yIO(str, new FCF(Boolean.valueOf(d94Var.gmP()), Boolean.valueOf(d94Var.PqK()))));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit2 = Unit.INSTANCE;
    }
}
