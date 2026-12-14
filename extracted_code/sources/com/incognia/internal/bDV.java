package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class bDV implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f36955W = LazyKt.lazy(UXx.f36500b);

    /* renamed from: b, reason: collision with root package name */
    public final UZ6 f36956b;

    public bDV(UZ6 uz6) {
        this.f36956b = uz6;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36955W.getValue();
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
            UZ6 uz6 = this.f36956b;
            m66constructorimpl = Result.m66constructorimpl(new zX((String) this.f36955W.getValue(), new rKz(uz6.f36506b, uz6.f36505W, uz6.f36507f9, uz6.sVU, uz6.gmP, uz6.f36502J, uz6.PqK, uz6.f36504V, uz6.olU, uz6.f36503R, uz6.DOu)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
