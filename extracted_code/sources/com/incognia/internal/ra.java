package com.incognia.internal;

import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class ra implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f38026W = LazyKt.lazy(u.f38225b);

    /* renamed from: b, reason: collision with root package name */
    public final K f38027b;

    public ra(K k10) {
        this.f38027b = k10;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38026W.getValue();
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
            String lowerCase = this.f38027b.b().b().toLowerCase(Locale.ROOT);
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) wGk.f38462R.getValue(), lowerCase, new Hnm(new nX(lowerCase))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
