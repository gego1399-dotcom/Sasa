package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class HN implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f35626W = LazyKt.lazy(sdI.f38097b);

    /* renamed from: b, reason: collision with root package name */
    public final k8E f35627b;

    public HN(k8E k8e) {
        this.f35627b = k8e;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35626W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        try {
            this.f35627b.b(new O(wa2, this));
        } catch (Throwable th2) {
            Result.Companion companion = Result.INSTANCE;
            wa2.b(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(th2))).getValue());
            Unit unit = Unit.INSTANCE;
        }
    }
}
