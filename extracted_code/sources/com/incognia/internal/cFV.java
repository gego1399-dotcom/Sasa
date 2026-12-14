package com.incognia.internal;

import android.location.Location;
import bg.a;
import dg.C2969E;
import dg.C2971b;
import dg.C2972c;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class cFV implements Gg, tcn {
    public static final long FL;

    /* renamed from: G, reason: collision with root package name */
    public static final String f37021G;
    public static final String Gw;

    /* renamed from: H, reason: collision with root package name */
    public static final float f37022H;
    public static final String H02;

    /* renamed from: K, reason: collision with root package name */
    public static final String f37023K;

    /* renamed from: L, reason: collision with root package name */
    public static final String f37024L = (String) wGk.f38517i.getValue();
    public static final long a2F;
    public static final long ar;
    public static final String eeB;
    public static final String jgi;
    public static final String qnE;

    /* renamed from: s0, reason: collision with root package name */
    public static final String f37025s0;

    /* renamed from: E, reason: collision with root package name */
    public int f37026E;

    /* renamed from: J, reason: collision with root package name */
    public final jk f37027J;
    public final tNn PqK;
    public Function1 Qs;

    /* renamed from: R, reason: collision with root package name */
    public final dGS f37029R;

    /* renamed from: V, reason: collision with root package name */
    public final W6 f37030V;

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f37031W;

    /* renamed from: b, reason: collision with root package name */
    public final S0A f37033b;

    /* renamed from: f9, reason: collision with root package name */
    public final XuT f37034f9;
    public final V2 gmP;
    public final ccL olU;
    public final L8H sVU;
    public D5f DOu = aNe.f36890b;
    public boolean IB = W();

    /* renamed from: n9, reason: collision with root package name */
    public final YKm f37035n9 = new dg.F(this, 0);

    /* renamed from: Y, reason: collision with root package name */
    public final wKp f37032Y = new wKp(this);

    /* renamed from: P, reason: collision with root package name */
    public final kVL f37028P = new kVL(this);

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        FL = timeUnit.toMillis(10L);
        ar = TimeUnit.MINUTES.toMillis(3L);
        a2F = timeUnit.toMillis(10L);
        f37022H = 200.0f;
        H02 = (String) wGk.vE.getValue();
        jgi = (String) wGk.MT.getValue();
        f37023K = (String) wGk.f38556v6.getValue();
        qnE = (String) wGk.LmY.getValue();
        f37025s0 = (String) wGk.XF.getValue();
        eeB = (String) wGk.dM8.getValue();
        Gw = (String) wGk.Is.getValue();
        f37021G = (String) wGk.jq.getValue();
    }

    public cFV(S0A s0a, pl2 pl2Var, XuT xuT, L8H l8h, V2 v22, jk jkVar, tNn tnn, W6 w6, HpA hpA, ccL ccl, dGS dgs) {
        this.f37033b = s0a;
        this.f37031W = pl2Var;
        this.f37034f9 = xuT;
        this.sVU = l8h;
        this.gmP = v22;
        this.f37027J = jkVar;
        this.PqK = tnn;
        this.f37030V = w6;
        this.olU = ccl;
        this.f37029R = dgs;
    }

    public static BGx R() {
        return (BGx) QHn.f36286b.b(yB.f38668b, f37024L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        if (r3.f35198f9 < r4.f35198f9) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        r0 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003a, code lost:
    
        if (r5 != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean DOu() {
        /*
            r7 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            com.incognia.internal.tNn r3 = r7.PqK     // Catch: java.lang.Throwable -> L1e
            java.lang.String r4 = "gps"
            com.incognia.internal.BGx r3 = r3.b(r4)     // Catch: java.lang.Throwable -> L1e
            com.incognia.internal.tNn r4 = r7.PqK     // Catch: java.lang.Throwable -> L1e
            java.lang.String r5 = "network"
            com.incognia.internal.BGx r4 = r4.b(r5)     // Catch: java.lang.Throwable -> L1e
            com.incognia.internal.jVu r5 = r7.b(r2, r1)     // Catch: java.lang.Throwable -> L1e
            if (r3 == 0) goto L20
            boolean r6 = com.incognia.internal.P5q.b(r3, r5)     // Catch: java.lang.Throwable -> L1e
            goto L21
        L1e:
            r3 = move-exception
            goto L3e
        L20:
            r6 = r2
        L21:
            if (r4 == 0) goto L28
            boolean r5 = com.incognia.internal.P5q.b(r4, r5)     // Catch: java.lang.Throwable -> L1e
            goto L29
        L28:
            r5 = r2
        L29:
            if (r6 == 0) goto L36
            if (r5 == 0) goto L36
            float r5 = r3.f35198f9     // Catch: java.lang.Throwable -> L1e
            float r0 = r4.f35198f9     // Catch: java.lang.Throwable -> L1e
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 >= 0) goto L3c
            goto L38
        L36:
            if (r6 == 0) goto L3a
        L38:
            r0 = r3
            goto L43
        L3a:
            if (r5 == 0) goto L43
        L3c:
            r0 = r4
            goto L43
        L3e:
            com.incognia.internal.L8H r4 = r7.sVU
            r4.b(r3, r2)
        L43:
            if (r0 == 0) goto L4f
            com.incognia.internal.kT r2 = com.incognia.internal.QHn.f36286b
            java.lang.String r3 = com.incognia.internal.cFV.f37024L
            com.incognia.internal.pVP r4 = com.incognia.internal.pVP.f37864b
            r2.b(r3, r0, r4)
            return r1
        L4f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.cFV.DOu():boolean");
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.DOu = tOI.f38169b;
    }

    @Override // com.incognia.internal.tcn
    public final void PqK() {
        njO.b(this, new C2969E(this, 1));
    }

    @Override // com.incognia.internal.tcn
    public final void V() {
        DF7.b(this);
    }

    @Override // com.incognia.internal.tcn
    public final boolean W() {
        return this.olU.W(f37024L) && this.f37029R.b();
    }

    @Override // com.incognia.internal.sX
    public final void b(S0A s0a) {
        DF7.W(this);
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.DOu = b66.f36939b;
        njO.b(this, new a(14, this));
    }

    @Override // com.incognia.internal.tcn
    public final boolean gmP() {
        return this.IB;
    }

    @Override // com.incognia.internal.tcn
    public final void olU() {
        njO.b(this, new C2969E(this, 0));
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.DOu;
    }

    public static final void sVU(cFV cfv) {
        dGS dgs = cfv.f37029R;
        dgs.f37098f9.add(cfv.f37035n9);
        if (cfv.IB) {
            cfv.DOu();
            try {
                cfv.PqK.b(cfv.f37032Y);
            } catch (Throwable th2) {
                cfv.sVU.b(th2, false);
            }
        }
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f37031W;
    }

    public static final void W(cFV cfv) {
        cfv.getClass();
        try {
            cfv.PqK.W(cfv.f37032Y);
        } catch (Throwable th2) {
            cfv.sVU.b(th2, false);
        }
    }

    @Override // com.incognia.internal.tcn
    public final void b(boolean z5) {
        this.IB = z5;
    }

    public static final void b(cFV cfv, Function0 function0) {
        if (cfv.IB) {
            try {
                cfv.PqK.W(cfv.f37032Y);
            } catch (Throwable th2) {
                cfv.sVU.b(th2, false);
            }
        }
        dGS dgs = cfv.f37029R;
        dgs.f37098f9.remove(cfv.f37035n9);
        cfv.DOu = L4.f35829b;
        function0.invoke();
    }

    public static final void f9(cFV cfv) {
        cfv.DOu();
        try {
            cfv.PqK.b(cfv.f37032Y);
        } catch (Throwable th2) {
            cfv.sVU.b(th2, false);
        }
    }

    public static final void b(cFV cfv, boolean z5) {
        njO.b(cfv, new C2969E(cfv, 2));
    }

    public static final void b(cFV cfv) {
        cfv.getClass();
        DF7.b(cfv);
    }

    public final void b(UZb uZb) {
        if (njO.b(this, new C2972c(12, this, uZb))) {
            return;
        }
        Result.Companion companion = Result.INSTANCE;
        uZb.b(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new KcS(f37024L)))).getValue());
        Unit unit = Unit.INSTANCE;
    }

    public static final void b(cFV cfv, Function1 function1) {
        boolean z5;
        jVu b7 = cfv.b(false, false);
        if (R() != null && P5q.b(R(), b7)) {
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(R())));
            return;
        }
        cfv.Qs = function1;
        cfv.f37026E = 0;
        try {
            z5 = cfv.gmP.b(cfv.f37028P);
        } catch (Throwable th2) {
            cfv.sVU.b(th2, false);
            z5 = false;
        }
        if (z5) {
            cfv.f37026E++;
            return;
        }
        boolean optBoolean = ((JSONObject) cfv.f37033b.f36368b.get()).optBoolean(H02, false);
        boolean optBoolean2 = ((JSONObject) cfv.f37033b.f36368b.get()).optBoolean(jgi, true);
        boolean b8 = optBoolean ? cfv.b("gps") : false;
        boolean b10 = optBoolean2 ? cfv.b("network") : false;
        if (b8 || b10) {
            return;
        }
        Result.Companion companion2 = Result.INSTANCE;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new kx3(f37024L)))));
        cfv.Qs = null;
        cfv.f37026E = 0;
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        njO.b(this, new C2971b(15, this, cj0));
    }

    public final boolean b(String str) {
        try {
            boolean b7 = this.PqK.b(str, this.f37028P);
            if (!b7) {
                return b7;
            }
            this.f37026E++;
            return b7;
        } catch (Throwable th2) {
            this.sVU.b(th2, false);
            return false;
        }
    }

    public final jVu b(boolean z5, boolean z6) {
        long optLong;
        long optLong2;
        S0A s0a = this.f37033b;
        if (((JSONObject) s0a.f36368b.get()).optBoolean(f37023K, false)) {
            if (z5) {
                S0A s0a2 = this.f37033b;
                optLong2 = ((JSONObject) s0a2.f36368b.get()).optLong(eeB, ar);
            } else {
                S0A s0a3 = this.f37033b;
                optLong2 = ((JSONObject) s0a3.f36368b.get()).optLong(f37025s0, FL);
            }
            return new jVu(new n2I(this, optLong2), new pXB(this, z6), new u0w(this));
        }
        if (z5) {
            S0A s0a4 = this.f37033b;
            optLong = ((JSONObject) s0a4.f36368b.get()).optLong(eeB, ar);
        } else {
            S0A s0a5 = this.f37033b;
            optLong = ((JSONObject) s0a5.f36368b.get()).optLong(f37025s0, FL);
        }
        return new jVu(new n2I(this, optLong), new pXB(this, z6));
    }

    public final Pair b(BGx bGx, BGx bGx2) {
        boolean z5 = true;
        boolean optBoolean = ((JSONObject) this.f37033b.f36368b.get()).optBoolean(Gw, true);
        long optLong = ((JSONObject) this.f37033b.f36368b.get()).optLong(f37021G, a2F);
        long j10 = bGx.sVU - (bGx2 != null ? bGx2.sVU : 0L);
        boolean z6 = (bGx2 == null || bGx.gmP == bGx2.gmP) ? false : true;
        if (optBoolean && z6 && j10 >= optLong) {
            return new Pair(Boolean.TRUE, SdK.f36407W);
        }
        if (((JSONObject) this.f37033b.f36368b.get()).optBoolean(qnE, true)) {
            jW jWVar = bGx2 != null ? new jW(bGx2) : null;
            if (jWVar != null) {
                BGx bGx3 = jWVar.f37485b;
                if (bGx3.gmP == bGx.gmP) {
                    float[] fArr = new float[3];
                    Location.distanceBetween(bGx.f35197b, bGx.f35196W, bGx3.f35197b, bGx3.f35196W, fArr);
                    if (fArr[0] <= 100.0f) {
                        z5 = false;
                    }
                }
            }
            return new Pair(Boolean.valueOf(z5), Kcw.f35802W);
        }
        return new Pair(Boolean.FALSE, null);
    }
}
