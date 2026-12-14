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
public final class Dl implements P0 {

    /* renamed from: J, reason: collision with root package name */
    public static final String f35347J = (String) wGk.R1F.getValue();
    public static final long PqK = TimeUnit.SECONDS.toMillis(15);

    /* renamed from: W, reason: collision with root package name */
    public final S0A f35348W;

    /* renamed from: b, reason: collision with root package name */
    public final P48 f35349b;

    /* renamed from: f9, reason: collision with root package name */
    public final pl2 f35350f9;
    public ZJ gmP;
    public final Lazy sVU = LazyKt.lazy(HW.f35633b);

    public Dl(P48 p48, S0A s0a, pl2 pl2Var) {
        this.f35349b = p48;
        this.f35348W = s0a;
        this.f35350f9 = pl2Var;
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
        this.f35350f9.b(new C2972c(0, this, wa2));
    }

    public static final void b(Dl dl2, Function1 function1) {
        dl2.f35349b.b(new Jup(dl2, function1));
        dl2.gmP = dl2.b(function1);
        S0A s0a = dl2.f35348W;
        dl2.f35350f9.b(((JSONObject) s0a.f36368b.get()).optLong(f35347J, PqK), dl2.gmP);
    }

    public final ZJ b(Function1 function1) {
        return new ZJ(new j(24, function1, this));
    }

    public static final void b(Function1 function1, Dl dl2) {
        Result.Companion companion = Result.INSTANCE;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new ei((String) dl2.sVU.getValue())))));
    }
}
