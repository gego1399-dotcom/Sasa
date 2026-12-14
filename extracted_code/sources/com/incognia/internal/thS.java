package com.incognia.internal;

import dg.C2972c;
import dg.RunnableC2974e;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class thS implements P0 {

    /* renamed from: J, reason: collision with root package name */
    public ZJ f38208J;

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f38209W;

    /* renamed from: b, reason: collision with root package name */
    public final S0A f38210b;

    /* renamed from: f9, reason: collision with root package name */
    public final eW f38211f9;
    public final Lazy gmP = LazyKt.lazy(NFE.f35984b);
    public final dGS sVU;
    public static final String PqK = (String) wGk.iM.getValue();

    /* renamed from: V, reason: collision with root package name */
    public static final String f38207V = (String) wGk.f38429J8.getValue();
    public static final String olU = (String) wGk.oJ.getValue();

    /* renamed from: R, reason: collision with root package name */
    public static final long f38206R = TimeUnit.SECONDS.toMillis(15);

    public thS(S0A s0a, pl2 pl2Var, eW eWVar, dGS dgs) {
        this.f38210b = s0a;
        this.f38209W = pl2Var;
        this.f38211f9 = eWVar;
        this.sVU = dgs;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.gmP.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return false;
    }

    public static final void W(Function1 function1) {
        Result.Companion companion = Result.INSTANCE;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new ei(PqK)))));
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        this.f38209W.b(new C2972c(20, this, wa2));
    }

    public static final void b(thS ths, Function1 function1) {
        if (!ths.sVU.b()) {
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new bJ((String) ths.gmP.getValue())))));
            return;
        }
        ths.f38211f9.b(new xSL(ths, function1));
        ths.f38208J = b(function1);
        S0A s0a = ths.f38210b;
        ths.f38209W.b(((JSONObject) s0a.f36368b.get()).optLong(f38207V, f38206R), ths.f38208J);
    }

    public static ZJ b(Function1 function1) {
        return new ZJ(new RunnableC2974e(1, function1));
    }
}
