package com.incognia.internal;

import dg.C2972c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class xbx implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f38632W;

    /* renamed from: b, reason: collision with root package name */
    public final k8E f38633b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f38634f9 = LazyKt.lazy(R7q.f36330b);

    public xbx(k8E k8e, pl2 pl2Var) {
        this.f38633b = k8e;
        this.f38632W = pl2Var;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38634f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return false;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        this.f38632W.b(new C2972c(wa2, this, 22));
    }

    public static final void b(Function1 function1, xbx xbxVar) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Boolean b7 = xbxVar.f38633b.b();
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) xbxVar.f38634f9.getValue(), b7, new pFh(new a7L(b7))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        function1.invoke(Result.m65boximpl(m66constructorimpl));
    }
}
