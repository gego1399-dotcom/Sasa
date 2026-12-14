package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class IsP implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final dGS f35713W;

    /* renamed from: b, reason: collision with root package name */
    public final tNn f35714b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f35715f9 = LazyKt.lazy(QG.f36283b);

    public IsP(tNn tnn, dGS dgs) {
        this.f35714b = tnn;
        this.f35713W = dgs;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35715f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        if (!this.f35713W.b()) {
            Result.Companion companion = Result.INSTANCE;
            wa2.b(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new bJ((String) this.f35715f9.getValue())))).getValue());
            Unit unit = Unit.INSTANCE;
            return;
        }
        try {
            Result.Companion companion2 = Result.INSTANCE;
            String str = (String) this.f35715f9.getValue();
            tNn tnn = this.f35714b;
            m66constructorimpl = Result.m66constructorimpl(new YCr(str, new qfn(tnn.W("gps"), tnn.W("network"))));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit2 = Unit.INSTANCE;
    }
}
