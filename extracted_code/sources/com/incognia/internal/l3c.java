package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class l3c implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f37584W = LazyKt.lazy(q5.f37914b);

    /* renamed from: b, reason: collision with root package name */
    public final k8E f37585b;

    public l3c(k8E k8e) {
        this.f37585b = k8e;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37584W.getValue();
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
            String W5 = this.f37585b.W();
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f37584W.getValue(), W5, new Hnm(new q2(W5))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
