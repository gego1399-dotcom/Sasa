package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class COC implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f35236W = LazyKt.lazy(j4p.f37444b);

    /* renamed from: b, reason: collision with root package name */
    public final vY f35237b;

    public COC(vY vYVar) {
        this.f35237b = vYVar;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35236W.getValue();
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
            m66constructorimpl = Result.m66constructorimpl(new Qe3((String) this.f35236W.getValue(), this.f35237b));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
