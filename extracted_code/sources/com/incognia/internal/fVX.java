package com.incognia.internal;

import dg.C2971b;
import dg.C2979j;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class fVX implements P0 {

    /* renamed from: J, reason: collision with root package name */
    public static final String f37214J = (String) wGk.f38419Gg.getValue();
    public static final long PqK = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: W, reason: collision with root package name */
    public final Ssq f37215W;

    /* renamed from: b, reason: collision with root package name */
    public final S0A f37216b;

    /* renamed from: f9, reason: collision with root package name */
    public final pl2 f37217f9;
    public ZJ gmP;
    public final Lazy sVU = LazyKt.lazy(Sn.f36412b);

    public fVX(S0A s0a, Ssq ssq, pl2 pl2Var) {
        this.f37216b = s0a;
        this.f37215W = ssq;
        this.f37217f9 = pl2Var;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.sVU.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return false;
    }

    public static final void W(fVX fvx, Function1 function1, String str) {
        ZJ zj2 = fvx.gmP;
        if (zj2 == null || !zj2.f36831W.compareAndSet(0, 3)) {
            return;
        }
        Result.Companion companion = Result.INSTANCE;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(new P7R((String) fvx.sVU.getValue(), str, new Hnm(new bER(str))))));
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        this.f37217f9.b(new C2971b(this, wa2));
    }

    public static final void b(fVX fvx, Function1 function1) {
        fvx.f37215W.b(new Ag.b(25, fvx, function1));
        fvx.gmP = fvx.b(function1);
        S0A s0a = fvx.f37216b;
        fvx.f37217f9.b(((JSONObject) s0a.f36368b.get()).optLong(f37214J, PqK), fvx.gmP);
    }

    public static final void b(fVX fvx, Function1 function1, String str) {
        fvx.f37217f9.b(new C2979j(fvx, function1, str));
    }

    public final ZJ b(Function1 function1) {
        return new ZJ(new T2.p(26, function1, this));
    }

    public static final void b(Function1 function1, fVX fvx) {
        Result.Companion companion = Result.INSTANCE;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new ei((String) fvx.sVU.getValue())))));
    }
}
