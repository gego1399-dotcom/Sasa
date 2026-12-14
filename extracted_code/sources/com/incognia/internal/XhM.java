package com.incognia.internal;

import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class XhM implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f36736b = LazyKt.lazy(J.f35717b);

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36736b.getValue();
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
            String lowerCase = ((iA) IZZ.f35697W.get()).b().toLowerCase(Locale.ROOT);
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) wGk.f38509f9.getValue(), lowerCase, new Hnm(new m(lowerCase))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
