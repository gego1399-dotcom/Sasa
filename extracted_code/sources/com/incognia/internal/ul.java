package com.incognia.internal;

import dg.C2972c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class ul implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f38288W;

    /* renamed from: b, reason: collision with root package name */
    public final W4L f38289b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f38290f9 = LazyKt.lazy(Z.f36812b);

    public ul(W4L w4l, pl2 pl2Var) {
        this.f38289b = w4l;
        this.f38288W = pl2Var;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38290f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return false;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        this.f38288W.b(new C2972c(21, this, wa2));
    }

    public static final void b(ul ulVar, Function1 function1) {
        try {
            Result.Companion companion = Result.INSTANCE;
            ulVar.f38289b.b(new xm(ulVar, function1));
            Result.m66constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
