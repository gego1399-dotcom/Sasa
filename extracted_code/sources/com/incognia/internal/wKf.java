package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class wKf implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f38570W = LazyKt.lazy(Kk.f35809b);

    /* renamed from: b, reason: collision with root package name */
    public final dGS f38571b;

    public wKf(dGS dgs) {
        this.f38571b = dgs;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38570W.getValue();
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
            Boolean bool = (Boolean) this.f38571b.f37097b.get();
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f38570W.getValue(), bool, new pFh(new xa(bool))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
