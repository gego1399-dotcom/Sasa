package com.incognia.internal;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class r9 implements Gg {

    /* renamed from: J, reason: collision with root package name */
    public final y6C f37995J;
    public final y6C PqK;

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f37996W;

    /* renamed from: b, reason: collision with root package name */
    public final S0A f37997b;

    /* renamed from: f9, reason: collision with root package name */
    public final XuT f37998f9;

    /* renamed from: V, reason: collision with root package name */
    public static final String f37994V = (String) wGk.lVF.getValue();
    public static final long olU = TimeUnit.HOURS.toMillis(8);

    /* renamed from: R, reason: collision with root package name */
    public static final long f37993R = TimeUnit.DAYS.toMillis(1);
    public static final String DOu = (String) wGk.UFh.getValue();
    public static final String IB = (String) wGk.FNg.getValue();
    public static final String Qs = (String) wGk.wM.getValue();
    public D5f sVU = aNe.f36890b;
    public final Map gmP = kotlin.collections.y.s(new Pair(IB, new ArrayList()), new Pair(Qs, new ArrayList()));

    public r9(S0A s0a, pl2 pl2Var, XuT xuT) {
        this.f37997b = s0a;
        this.f37996W = pl2Var;
        this.f37998f9 = xuT;
        String str = DOu;
        this.f37995J = new y6C(str, pl2Var, new rYa(this));
        this.PqK = new y6C(str, pl2Var, new G2D(this));
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.sVU = tOI.f38169b;
        this.f37998f9.b(xkS.class, this.f37995J);
        this.f37998f9.b(Ri.class, this.PqK);
        S0A s0a = this.f37997b;
        long optLong = ((JSONObject) s0a.f36368b.get()).optLong(f37994V, olU);
        pl2 pl2Var = BA2.f35187b;
        BA2.b(new sD(IB, optLong));
        BA2.b(new sD(Qs, f37993R));
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f37996W;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.sVU = b66.f36939b;
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.sVU;
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        this.sVU = L4.f35829b;
        cj0.invoke();
    }
}
