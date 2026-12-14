package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class nF implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f37728W = LazyKt.lazy(z5J.f38712b);

    /* renamed from: b, reason: collision with root package name */
    public final lhI f37729b;

    public nF(lhI lhi) {
        this.f37729b = lhi;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37728W.getValue();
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
            m66constructorimpl = Result.m66constructorimpl(new ktj((String) this.f37728W.getValue(), this.f37729b.gmP()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
