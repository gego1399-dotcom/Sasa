package com.incognia.internal;

import android.os.SystemClock;
import bg.a;
import dg.C2971b;
import dg.C2978i;
import dg.C2993y;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class T implements Gg {
    public static final long PqK = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: V, reason: collision with root package name */
    public static final String f36425V = (String) wGk.kY6.getValue();
    public static final String olU = (String) wGk.f38538q.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final XuT f36427W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f36428b;

    /* renamed from: f9, reason: collision with root package name */
    public final S0A f36429f9;
    public final W6 sVU;
    public D5f gmP = aNe.f36890b;

    /* renamed from: J, reason: collision with root package name */
    public final XO f36426J = new C2993y(this, 0);

    public T(pl2 pl2Var, XuT xuT, S0A s0a, W6 w6) {
        this.f36428b = pl2Var;
        this.f36427W = xuT;
        this.f36429f9 = s0a;
        this.sVU = w6;
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.gmP = tOI.f38169b;
    }

    public final void W() {
        njO.b(this, new C2978i(5, this));
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f36428b;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.gmP = b66.f36939b;
        njO.b(this, new a(10, this));
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.gmP;
    }

    public static final void W(T t9) {
        W6 w6 = t9.sVU;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long optLong = ((JSONObject) t9.f36429f9.f36368b.get()).optLong(f36425V, PqK);
        kT kTVar = QHn.f36286b;
        String str = olU;
        Long sVU = kTVar.sVU(str);
        long longValue = sVU != null ? sVU.longValue() : 0L;
        if (longValue <= 0 || elapsedRealtime < longValue || elapsedRealtime - longValue >= optLong) {
            kTVar.b(str, Long.valueOf(elapsedRealtime));
            t9.f36427W.b(new Nh(ojA.f37821W));
        }
    }

    public static final void b(T t9) {
        t9.W();
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        njO.b(this, new C2971b(11, this, cj0));
    }

    public static final void b(T t9, Function0 function0) {
        AtomicReference atomicReference = IZZ.f35697W;
        IZZ.f9(t9.f36426J);
        t9.gmP = L4.f35829b;
        function0.invoke();
    }

    public static final void f9(T t9) {
        AtomicReference atomicReference = IZZ.f35697W;
        IZZ.b(t9.f36426J);
    }
}
