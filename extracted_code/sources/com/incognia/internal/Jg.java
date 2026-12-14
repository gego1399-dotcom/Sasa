package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class Jg implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f35742W = LazyKt.lazy(jn.f37501b);

    /* renamed from: b, reason: collision with root package name */
    public final W4L f35743b;

    public Jg(W4L w4l) {
        this.f35743b = w4l;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35742W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        try {
            Result.Companion companion = Result.INSTANCE;
            try {
                wa2.b(Result.m65boximpl(Result.m66constructorimpl(new up((String) this.f35742W.getValue(), new Pw0(this.f35743b.b(), null, 2)))).getValue());
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                if (th2 instanceof Exception) {
                    Result.Companion companion2 = Result.INSTANCE;
                    wa2.b(Result.m65boximpl(Result.m66constructorimpl(new up((String) this.f35742W.getValue(), new Pw0(null, lzc.b(th2), 1)))).getValue());
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    Result.Companion companion3 = Result.INSTANCE;
                    wa2.b(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(th2))).getValue());
                    Unit unit3 = Unit.INSTANCE;
                }
            }
            Result.m66constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m66constructorimpl(ResultKt.createFailure(th3));
        }
    }
}
