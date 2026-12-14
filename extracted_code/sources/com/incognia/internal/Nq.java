package com.incognia.internal;

import bg.a;
import dg.C2971b;
import dg.C2986q;
import dg.C2987s;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Nq implements Gg, tcn {

    /* renamed from: J, reason: collision with root package name */
    public final KDK f36056J;
    public final ccL PqK;

    /* renamed from: W, reason: collision with root package name */
    public final XuT f36059W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f36060b;

    /* renamed from: f9, reason: collision with root package name */
    public final S0A f36061f9;
    public final G5G gmP;
    public final K sVU;
    public static final String IB = (String) wGk.f38554u4.getValue();
    public static final String Qs = (String) wGk.w4Q.getValue();

    /* renamed from: E, reason: collision with root package name */
    public static final String f36051E = (String) wGk.Ndw.getValue();

    /* renamed from: n9, reason: collision with root package name */
    public static final String f36055n9 = (String) wGk.LpS.getValue();

    /* renamed from: Y, reason: collision with root package name */
    public static final String f36054Y = (String) wGk.kWZ.getValue();

    /* renamed from: P, reason: collision with root package name */
    public static final String f36053P = (String) wGk.a2F.getValue();

    /* renamed from: L, reason: collision with root package name */
    public static final String f36052L = (String) wGk.f38422H.getValue();

    /* renamed from: V, reason: collision with root package name */
    public D5f f36058V = aNe.f36890b;
    public boolean olU = W();

    /* renamed from: R, reason: collision with root package name */
    public final KYK f36057R = new dg.r(0, this);
    public final a11 DOu = new C2987s(this, 0);

    public Nq(pl2 pl2Var, XuT xuT, S0A s0a, K k10, G5G g5g, KDK kdk, ccL ccl) {
        this.f36060b = pl2Var;
        this.f36059W = xuT;
        this.f36061f9 = s0a;
        this.sVU = k10;
        this.gmP = g5g;
        this.f36056J = kdk;
        this.PqK = ccl;
    }

    public static R0t R() {
        try {
            Integer f92 = QHn.f36286b.f9(IB);
            if (f92 == null) {
                return null;
            }
            int i10 = R0t.f36326W;
            return lW.b(f92.intValue());
        } catch (Throwable unused) {
            QHn.f36286b.b(IB);
            return null;
        }
    }

    public final void DOu() {
        njO.W(this, new C2986q(this, 1));
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.f36058V = tOI.f38169b;
    }

    @Override // com.incognia.internal.tcn
    public final void PqK() {
        njO.b(this, new C2986q(this, 2));
    }

    @Override // com.incognia.internal.tcn
    public final void V() {
        DF7.b(this);
    }

    @Override // com.incognia.internal.tcn
    public final boolean W() {
        return this.PqK.W(f36053P) || this.PqK.W(f36052L);
    }

    @Override // com.incognia.internal.sX
    public final void b(S0A s0a) {
        DF7.W(this);
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.f36058V = b66.f36939b;
        njO.b(this, new a(8, this));
    }

    @Override // com.incognia.internal.tcn
    public final boolean gmP() {
        return this.olU;
    }

    @Override // com.incognia.internal.tcn
    public final void olU() {
        njO.b(this, new C2986q(this, 0));
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.f36058V;
    }

    public static final void gmP(Nq nq) {
        if (nq.olU) {
            nq.gmP.b(nq.f36057R);
        }
        AtomicReference atomicReference = IZZ.f35697W;
        IZZ.b(nq.DOu);
    }

    public static final void sVU(Nq nq) {
        nq.DOu();
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f36060b;
    }

    public static final void W(Nq nq) {
        nq.gmP.b(nq.f36057R);
    }

    @Override // com.incognia.internal.tcn
    public final void b(boolean z5) {
        this.olU = z5;
    }

    public static final void b(Nq nq, Function0 function0) {
        if (nq.olU) {
            nq.gmP.W(nq.f36057R);
        }
        AtomicReference atomicReference = IZZ.f35697W;
        IZZ.f9(nq.DOu);
        nq.f36058V = L4.f35829b;
        function0.invoke();
    }

    public static final void f9(Nq nq) {
        boolean b7 = nq.f36056J.b("android.permission.READ_PHONE_STATE");
        kT kTVar = QHn.f36286b;
        String str = Qs;
        if (Intrinsics.areEqual(kTVar.W(str), Boolean.valueOf(b7))) {
            return;
        }
        kTVar.b(str, Boolean.valueOf(b7));
        if (b7 && nq.olU) {
            nq.gmP.b(nq.f36057R);
        } else {
            if (b7 || !nq.olU) {
                return;
            }
            nq.gmP.W(nq.f36057R);
        }
    }

    public static final void b(Nq nq, R0t r0t) {
        nq.b(r0t);
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        njO.b(this, new C2971b(9, this, cj0));
    }

    public static final void b(Nq nq) {
        nq.gmP.W(nq.f36057R);
    }

    public final void b(R0t r0t) {
        njO.b(this, new C2971b(8, r0t, this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, r1) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(com.incognia.internal.R0t r4, com.incognia.internal.Nq r5) {
        /*
            r5.getClass()
            com.incognia.internal.R0t r0 = R()
            r4.getClass()
            if (r0 != 0) goto Ld
            goto L1b
        Ld:
            com.incognia.internal.INC r1 = com.incognia.internal.INC.f35685f9
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L1b
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r0 == 0) goto L95
        L1b:
            com.incognia.internal.S0A r0 = r5.f36061f9
            java.lang.String r1 = com.incognia.internal.Nq.f36051E
            java.util.concurrent.atomic.AtomicReference r0 = r0.f36368b
            java.lang.Object r0 = r0.get()
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            r2 = 1
            boolean r0 = r0.optBoolean(r1, r2)
            com.incognia.internal.K r1 = r5.sVU
            com.incognia.internal.iA r1 = r1.b()
            com.incognia.internal.r r2 = com.incognia.internal.r.f37977b
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L3d
            if (r0 == 0) goto L3d
            goto L95
        L3d:
            com.incognia.internal.S0A r0 = r5.f36061f9
            java.lang.String r1 = com.incognia.internal.Nq.f36055n9
            java.util.concurrent.atomic.AtomicReference r0 = r0.f36368b
            java.lang.Object r0 = r0.get()
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            r2 = 0
            boolean r0 = r0.optBoolean(r1, r2)
            if (r0 == 0) goto L65
            com.incognia.internal.INC r0 = com.incognia.internal.INC.f35685f9
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L65
            com.incognia.internal.XuT r5 = r5.f36059W
            com.incognia.internal.Nh r0 = new com.incognia.internal.Nh
            com.incognia.internal.dSo r1 = com.incognia.internal.dSo.f37107W
            r0.<init>(r1)
            r5.b(r0)
            goto L95
        L65:
            com.incognia.internal.R0t r0 = R()
            com.incognia.internal.S0A r1 = r5.f36061f9
            java.lang.String r3 = com.incognia.internal.Nq.f36054Y
            java.util.concurrent.atomic.AtomicReference r1 = r1.f36368b
            java.lang.Object r1 = r1.get()
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            boolean r1 = r1.optBoolean(r3, r2)
            if (r1 == 0) goto L95
            com.incognia.internal.INC r1 = com.incognia.internal.INC.f35685f9
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L95
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r0 != 0) goto L95
            com.incognia.internal.XuT r5 = r5.f36059W
            com.incognia.internal.Nh r0 = new com.incognia.internal.Nh
            com.incognia.internal.pPH r1 = com.incognia.internal.pPH.f37860W
            r0.<init>(r1)
            r5.b(r0)
        L95:
            com.incognia.internal.kT r5 = com.incognia.internal.QHn.f36286b
            java.lang.String r0 = com.incognia.internal.Nq.IB
            int r4 = r4.f36327b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5.b(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.Nq.b(com.incognia.internal.R0t, com.incognia.internal.Nq):void");
    }
}
