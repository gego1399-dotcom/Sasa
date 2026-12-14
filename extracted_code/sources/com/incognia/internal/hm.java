package com.incognia.internal;

import A2.j;
import dg.C2972c;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class hm implements P0 {

    /* renamed from: J, reason: collision with root package name */
    public static final String f37357J = (String) wGk.Z1c.getValue();
    public static final long PqK = TimeUnit.SECONDS.toMillis(15);

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f37358W;

    /* renamed from: b, reason: collision with root package name */
    public final S0A f37359b;

    /* renamed from: f9, reason: collision with root package name */
    public final kP f37360f9;
    public ZJ gmP;
    public final Lazy sVU = LazyKt.lazy(eC.f37143b);

    public hm(S0A s0a, pl2 pl2Var, kP kPVar) {
        this.f37359b = s0a;
        this.f37358W = pl2Var;
        this.f37360f9 = kPVar;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.sVU.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return false;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        this.f37358W.b(new C2972c(14, this, wa2));
    }

    public static final void b(hm hmVar, Function1 function1) {
        hmVar.f37360f9.b(new i1(hmVar, function1));
        hmVar.gmP = hmVar.b(function1);
        S0A s0a = hmVar.f37359b;
        hmVar.f37358W.b(((JSONObject) s0a.f36368b.get()).optLong(f37357J, PqK), hmVar.gmP);
    }

    public final ZJ b(Function1 function1) {
        return new ZJ(new j(25, function1, this));
    }

    public static final void b(Function1 function1, hm hmVar) {
        Result.Companion companion = Result.INSTANCE;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new ei((String) hmVar.sVU.getValue())))));
    }
}
