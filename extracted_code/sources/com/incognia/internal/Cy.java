package com.incognia.internal;

import dg.C2971b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class Cy implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f35289W;

    /* renamed from: b, reason: collision with root package name */
    public final k8E f35290b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f35291f9 = LazyKt.lazy(af.f36902b);

    public Cy(k8E k8e, pl2 pl2Var) {
        this.f35290b = k8e;
        this.f35289W = pl2Var;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35291f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return false;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        this.f35289W.b(new C2971b(0, wa2, this));
    }

    public static final void b(Function1 function1, Cy cy) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(new oJI((String) cy.f35291f9.getValue(), new rx4(cy.f35290b.f9())));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        function1.invoke(Result.m65boximpl(m66constructorimpl));
    }
}
