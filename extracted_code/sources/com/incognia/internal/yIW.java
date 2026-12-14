package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class yIW implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final K f38679W;

    /* renamed from: b, reason: collision with root package name */
    public final k8E f38680b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f38681f9 = LazyKt.lazy(zQQ.f38738b);

    public yIW(k8E k8e, K k10) {
        this.f38680b = k8e;
        this.f38679W = k10;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38681f9.getValue();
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
            String sVU = Intrinsics.areEqual(this.f38679W.b(), i.f37387b) ? this.f38680b.sVU() : null;
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f38681f9.getValue(), sVU, new Hnm(new QS3(sVU))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
