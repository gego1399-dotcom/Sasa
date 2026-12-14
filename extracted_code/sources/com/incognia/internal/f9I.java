package com.incognia.internal;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class f9I implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f37194b = LazyKt.lazy(pKn.f37859b);

    /* renamed from: W, reason: collision with root package name */
    public final AtomicReference f37193W = new AtomicReference();

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37194b.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        OH oh2 = (OH) this.f37193W.get();
        if (oh2 != null) {
            Result.Companion companion = Result.INSTANCE;
            wa2.b(Result.m65boximpl(Result.m66constructorimpl(new kL((String) this.f37194b.getValue(), oh2))).getValue());
            Unit unit = Unit.INSTANCE;
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            wa2.b(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new TYz((String) this.f37194b.getValue())))).getValue());
            Unit unit2 = Unit.INSTANCE;
        }
        this.f37193W.set(null);
    }
}
