package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class HY implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f35634W = LazyKt.lazy(pH9.f37851b);

    /* renamed from: b, reason: collision with root package name */
    public final q8 f35635b;

    public HY(q8 q8Var) {
        this.f35635b = q8Var;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35634W.getValue();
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
            String b7 = this.f35635b.b("development_settings_enabled");
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f35634W.getValue(), b7, new Hnm(new whW(b7))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
