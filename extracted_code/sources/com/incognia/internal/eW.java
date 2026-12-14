package com.incognia.internal;

import bg.a;
import dg.C2971b;
import dg.C2972c;
import dg.H;
import dg.I;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class eW implements Gg, tcn {
    public Function1 IB;

    /* renamed from: J, reason: collision with root package name */
    public final S0A f37160J;
    public final lDy PqK;

    /* renamed from: V, reason: collision with root package name */
    public final ccL f37162V;

    /* renamed from: W, reason: collision with root package name */
    public final XuT f37163W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f37164b;

    /* renamed from: f9, reason: collision with root package name */
    public final L8H f37165f9;
    public final d94 gmP;
    public final dGS olU;
    public final W6 sVU;

    /* renamed from: Y, reason: collision with root package name */
    public static final String f37158Y = (String) wGk.iM.getValue();

    /* renamed from: P, reason: collision with root package name */
    public static final String f37157P = (String) wGk.UGv.getValue();

    /* renamed from: L, reason: collision with root package name */
    public static final long f37156L = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: R, reason: collision with root package name */
    public D5f f37161R = aNe.f36890b;
    public boolean DOu = W();
    public final YKm Qs = new dg.F(this, 1);

    /* renamed from: E, reason: collision with root package name */
    public final pYm f37159E = new I(this, 0);

    /* renamed from: n9, reason: collision with root package name */
    public final ozT f37166n9 = new ozT(lFG.f37604b, uS.f38266b, f37158Y);

    public eW(pl2 pl2Var, XuT xuT, L8H l8h, YT yt, W6 w6, d94 d94Var, S0A s0a, lDy ldy, ccL ccl, dGS dgs) {
        this.f37164b = pl2Var;
        this.f37163W = xuT;
        this.f37165f9 = l8h;
        this.sVU = w6;
        this.gmP = d94Var;
        this.f37160J = s0a;
        this.PqK = ldy;
        this.f37162V = ccl;
        this.olU = dgs;
    }

    public final boolean DOu() {
        try {
            return this.gmP.b(new I(this, 1));
        } catch (Throwable th2) {
            this.f37165f9.b(th2, false);
            return false;
        }
    }

    public final void IB() {
        try {
            ArrayList W5 = this.gmP.W();
            if (W5 != null) {
                W(W5);
            }
            this.gmP.W(this.f37159E);
        } catch (Throwable th2) {
            this.f37165f9.b(th2, false);
        }
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.f37161R = tOI.f38169b;
    }

    @Override // com.incognia.internal.tcn
    public final void PqK() {
        njO.b(this, new H(this, 0));
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final ArrayList R() {
        JSONArray optJSONArray;
        try {
            ozT ozt = this.f37166n9;
            String gmP = QHn.f36286b.gmP(f37158Y);
            ozt.getClass();
            if (gmP == null || (optJSONArray = new JSONObject(gmP).optJSONArray(ozt.f37832f9)) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = optJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                arrayList.add(ozt.f37830W.invoke(optJSONArray.getJSONObject(i10)));
            }
            return arrayList;
        } catch (Throwable unused) {
            QHn.f36286b.b(f37158Y);
            return null;
        }
    }

    @Override // com.incognia.internal.tcn
    public final void V() {
        DF7.b(this);
    }

    @Override // com.incognia.internal.tcn
    public final boolean W() {
        return this.f37162V.W(f37158Y) && this.olU.b();
    }

    @Override // com.incognia.internal.sX
    public final void b(S0A s0a) {
        DF7.W(this);
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.f37161R = b66.f36939b;
        njO.b(this, new a(16, this));
    }

    @Override // com.incognia.internal.tcn
    public final boolean gmP() {
        return this.DOu;
    }

    @Override // com.incognia.internal.tcn
    public final void olU() {
        njO.b(this, new H(this, 2));
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.f37161R;
    }

    public static final void sVU(eW eWVar) {
        dGS dgs = eWVar.olU;
        dgs.f37098f9.add(eWVar.Qs);
        if (eWVar.DOu) {
            eWVar.IB();
        }
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f37164b;
    }

    public static final void W(eW eWVar) {
        eWVar.getClass();
        try {
            eWVar.gmP.f9(eWVar.f37159E);
        } catch (Throwable th2) {
            eWVar.f37165f9.b(th2, false);
        }
    }

    @Override // com.incognia.internal.tcn
    public final void b(boolean z5) {
        this.DOu = z5;
    }

    public static final void b(eW eWVar, Function0 function0) {
        if (eWVar.DOu) {
            try {
                eWVar.gmP.f9(eWVar.f37159E);
            } catch (Throwable th2) {
                eWVar.f37165f9.b(th2, false);
            }
        }
        dGS dgs = eWVar.olU;
        dgs.f37098f9.remove(eWVar.Qs);
        eWVar.f37161R = L4.f35829b;
        function0.invoke();
    }

    public static final void f9(eW eWVar, List list) {
        njO.b(eWVar, new dg.J(eWVar, list, 1));
    }

    public static final void f9(eW eWVar) {
        eWVar.IB();
    }

    public static final void W(eW eWVar, List list) {
        ArrayList R5 = eWVar.W(list) ? eWVar.R() : null;
        Function1 function1 = eWVar.IB;
        if (function1 != null) {
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(R5)));
        }
        eWVar.IB = null;
    }

    public static final void sVU(eW eWVar, List list) {
        Object obj;
        if (list != null) {
            ArrayList R5 = eWVar.R();
            if (eWVar.W(list)) {
                Function1 function1 = eWVar.IB;
                Object obj2 = null;
                if (function1 != null) {
                    Result.Companion companion = Result.INSTANCE;
                    function1.invoke(Result.m65boximpl(Result.m66constructorimpl(eWVar.R())));
                    eWVar.IB = null;
                    return;
                }
                if (((JSONObject) eWVar.f37160J.f36368b.get()).optBoolean(f37157P, true)) {
                    lDy ldy = eWVar.PqK;
                    if (R5 != null && !R5.isEmpty() && !list.isEmpty()) {
                        int size = R5.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size) {
                                obj = null;
                                break;
                            }
                            obj = R5.get(i10);
                            i10++;
                            if (((MM) obj).sVU) {
                                break;
                            }
                        }
                        MM mm2 = (MM) obj;
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((MM) next).sVU) {
                                obj2 = next;
                                break;
                            }
                        }
                        MM mm3 = (MM) obj2;
                        if (mm2 != null && mm3 != null) {
                            String str = mm2.PqK;
                            String str2 = mm2.f35901J;
                            zPj zpj = new zPj(str, str2);
                            zPj zpj2 = new zPj(mm3.PqK, mm3.f35901J);
                            if ((str != null || str2 != null) && Intrinsics.areEqual(zpj, zpj2)) {
                                return;
                            }
                        }
                        LinkedHashMap b7 = ldy.b(R5);
                        LinkedHashMap b8 = ldy.b(list);
                        double x02 = CollectionsKt.x0(b8.values()) + CollectionsKt.x0(b7.values());
                        double d7 = 0.0d;
                        if (x02 != 0.0d) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry entry : b7.entrySet()) {
                                if (b8.containsKey(entry.getKey())) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            double x03 = CollectionsKt.x0(linkedHashMap.values());
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            for (Map.Entry entry2 : b8.entrySet()) {
                                if (b7.containsKey(entry2.getKey())) {
                                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                                }
                            }
                            d7 = (CollectionsKt.x0(linkedHashMap2.values()) + x03) / x02;
                        }
                        if (d7 > 0.15d) {
                            return;
                        }
                    }
                    eWVar.f37163W.b(new Nh(PiD.f36236W));
                    return;
                }
                return;
            }
            return;
        }
        eWVar.getClass();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final boolean W(List list) {
        if (list != null && !b(list)) {
            ArrayList R5 = R();
            if (R5 != null && !R5.isEmpty() && !list.isEmpty() && R5.size() == list.size()) {
                if (!R5.isEmpty()) {
                    int size = R5.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = R5.get(i10);
                        i10++;
                        if (!list.contains((MM) obj)) {
                        }
                    }
                }
            }
            ozT ozt = this.f37166n9;
            ozt.getClass();
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(ozt.f37831b.invoke(it.next()));
            }
            JSONObject put = new JSONObject().put(ozt.f37832f9, jSONArray);
            QHn.f36286b.b(f37158Y, put != null ? put.toString() : null);
            return true;
        }
        return false;
    }

    public static final void b(eW eWVar, boolean z5) {
        njO.b(eWVar, new H(eWVar, 1));
    }

    public static final void b(eW eWVar) {
        eWVar.getClass();
        DF7.b(eWVar);
    }

    public final void b(xSL xsl) {
        if (njO.b(this, new C2972c(13, this, xsl))) {
            return;
        }
        Result.Companion companion = Result.INSTANCE;
        xsl.b(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new KcS(f37158Y)))).getValue());
        Unit unit = Unit.INSTANCE;
    }

    public static final void b(eW eWVar, Function1 function1) {
        if (eWVar.R() != null && !eWVar.b(eWVar.R())) {
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(eWVar.R())));
        } else if (!eWVar.DOu()) {
            Result.Companion companion2 = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new kx3(f37158Y)))));
        } else {
            eWVar.IB = function1;
        }
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        njO.b(this, new C2971b(18, this, cj0));
    }

    public static final void b(eW eWVar, List list) {
        njO.b(eWVar, new dg.J(eWVar, list, 0));
    }

    public final boolean b(List list) {
        Long l10;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Long valueOf = Long.valueOf(((MM) it.next()).f35905f9);
            while (it.hasNext()) {
                Long valueOf2 = Long.valueOf(((MM) it.next()).f35905f9);
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
            l10 = valueOf;
        } else {
            l10 = null;
        }
        if (l10 == null) {
            return true;
        }
        this.sVU.getClass();
        return System.currentTimeMillis() - l10.longValue() > f37156L;
    }
}
