package com.incognia.internal;

import bg.a;
import dg.C2971b;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class fU implements Gg, tcn {
    public static final String DOu = (String) wGk.nsi.getValue();
    public static final String IB = (String) wGk.a2F.getValue();
    public static final String Qs = (String) wGk.f38422H.getValue();

    /* renamed from: J, reason: collision with root package name */
    public final ccL f37208J;

    /* renamed from: W, reason: collision with root package name */
    public final G5G f37211W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f37212b;

    /* renamed from: f9, reason: collision with root package name */
    public final KDK f37213f9;
    public final S0A gmP;
    public final K sVU;
    public D5f PqK = aNe.f36890b;

    /* renamed from: V, reason: collision with root package name */
    public boolean f37210V = W();
    public final ozT olU = new ozT(ocM.f37815b, gDl.f37259b, Qs);

    /* renamed from: R, reason: collision with root package name */
    public final KYK f37209R = new dg.r(1, this);

    public fU(pl2 pl2Var, W6 w6, G5G g5g, KDK kdk, K k10, S0A s0a, ccL ccl) {
        this.f37212b = pl2Var;
        this.f37211W = g5g;
        this.f37213f9 = kdk;
        this.sVU = k10;
        this.gmP = s0a;
        this.f37208J = ccl;
    }

    public static R0t DOu() {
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

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7, r1) == false) goto L21;
     */
    /* JADX WARN: Type inference failed for: r3v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void W(com.incognia.internal.fU r6, com.incognia.internal.R0t r7) {
        /*
            r6.getClass()
            com.incognia.internal.R0t r0 = DOu()
            r7.getClass()
            if (r0 != 0) goto Ld
            goto L1b
        Ld:
            com.incognia.internal.INC r1 = com.incognia.internal.INC.f35685f9
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L1b
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r1)
            if (r0 == 0) goto L93
        L1b:
            java.util.List r0 = r6.R()
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt.I0(r0)
            com.incognia.internal.sh r1 = new com.incognia.internal.sh
            int r2 = r7.f36327b
            long r3 = java.lang.System.currentTimeMillis()
            com.incognia.internal.K r5 = r6.sVU
            com.incognia.internal.iA r5 = r5.b()
            java.lang.String r5 = r5.b()
            r1.<init>(r2, r3, r5)
            r0.add(r1)
            int r1 = r0.size()
            com.incognia.internal.S0A r2 = r6.gmP
            java.lang.String r3 = com.incognia.internal.fU.DOu
            java.util.concurrent.atomic.AtomicReference r2 = r2.f36368b
            java.lang.Object r2 = r2.get()
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            r4 = 10
            int r2 = r2.optInt(r3, r4)
            if (r1 <= r2) goto L57
            r1 = 0
            r0.remove(r1)
        L57:
            com.incognia.internal.ozT r6 = r6.olU
            r6.getClass()
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L65:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L79
            java.lang.Object r2 = r0.next()
            kotlin.jvm.internal.Lambda r3 = r6.f37831b
            java.lang.Object r2 = r3.invoke(r2)
            r1.put(r2)
            goto L65
        L79:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r6 = r6.f37832f9
            org.json.JSONObject r6 = r0.put(r6, r1)
            if (r6 == 0) goto L8b
            java.lang.String r6 = r6.toString()
            goto L8c
        L8b:
            r6 = 0
        L8c:
            com.incognia.internal.kT r0 = com.incognia.internal.QHn.f36286b
            java.lang.String r1 = com.incognia.internal.fU.Qs
            r0.b(r1, r6)
        L93:
            com.incognia.internal.kT r6 = com.incognia.internal.QHn.f36286b
            java.lang.String r0 = com.incognia.internal.fU.IB
            int r7 = r7.f36327b
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6.b(r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.fU.W(com.incognia.internal.fU, com.incognia.internal.R0t):void");
    }

    public static final void f9(fU fUVar) {
        if (fUVar.f37210V) {
            fUVar.f37211W.b(fUVar.f37209R);
        }
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.PqK = tOI.f38169b;
    }

    @Override // com.incognia.internal.tcn
    public final void PqK() {
        njO.b(this, new dg.K(this, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:2:0x0000, B:4:0x000f, B:7:0x001d, B:9:0x0029, B:12:0x003c), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[RETURN] */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List R() {
        /*
            r7 = this;
            com.incognia.internal.ozT r0 = r7.olU     // Catch: java.lang.Throwable -> L42
            com.incognia.internal.kT r1 = com.incognia.internal.QHn.f36286b     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = com.incognia.internal.fU.Qs     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r1.gmP(r2)     // Catch: java.lang.Throwable -> L42
            r0.getClass()     // Catch: java.lang.Throwable -> L42
            if (r1 == 0) goto L39
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L42
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r0.f37832f9     // Catch: java.lang.Throwable -> L42
            org.json.JSONArray r1 = r2.optJSONArray(r1)     // Catch: java.lang.Throwable -> L42
            if (r1 != 0) goto L1d
            goto L39
        L1d:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L42
            r2.<init>()     // Catch: java.lang.Throwable -> L42
            int r3 = r1.length()     // Catch: java.lang.Throwable -> L42
            r4 = 0
        L27:
            if (r4 >= r3) goto L3a
            kotlin.jvm.internal.Lambda r5 = r0.f37830W     // Catch: java.lang.Throwable -> L42
            org.json.JSONObject r6 = r1.getJSONObject(r4)     // Catch: java.lang.Throwable -> L42
            java.lang.Object r5 = r5.invoke(r6)     // Catch: java.lang.Throwable -> L42
            r2.add(r5)     // Catch: java.lang.Throwable -> L42
            int r4 = r4 + 1
            goto L27
        L39:
            r2 = 0
        L3a:
            if (r2 != 0) goto L41
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L42
            return r0
        L41:
            return r2
        L42:
            com.incognia.internal.kT r0 = com.incognia.internal.QHn.f36286b
            java.lang.String r1 = com.incognia.internal.fU.Qs
            r0.b(r1)
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.fU.R():java.util.List");
    }

    @Override // com.incognia.internal.tcn
    public final void V() {
        DF7.b(this);
    }

    @Override // com.incognia.internal.sX
    public final void b(S0A s0a) {
        DF7.W(this);
    }

    @Override // com.incognia.internal.tcn
    public final boolean gmP() {
        return this.f37210V;
    }

    @Override // com.incognia.internal.tcn
    public final void olU() {
        njO.b(this, new dg.K(this, 0));
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.PqK;
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f37212b;
    }

    @Override // com.incognia.internal.tcn
    public final void b(boolean z5) {
        this.f37210V = z5;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.PqK = b66.f36939b;
        njO.b(this, new a(17, this));
    }

    public static final void b(fU fUVar, Function0 function0) {
        if (fUVar.f37210V) {
            fUVar.f37211W.W(fUVar.f37209R);
        }
        fUVar.PqK = L4.f35829b;
        function0.invoke();
    }

    public static final void b(fU fUVar, R0t r0t) {
        njO.b(fUVar, new C2971b(20, fUVar, r0t));
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        njO.b(this, new C2971b(19, this, cj0));
    }

    public static final void b(fU fUVar) {
        fUVar.f37211W.W(fUVar.f37209R);
    }

    public final void b(yi yiVar) {
        if (njO.b(this, new dg.L(this, yiVar, 1))) {
            return;
        }
        Result.Companion companion = Result.INSTANCE;
        yiVar.b(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new KcS(IB)))).getValue());
        Unit unit = Unit.INSTANCE;
    }

    public final void b(FmN fmN) {
        if (njO.b(this, new dg.L(this, fmN, 0))) {
            return;
        }
        Result.Companion companion = Result.INSTANCE;
        fmN.b(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new KcS(Qs)))).getValue());
        Unit unit = Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public static final void b(fU fUVar, Function1 function1) {
        JSONObject jSONObject;
        if (fUVar.f37213f9.b("android.permission.READ_PHONE_STATE")) {
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(fUVar.R())));
            List emptyList = CollectionsKt.emptyList();
            ozT ozt = fUVar.olU;
            ozt.getClass();
            if (emptyList != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = emptyList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(ozt.f37831b.invoke(it.next()));
                }
                jSONObject = new JSONObject().put(ozt.f37832f9, jSONArray);
            } else {
                jSONObject = null;
            }
            QHn.f36286b.b(Qs, jSONObject != null ? jSONObject.toString() : null);
            return;
        }
        Result.Companion companion2 = Result.INSTANCE;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new mn(Qs)))));
    }

    @Override // com.incognia.internal.tcn
    public final boolean W() {
        return this.f37208J.W(IB) || this.f37208J.W(Qs);
    }

    public static final void W(fU fUVar) {
        fUVar.f37211W.b(fUVar.f37209R);
    }

    public static final void W(fU fUVar, Function1 function1) {
        if (fUVar.f37213f9.b("android.permission.READ_PHONE_STATE")) {
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(DOu())));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new mn(IB)))));
        }
    }
}
