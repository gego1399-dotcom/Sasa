package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class Bl implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f35212b = LazyKt.lazy(Po.f36239b);

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35212b.getValue();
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
            String str = CnH.Qs;
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f35212b.getValue(), str, new Hnm(new nLW(str))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
