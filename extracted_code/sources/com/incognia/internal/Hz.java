package com.incognia.internal;

import dg.C2972c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class Hz implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f35666W;

    /* renamed from: b, reason: collision with root package name */
    public final sAG f35667b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f35668f9 = LazyKt.lazy(Dv5.f35362b);

    public Hz(sAG sag, pl2 pl2Var) {
        this.f35667b = sag;
        this.f35666W = pl2Var;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35668f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return false;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        this.f35666W.b(new C2972c(wa2, this, 3));
    }

    public static final void b(Function1 function1, Hz hz) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(new Xx0((String) hz.f35668f9.getValue(), hz.f35667b.b()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        function1.invoke(Result.m65boximpl(m66constructorimpl));
    }
}
