package com.incognia.internal;

import android.os.Debug;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class yC implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f38669W = LazyKt.lazy(l3j.f37586b);

    /* renamed from: b, reason: collision with root package name */
    public final fpY f38670b;

    public yC(fpY fpy) {
        this.f38670b = fpy;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38669W.getValue();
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
            m66constructorimpl = Result.m66constructorimpl(new HS((String) this.f38669W.getValue(), new gQi(Debug.isDebuggerConnected(), this.f38670b.b())));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
