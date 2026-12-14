package com.incognia.internal;

import A2.a;
import A2.j;
import dg.C2975f;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zZG implements P0 {

    /* renamed from: E, reason: collision with root package name */
    public static final long f38747E;

    /* renamed from: n9, reason: collision with root package name */
    public static final long f38748n9;
    public ZJ PqK;

    /* renamed from: R, reason: collision with root package name */
    public BGx f38750R;

    /* renamed from: V, reason: collision with root package name */
    public ZJ f38751V;

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f38752W;

    /* renamed from: b, reason: collision with root package name */
    public final S0A f38753b;

    /* renamed from: f9, reason: collision with root package name */
    public final K4F f38754f9;
    public final dGS gmP;
    public final cFV sVU;
    public static final String DOu = (String) wGk.f38517i.getValue();
    public static final String IB = (String) wGk.Az.getValue();
    public static final String Qs = (String) wGk.AaH.getValue();

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f38749J = LazyKt.lazy(Tx.f36483b);
    public boolean olU = true;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f38747E = timeUnit.toMillis(15L);
        f38748n9 = timeUnit.toMillis(5L);
    }

    public zZG(S0A s0a, pl2 pl2Var, K4F k4f, cFV cfv, dGS dgs) {
        this.f38753b = s0a;
        this.f38752W = pl2Var;
        this.f38754f9 = k4f;
        this.sVU = cfv;
        this.gmP = dgs;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38749J.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return false;
    }

    public final ZJ f9() {
        return new ZJ(new a(13, this));
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        this.f38752W.b(new C2975f(this, wa2, yEVar, 6));
    }

    public static final void b(zZG zzg, Function1 function1, Function1 function12) {
        if (!zzg.gmP.b()) {
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new bJ((String) zzg.f38749J.getValue())))));
            return;
        }
        zzg.olU = true;
        zzg.f38750R = null;
        zzg.sVU.b(new UZb(zzg, function12, function1));
        zzg.PqK = zzg.b(function1);
        S0A s0a = zzg.f38753b;
        long optLong = ((JSONObject) s0a.f36368b.get()).optLong(IB, f38747E);
        zzg.f38751V = zzg.f9();
        S0A s0a2 = zzg.f38753b;
        long optLong2 = ((JSONObject) s0a2.f36368b.get()).optLong(Qs, f38748n9);
        zzg.f38752W.b(optLong, zzg.PqK);
        zzg.f38752W.b(optLong2, zzg.f38751V);
    }

    public final ZJ b(Function1 function1) {
        return new ZJ(new j(26, this, function1));
    }

    public static final void b(zZG zzg, Function1 function1) {
        BGx bGx = zzg.f38750R;
        if (bGx != null) {
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(b(bGx, 2))));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new ei(DOu)))));
        }
    }

    public static final void b(zZG zzg) {
        zzg.olU = false;
    }

    public static WT b(BGx bGx, int i10) {
        if ((i10 & 1) != 0) {
            bGx = null;
        }
        if (bGx != null) {
            return new WT(DOu, new jW(bGx, null));
        }
        return new WT(DOu, null);
    }
}
