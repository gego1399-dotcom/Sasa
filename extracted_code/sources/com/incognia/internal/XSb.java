package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class XSb implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f36722b = LazyKt.lazy(UD.f36492b);

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36722b.getValue();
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
            m66constructorimpl = Result.m66constructorimpl(new SfK((String) this.f36722b.getValue(), new OME(CnH.f35267R, CnH.DOu, CnH.f35263E, String.valueOf(CnH.IB))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
