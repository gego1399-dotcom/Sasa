package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class qFb implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f37922W = LazyKt.lazy(VJl.f36566b);

    /* renamed from: b, reason: collision with root package name */
    public final mID f37923b;

    public qFb(mID mid) {
        this.f37923b = mid;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37922W.getValue();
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
            m66constructorimpl = Result.m66constructorimpl(new VHb((String) wGk.f38414E.getValue(), this.f37923b.b()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
