package com.incognia.internal;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class lr implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f37640b = LazyKt.lazy(ne7.f37750b);

    /* renamed from: W, reason: collision with root package name */
    public final AtomicReference f37639W = new AtomicReference();

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37640b.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        ao aoVar = (ao) this.f37639W.get();
        if (aoVar != null) {
            Result.Companion companion = Result.INSTANCE;
            wa2.b(Result.m65boximpl(Result.m66constructorimpl(new T4((String) this.f37640b.getValue(), aoVar))).getValue());
            Unit unit = Unit.INSTANCE;
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            wa2.b(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new TYz((String) this.f37640b.getValue())))).getValue());
            Unit unit2 = Unit.INSTANCE;
        }
        this.f37639W.set(null);
    }
}
