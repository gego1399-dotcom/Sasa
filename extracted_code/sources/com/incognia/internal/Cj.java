package com.incognia.internal;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Cj implements M1 {
    public static final String DOu;
    public static final String IB;

    /* renamed from: J, reason: collision with root package name */
    public static final String f35255J;
    public static final String PqK;

    /* renamed from: R, reason: collision with root package name */
    public static final String f35256R;

    /* renamed from: V, reason: collision with root package name */
    public static final String f35257V;

    /* renamed from: W, reason: collision with root package name */
    public static final String f35258W;

    /* renamed from: b, reason: collision with root package name */
    public static final String f35259b;

    /* renamed from: f9, reason: collision with root package name */
    public static final String f35260f9;
    public static final String gmP;
    public static final String olU;
    public static final String sVU;

    static {
        f35259b = (String) wGk.eym.getValue();
        f35258W = (String) wGk.lqg.getValue();
        f35260f9 = (String) wGk.f38524la.getValue();
        sVU = (String) wGk.bn.getValue();
        gmP = (String) wGk.f38542ra.getValue();
        f35255J = (String) wGk.tG.getValue();
        PqK = (String) wGk.nG.getValue();
        f35257V = (String) wGk.f38455P6.getValue();
        olU = (String) wGk.bFT.getValue();
        f35256R = (String) wGk.f38479W.getValue();
        DOu = (String) wGk.f38472U.getValue();
        IB = (String) wGk.f38441Mf.getValue();
    }

    @Override // com.incognia.internal.M1
    public final boolean W() {
        return true;
    }

    @Override // com.incognia.internal.M1
    public final int b() {
        return 1;
    }

    @Override // com.incognia.internal.M1
    public final void b(Context context) {
        vQ vQVar = new vQ(context, f35259b);
        vQ vQVar2 = new vQ(context, f35258W);
        vQ vQVar3 = new vQ(context, f35260f9);
        bdh b7 = new d9U(vQVar2, vQVar3, vQVar).b();
        if (Intrinsics.areEqual(b7, GmL.f35597W)) {
            b(vQVar2, sVU, gmP, f35255J);
        } else if (Intrinsics.areEqual(b7, Q7W.f36279W)) {
            b(vQVar3, PqK, f35257V, olU);
        } else {
            Intrinsics.areEqual(b7, odR.f37817W);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(com.incognia.internal.vQ r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
        /*
            com.incognia.internal.Wjl r0 = new com.incognia.internal.Wjl
            com.incognia.internal.h r0 = new com.incognia.internal.h
            java.lang.String r0 = com.incognia.internal.Wjl.f36661b
            java.lang.String r1 = com.incognia.internal.Wjl.f36660W
            java.lang.String r0 = r3.W(r0, r1)
            if (r0 == 0) goto L25
            java.lang.String r1 = com.incognia.internal.Cj.IB
            java.lang.String r2 = ""
            java.lang.String r0 = kotlin.text.p.k1(r0, r1, r2)
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.toLowerCase(r1)
            com.incognia.internal.Nk6 r1 = com.incognia.internal.QHn.sVU
            java.lang.String r2 = com.incognia.internal.Cj.DOu
            r1.b(r2, r0)
        L25:
            java.lang.String r0 = com.incognia.internal.h.f37307b
            java.lang.String r5 = r3.W(r5, r0)
            if (r5 != 0) goto L3b
            java.lang.String r5 = com.incognia.internal.h.f37306W
            java.lang.String r6 = r3.W(r6, r5)
            if (r6 != 0) goto L3a
            java.lang.String r5 = r3.W(r4, r5)
            goto L3b
        L3a:
            r5 = r6
        L3b:
            if (r5 == 0) goto L4f
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>(r5)
            java.lang.String r4 = com.incognia.internal.h.f37308f9
            boolean r5 = r3.has(r4)
            if (r5 == 0) goto L4f
            java.lang.String r3 = r3.getString(r4)
            goto L50
        L4f:
            r3 = 0
        L50:
            if (r3 == 0) goto L59
            com.incognia.internal.Nk6 r4 = com.incognia.internal.QHn.sVU
            java.lang.String r5 = com.incognia.internal.Cj.f35256R
            r4.b(r5, r3)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.Cj.b(com.incognia.internal.vQ, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
