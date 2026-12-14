package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes.dex */
public final class LkV implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f35856W = LazyKt.lazy(YKA.f36781b);

    /* renamed from: b, reason: collision with root package name */
    public final vY f35857b;

    public LkV(vY vYVar) {
        this.f35857b = vYVar;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35856W.getValue();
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
            m66constructorimpl = Result.m66constructorimpl(new doQ((String) this.f35856W.getValue(), new bXV(this.f35857b.f38348b, cxz.b())));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        wa2.invoke(Result.m65boximpl(m66constructorimpl));
    }
}
