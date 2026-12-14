package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class jep implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f37493W = LazyKt.lazy(CR.f35241b);

    /* renamed from: b, reason: collision with root package name */
    public final e2 f37494b;

    public jep(e2 e2Var) {
        this.f37494b = e2Var;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37493W.getValue();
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
            m66constructorimpl = Result.m66constructorimpl(new xqS((String) this.f37493W.getValue(), new mqI(this.f37494b.b(), this.f37494b.W())));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
