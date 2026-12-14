package com.incognia.internal;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class j8d implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f37448b = LazyKt.lazy(RwI.f36361b);

    /* renamed from: W, reason: collision with root package name */
    public final AtomicReference f37447W = new AtomicReference();

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37448b.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        EG7 eg7 = (EG7) this.f37447W.get();
        if (eg7 != null) {
            Result.Companion companion = Result.INSTANCE;
            wa2.b(Result.m65boximpl(Result.m66constructorimpl(new ylq((String) this.f37448b.getValue(), eg7))).getValue());
            Unit unit = Unit.INSTANCE;
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            wa2.b(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new TYz((String) this.f37448b.getValue())))).getValue());
            Unit unit2 = Unit.INSTANCE;
        }
        this.f37447W.set(null);
    }
}
