package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class kbW implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f37564b = LazyKt.lazy(Qr1.f36315b);

    public kbW(FVW fvw) {
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37564b.getValue();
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
            String b7 = FVW.b();
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f37564b.getValue(), b7, new Hnm(new pl(b7))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
