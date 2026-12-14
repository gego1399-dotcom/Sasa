package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class cp4 implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f37056b = LazyKt.lazy(GXM.f35578b);

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37056b.getValue();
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
            Long l10 = (Long) adG.f36900b.get();
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f37056b.getValue(), l10, new TND(new Mqk(l10))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
