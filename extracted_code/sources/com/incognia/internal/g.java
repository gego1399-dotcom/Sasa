package com.incognia.internal;

import Pa.d;
import Vb.c;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.s;
import kotlin.text.StringsKt;
import kotlin.text.a;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: W, reason: collision with root package name */
    public final S0A f37244W;

    /* renamed from: b, reason: collision with root package name */
    public final Context f37245b;

    /* renamed from: f9, reason: collision with root package name */
    public final ActivityManager f37246f9;
    public final Kn5 sVU = new Kn5();
    public static final String gmP = (String) wGk.TqF.getValue();

    /* renamed from: J, reason: collision with root package name */
    public static final String f37243J = (String) wGk.fsI.getValue();

    public g(Context context, S0A s0a) {
        this.f37245b = context;
        this.f37244W = s0a;
        this.f37246f9 = (ActivityManager) context.getSystemService("activity");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:173:0x02ca. Please report as an issue. */
    public final ArrayList b() {
        int collectionSizeOrDefault;
        Long l10;
        Integer num;
        lrk lrkVar;
        Pair pair;
        ArrayList arrayList;
        int i10;
        int i11;
        zMr zmr;
        bP bPVar;
        Long l11;
        Integer num2;
        String str;
        String str2;
        MOB mob;
        Boolean bool;
        s9t s9tVar;
        Throwable th2;
        Pair pair2;
        BufferedReader bufferedReader;
        Throwable th3;
        int i12;
        int i13;
        s9t s9tVar2;
        Boolean bool2;
        List list;
        boolean z5;
        Long l12 = 0L;
        int i14 = 0;
        Integer num3 = 0;
        Throwable th4 = null;
        if (!CnH.b(CnH.f35271b, 30, 0, 2)) {
            return null;
        }
        lrk lrkVar2 = new lrk(((JSONObject) this.f37244W.f36368b.get()).optInt(f37243J, 10), ((JSONObject) this.f37244W.f36368b.get()).optBoolean(gmP, false));
        List<ApplicationExitInfo> historicalProcessExitReasons = this.f37246f9.getHistoricalProcessExitReasons(this.f37245b.getPackageName(), 0, 0);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(historicalProcessExitReasons, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator<T> it = historicalProcessExitReasons.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo c2 = d.c(it.next());
            if (c2.getReason() != 5) {
                InputStream traceInputStream = c2.getTraceInputStream();
                if (traceInputStream == null) {
                    pair2 = new Pair(th4, th4);
                } else {
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(traceInputStream, a.f50919a), JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
                        try {
                            W2t w2t = new W2t();
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            objectRef.f50892a = new zu0();
                            ArrayList arrayList3 = new ArrayList();
                            StringBuilder sb2 = new StringBuilder();
                            s sVar = new s();
                            StringBuilder sb3 = new StringBuilder();
                            try {
                                bufferedReader = bufferedReader2;
                                try {
                                    c.u(bufferedReader, new bUd(lrkVar2, sb3, w2t, sVar, objectRef, sb2, arrayList3));
                                    if (arrayList3.isEmpty()) {
                                        i12 = i14;
                                    } else {
                                        int size = arrayList3.size();
                                        int i15 = i14;
                                        i12 = i15;
                                        while (i15 < size) {
                                            try {
                                                Object obj = arrayList3.get(i15);
                                                i15++;
                                                if (Intrinsics.areEqual(((ECc) obj).olU, Kj1.f35807f9) && (i12 = i12 + 1) < 0) {
                                                    CollectionsKt.B0();
                                                    throw th4;
                                                }
                                            } catch (Throwable th5) {
                                                th3 = th5;
                                                th2 = th4;
                                                try {
                                                    throw th3;
                                                } catch (Throwable th6) {
                                                    P4.y.A(bufferedReader, th3);
                                                    throw th6;
                                                }
                                            }
                                        }
                                    }
                                    if (arrayList3.isEmpty()) {
                                        i13 = 0;
                                    } else {
                                        int size2 = arrayList3.size();
                                        int i16 = 0;
                                        i13 = 0;
                                        while (i16 < size2) {
                                            Object obj2 = arrayList3.get(i16);
                                            i16++;
                                            ECc eCc = (ECc) obj2;
                                            th2 = th4;
                                            if (Intrinsics.areEqual(eCc.olU, Kj1.f35807f9)) {
                                                RuF ruF = eCc.PqK;
                                                if (ruF == null) {
                                                    continue;
                                                } else {
                                                    if (!Intrinsics.areEqual(ruF, ue5.f38285f9) && !Intrinsics.areEqual(ruF, wN.f38573f9)) {
                                                    }
                                                    i13++;
                                                    if (i13 < 0) {
                                                        CollectionsKt.B0();
                                                        throw th2;
                                                    }
                                                }
                                            }
                                            th4 = th2;
                                        }
                                    }
                                    th2 = th4;
                                } catch (Throwable th7) {
                                    th = th7;
                                    th2 = th4;
                                    th3 = th;
                                    throw th3;
                                }
                                try {
                                    List b7 = lrkVar2.b(arrayList3);
                                    Object obj3 = lrkVar2.f37650W ? StringsKt.i2(sb3.toString()).toString() : th2;
                                    w2t.Qs = Long.valueOf(i12);
                                    w2t.f36615E = Long.valueOf(i13);
                                    w2t.DOu = b7;
                                    Pair pair3 = new Pair(w2t.b(), obj3);
                                    try {
                                        bufferedReader.close();
                                        pair2 = pair3;
                                    } catch (Throwable unused) {
                                        Throwable th8 = th2;
                                        pair2 = new Pair(th8, th8);
                                        s9tVar2 = (s9t) pair2.f50799a;
                                        str2 = (String) pair2.f50800b;
                                        if (s9tVar2 != null) {
                                        }
                                        bool2 = null;
                                        s9tVar = s9tVar2;
                                        bool = bool2;
                                        l10 = l12;
                                        num = num3;
                                        lrkVar = lrkVar2;
                                        mob = null;
                                        arrayList2.add(new huR(c2.getPss(), c2.getRss(), c2.getReason(), c2.getStatus(), c2.getTimestamp(), c2.getDescription(), c2.getProcessName(), bool, str2, mob, s9tVar));
                                        lrkVar2 = lrkVar;
                                        l12 = l10;
                                        num3 = num;
                                        i14 = 0;
                                        th4 = null;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    th3 = th;
                                    throw th3;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                bufferedReader = bufferedReader2;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            th2 = th4;
                            bufferedReader = bufferedReader2;
                        }
                    } catch (Throwable unused2) {
                        th2 = th4;
                    }
                }
                s9tVar2 = (s9t) pair2.f50799a;
                str2 = (String) pair2.f50800b;
                if (s9tVar2 != null || (list = s9tVar2.DOu) == null) {
                    bool2 = null;
                } else {
                    if (!list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual(((ECc) it2.next()).olU, Kj1.f35807f9)) {
                                z5 = true;
                                bool2 = Boolean.valueOf(z5);
                            }
                        }
                    }
                    z5 = false;
                    bool2 = Boolean.valueOf(z5);
                }
                s9tVar = s9tVar2;
                bool = bool2;
                l10 = l12;
                num = num3;
                lrkVar = lrkVar2;
                mob = null;
            } else {
                InputStream traceInputStream2 = c2.getTraceInputStream();
                if (traceInputStream2 == null) {
                    pair = new Pair(null, null);
                    l10 = l12;
                    num = num3;
                } else {
                    bP bPVar2 = new bP(traceInputStream2);
                    Boolean bool3 = Boolean.FALSE;
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Boolean bool4 = bool3;
                    Long l13 = l12;
                    Long l14 = l13;
                    Long l15 = l14;
                    Long l16 = l15;
                    Long l17 = l16;
                    Long l18 = l17;
                    zMr zmr2 = null;
                    Long l19 = null;
                    String str3 = null;
                    String str4 = null;
                    String str5 = null;
                    String str6 = null;
                    ipD ipd = null;
                    String str7 = null;
                    while (bPVar2.b()) {
                        gN W5 = bPVar2.W();
                        switch (W5.f37265b) {
                            case 1:
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                l13 = Long.valueOf(W5.b());
                                break;
                            case 2:
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                str3 = W5.W();
                                break;
                            case 3:
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                str4 = W5.W();
                                break;
                            case 4:
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                str5 = W5.W();
                                break;
                            case 5:
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                l14 = Long.valueOf(W5.b());
                                break;
                            case 6:
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                l19 = Long.valueOf(W5.b());
                                l15 = l19;
                                break;
                            case 7:
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                l16 = Long.valueOf(W5.b());
                                break;
                            case 8:
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                str6 = W5.W();
                                break;
                            case 9:
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                arrayList4.add(W5.W());
                                break;
                            case 10:
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                bP bPVar3 = new bP(new ByteArrayInputStream(W5.f37264W));
                                Boolean bool5 = Boolean.FALSE;
                                Boolean bool6 = bool5;
                                Long l20 = l10;
                                Integer num4 = num;
                                Integer num5 = num4;
                                Integer num6 = num5;
                                Integer num7 = num6;
                                String str8 = null;
                                String str9 = null;
                                while (bPVar3.b()) {
                                    gN W10 = bPVar3.W();
                                    switch (W10.f37265b) {
                                        case 1:
                                            num4 = Integer.valueOf(xFC.W(W10.f37264W).intValue());
                                            break;
                                        case 2:
                                            str8 = W10.W();
                                            break;
                                        case 3:
                                            num5 = Integer.valueOf(xFC.W(W10.f37264W).intValue());
                                            break;
                                        case 4:
                                            str9 = W10.W();
                                            break;
                                        case 5:
                                            bool5 = Boolean.valueOf(xFC.W(W10.f37264W).intValue() != 0);
                                            break;
                                        case 6:
                                            num6 = Integer.valueOf(xFC.W(W10.f37264W).intValue());
                                            break;
                                        case 7:
                                            num7 = Integer.valueOf(xFC.W(W10.f37264W).intValue());
                                            break;
                                        case 8:
                                            bool6 = Boolean.valueOf(xFC.W(W10.f37264W).intValue() != 0);
                                            break;
                                        case 9:
                                            l20 = Long.valueOf(W10.b());
                                            break;
                                    }
                                }
                                ipd = new ipD(num4, str8, num5, str9, bool5, num6, num7, bool6, l20);
                                break;
                            case 11:
                            case 12:
                            case 13:
                            case 17:
                            case 18:
                            case 19:
                            case 21:
                            default:
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                break;
                            case 14:
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                str7 = W5.W();
                                break;
                            case 15:
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                bP bPVar4 = new bP(new ByteArrayInputStream(W5.f37264W));
                                String str10 = null;
                                uR2 ur2 = null;
                                while (bPVar4.b()) {
                                    gN W11 = bPVar4.W();
                                    int i17 = W11.f37265b;
                                    if (i17 == 1) {
                                        str10 = W11.W();
                                    } else if (i17 == 2) {
                                        bP bPVar5 = new bP(new ByteArrayInputStream(W11.f37264W));
                                        long j10 = 0;
                                        long j11 = 0;
                                        qWe qwe = null;
                                        while (bPVar5.b()) {
                                            gN W12 = bPVar5.W();
                                            int i18 = W12.f37265b;
                                            if (i18 == 1) {
                                                j10 = W12.b();
                                            } else if (i18 == 2) {
                                                j11 = W12.b();
                                            } else if (i18 == 3) {
                                                bP bPVar6 = new bP(new ByteArrayInputStream(W12.f37264W));
                                                ArrayList arrayList6 = new ArrayList();
                                                ArrayList arrayList7 = new ArrayList();
                                                Long l21 = l10;
                                                Long l22 = l21;
                                                Long l23 = l22;
                                                Long l24 = l23;
                                                while (bPVar6.b()) {
                                                    gN W13 = bPVar6.W();
                                                    switch (W13.f37265b) {
                                                        case 1:
                                                            l21 = Long.valueOf(W13.b());
                                                            break;
                                                        case 2:
                                                            l22 = Long.valueOf(W13.b());
                                                            break;
                                                        case 3:
                                                            l23 = Long.valueOf(W13.b());
                                                            break;
                                                        case 4:
                                                            arrayList6.add(BcE.b(W13.f37264W));
                                                            break;
                                                        case 5:
                                                            l24 = Long.valueOf(W13.b());
                                                            break;
                                                        case 6:
                                                            arrayList7.add(BcE.b(W13.f37264W));
                                                            break;
                                                    }
                                                }
                                                qwe = new qWe(l21, l22, l23, arrayList6, l24, arrayList7);
                                            }
                                        }
                                        ur2 = new uR2(j10, j11, qwe);
                                    }
                                }
                                arrayList5.add(new jo(str10, ur2));
                                break;
                            case 16:
                                if (zmr2 == null) {
                                    bP bPVar7 = new bP(new ByteArrayInputStream(W5.f37264W));
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    zMr zmr3 = null;
                                    Long l25 = null;
                                    while (bPVar7.b()) {
                                        gN W14 = bPVar7.W();
                                        zMr zmr4 = zmr2;
                                        int i19 = W14.f37265b;
                                        if (i19 == 1) {
                                            l25 = Long.valueOf(W14.b());
                                        } else if (i19 == 2) {
                                            bP bPVar8 = new bP(new ByteArrayInputStream(W14.f37264W));
                                            ArrayList arrayList8 = new ArrayList();
                                            ArrayList arrayList9 = new ArrayList();
                                            ArrayList arrayList10 = new ArrayList();
                                            Long l26 = l12;
                                            Long l27 = l26;
                                            Long l28 = l27;
                                            String str11 = null;
                                            while (bPVar8.b()) {
                                                bP bPVar9 = bPVar8;
                                                gN W15 = bPVar9.W();
                                                bP bPVar10 = bPVar2;
                                                switch (W15.f37265b) {
                                                    case 1:
                                                        l26 = Long.valueOf(W15.b());
                                                        bPVar8 = bPVar9;
                                                        bPVar2 = bPVar10;
                                                        break;
                                                    case 2:
                                                        str11 = W15.W();
                                                        bPVar8 = bPVar9;
                                                        bPVar2 = bPVar10;
                                                        break;
                                                    case 3:
                                                        l11 = l12;
                                                        bP bPVar11 = new bP(new ByteArrayInputStream(W15.f37264W));
                                                        Long l29 = l11;
                                                        String str12 = null;
                                                        while (bPVar11.b()) {
                                                            bP bPVar12 = bPVar11;
                                                            gN W16 = bPVar12.W();
                                                            Integer num8 = num3;
                                                            int i20 = W16.f37265b;
                                                            if (i20 == 1) {
                                                                str12 = W16.W();
                                                            } else if (i20 == 2) {
                                                                l29 = Long.valueOf(W16.b());
                                                            }
                                                            bPVar11 = bPVar12;
                                                            num3 = num8;
                                                        }
                                                        num2 = num3;
                                                        arrayList8.add(new gW3(str12, l29));
                                                        bPVar8 = bPVar9;
                                                        bPVar2 = bPVar10;
                                                        l12 = l11;
                                                        num3 = num2;
                                                        break;
                                                    case 4:
                                                        arrayList10.add(BcE.b(W15.f37264W));
                                                        l11 = l12;
                                                        num2 = num3;
                                                        bPVar8 = bPVar9;
                                                        bPVar2 = bPVar10;
                                                        l12 = l11;
                                                        num3 = num2;
                                                        break;
                                                    case 5:
                                                    default:
                                                        l11 = l12;
                                                        num2 = num3;
                                                        bPVar8 = bPVar9;
                                                        bPVar2 = bPVar10;
                                                        l12 = l11;
                                                        num3 = num2;
                                                        break;
                                                    case 6:
                                                        l27 = Long.valueOf(W15.b());
                                                        bPVar8 = bPVar9;
                                                        bPVar2 = bPVar10;
                                                        break;
                                                    case 7:
                                                        arrayList9.add(W15.W());
                                                        l11 = l12;
                                                        num2 = num3;
                                                        bPVar8 = bPVar9;
                                                        bPVar2 = bPVar10;
                                                        l12 = l11;
                                                        num3 = num2;
                                                        break;
                                                    case 8:
                                                        l28 = Long.valueOf(W15.b());
                                                        bPVar8 = bPVar9;
                                                        bPVar2 = bPVar10;
                                                        break;
                                                }
                                            }
                                            zMr zmr5 = new zMr(l26, str11, arrayList8, arrayList9, arrayList10, l27, l28);
                                            zmr2 = zmr4;
                                            zmr3 = zmr5;
                                        }
                                        zmr2 = zmr4;
                                    }
                                    zmr = zmr2;
                                    bPVar = bPVar2;
                                    l10 = l12;
                                    num = num3;
                                    if (zmr3 != null && l25 != null) {
                                        linkedHashMap2.put(l25, zmr3);
                                    }
                                    linkedHashMap.putAll(linkedHashMap2);
                                    Unit unit = Unit.INSTANCE;
                                    break;
                                }
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                            case 20:
                                l17 = Long.valueOf(W5.b());
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                break;
                            case 22:
                                l18 = Long.valueOf(W5.b());
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                break;
                            case 23:
                                zmr = zmr2;
                                bPVar = bPVar2;
                                l10 = l12;
                                num = num3;
                                bool4 = Boolean.valueOf(xFC.W(W5.f37264W).intValue() != 0);
                                break;
                        }
                        if (l19 == null || zmr != null) {
                            zmr2 = zmr;
                        } else {
                            zmr2 = (zMr) linkedHashMap.get(l19);
                            if (zmr2 != null && (str = zmr2.f38733W) != null) {
                                if (!kotlin.text.p.m1(str, "ibgnd-", false)) {
                                    pair = new Pair(null, null);
                                }
                            }
                        }
                        bPVar2 = bPVar;
                        l12 = l10;
                        num3 = num;
                    }
                    zMr zmr6 = zmr2;
                    l10 = l12;
                    num = num3;
                    MOB mob2 = new MOB(l13, str3, str4, str5, l14, l15, l16, str6, arrayList4, l17, ipd, str7, arrayList5, zmr6 != null ? o.h(zmr6) : null, l18, bool4);
                    Object obj4 = str3;
                    Object obj5 = str4;
                    Object obj6 = str5;
                    Object obj7 = str6;
                    String str13 = oUH.f37807b;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(oUH.f37807b, l13.longValue());
                    if (obj4 != null) {
                        jSONObject.put(oUH.f37805W, obj4);
                    }
                    if (obj5 != null) {
                        jSONObject.put(oUH.f37808f9, obj5);
                    }
                    if (obj6 != null) {
                        jSONObject.put(oUH.sVU, obj6);
                    }
                    jSONObject.put(oUH.gmP, l14.longValue());
                    jSONObject.put(oUH.f37802J, l15.longValue());
                    jSONObject.put(oUH.PqK, l16.longValue());
                    if (obj7 != null) {
                        jSONObject.put(oUH.f37804V, obj7);
                    }
                    JSONArray jSONArray = new JSONArray();
                    int size3 = arrayList4.size();
                    int i21 = 0;
                    while (i21 < size3) {
                        Object obj8 = arrayList4.get(i21);
                        i21++;
                        jSONArray.put((String) obj8);
                    }
                    jSONObject.put(oUH.olU, jSONArray);
                    jSONObject.put(oUH.f37803R, mob2.f35908R.longValue());
                    ipD ipd2 = mob2.DOu;
                    if (ipd2 != null) {
                        jSONObject.put(oUH.DOu, mAt.b(ipd2));
                    }
                    Object obj9 = mob2.IB;
                    if (obj9 != null) {
                        jSONObject.put(oUH.IB, obj9);
                    }
                    JSONArray jSONArray2 = new JSONArray();
                    ArrayList arrayList11 = mob2.Qs;
                    int size4 = arrayList11.size();
                    int i22 = 0;
                    while (i22 < size4) {
                        Object obj10 = arrayList11.get(i22);
                        int i23 = i22 + 1;
                        jo joVar = (jo) obj10;
                        String str14 = xuF.f38651b;
                        JSONObject jSONObject2 = new JSONObject();
                        Object obj11 = joVar.f37503b;
                        if (obj11 != null) {
                            jSONObject2.put(xuF.f38651b, obj11);
                        }
                        uR2 ur22 = joVar.f37502W;
                        if (ur22 != null) {
                            String str15 = xuF.f38650W;
                            String str16 = At8.f35173b;
                            JSONObject jSONObject3 = new JSONObject();
                            arrayList = arrayList11;
                            i10 = size4;
                            jSONObject3.put(At8.f35173b, ur22.f38264b);
                            jSONObject3.put(At8.f35172W, ur22.f38263W);
                            qWe qwe2 = ur22.f38265f9;
                            if (qwe2 != null) {
                                String str17 = At8.f35174f9;
                                String str18 = PDd.f36190b;
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put(PDd.f36190b, qwe2.f37941b.longValue());
                                jSONObject4.put(PDd.f36189W, qwe2.f37940W.longValue());
                                i11 = i23;
                                jSONObject4.put(PDd.f36191f9, qwe2.f37942f9.longValue());
                                JSONArray jSONArray3 = new JSONArray();
                                ArrayList arrayList12 = qwe2.sVU;
                                int size5 = arrayList12.size();
                                int i24 = 0;
                                while (i24 < size5) {
                                    Object obj12 = arrayList12.get(i24);
                                    i24++;
                                    jSONArray3.put(gwv.b((TL1) obj12));
                                    arrayList12 = arrayList12;
                                }
                                jSONObject4.put(PDd.sVU, jSONArray3);
                                jSONObject4.put(PDd.gmP, qwe2.gmP.longValue());
                                JSONArray jSONArray4 = new JSONArray();
                                ArrayList arrayList13 = qwe2.f37939J;
                                int size6 = arrayList13.size();
                                int i25 = 0;
                                while (i25 < size6) {
                                    Object obj13 = arrayList13.get(i25);
                                    i25++;
                                    jSONArray4.put(gwv.b((TL1) obj13));
                                }
                                jSONObject4.put(PDd.f36188J, jSONArray4);
                                jSONObject3.put(str17, jSONObject4);
                            } else {
                                i11 = i23;
                            }
                            jSONObject2.put(str15, jSONObject3);
                        } else {
                            arrayList = arrayList11;
                            i10 = size4;
                            i11 = i23;
                        }
                        jSONArray2.put(jSONObject2);
                        i22 = i11;
                        arrayList11 = arrayList;
                        size4 = i10;
                    }
                    jSONObject.put(oUH.Qs, jSONArray2);
                    if (mob2.f35906E != null) {
                        JSONArray jSONArray5 = new JSONArray();
                        for (zMr zmr7 : mob2.f35906E) {
                            String str19 = o9.f37788b;
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put(o9.f37788b, zmr7.f38734b.longValue());
                            Object obj14 = zmr7.f38733W;
                            if (obj14 != null) {
                                jSONObject5.put(o9.f37787W, obj14);
                            }
                            JSONArray jSONArray6 = new JSONArray();
                            ArrayList arrayList14 = zmr7.f38735f9;
                            int size7 = arrayList14.size();
                            int i26 = 0;
                            while (i26 < size7) {
                                Object obj15 = arrayList14.get(i26);
                                int i27 = i26 + 1;
                                gW3 gw3 = (gW3) obj15;
                                String str20 = Oj3.f36116b;
                                JSONObject jSONObject6 = new JSONObject();
                                String str21 = gw3.f37276b;
                                if (str21 != null) {
                                    jSONObject6.put(Oj3.f36116b, str21);
                                }
                                jSONObject6.put(Oj3.f36115W, gw3.f37275W.longValue());
                                jSONArray6.put(jSONObject6);
                                lrkVar2 = lrkVar2;
                                i26 = i27;
                            }
                            lrk lrkVar3 = lrkVar2;
                            jSONObject5.put(o9.f37789f9, jSONArray6);
                            JSONArray jSONArray7 = new JSONArray();
                            ArrayList arrayList15 = zmr7.sVU;
                            int size8 = arrayList15.size();
                            int i28 = 0;
                            while (i28 < size8) {
                                Object obj16 = arrayList15.get(i28);
                                i28++;
                                jSONArray7.put((String) obj16);
                            }
                            jSONObject5.put(o9.sVU, jSONArray7);
                            JSONArray jSONArray8 = new JSONArray();
                            ArrayList arrayList16 = zmr7.gmP;
                            int size9 = arrayList16.size();
                            int i29 = 0;
                            while (i29 < size9) {
                                Object obj17 = arrayList16.get(i29);
                                i29++;
                                jSONArray8.put(gwv.b((TL1) obj17));
                            }
                            jSONObject5.put(o9.gmP, jSONArray8);
                            jSONObject5.put(o9.f37786J, zmr7.f38732J.longValue());
                            jSONObject5.put(o9.PqK, zmr7.PqK.longValue());
                            jSONArray5.put(jSONObject5);
                            lrkVar2 = lrkVar3;
                        }
                        lrkVar = lrkVar2;
                        jSONObject.put(oUH.f37801E, jSONArray5);
                    } else {
                        lrkVar = lrkVar2;
                    }
                    jSONObject.put(oUH.f37809n9, mob2.f35914n9.longValue());
                    jSONObject.put(oUH.f37806Y, mob2.f35911Y.booleanValue());
                    pair = new Pair(mob2, jSONObject.toString());
                    MOB mob3 = (MOB) pair.f50799a;
                    str2 = (String) pair.f50800b;
                    mob = mob3;
                    bool = null;
                    s9tVar = null;
                }
                lrkVar = lrkVar2;
                MOB mob32 = (MOB) pair.f50799a;
                str2 = (String) pair.f50800b;
                mob = mob32;
                bool = null;
                s9tVar = null;
            }
            arrayList2.add(new huR(c2.getPss(), c2.getRss(), c2.getReason(), c2.getStatus(), c2.getTimestamp(), c2.getDescription(), c2.getProcessName(), bool, str2, mob, s9tVar));
            lrkVar2 = lrkVar;
            l12 = l10;
            num3 = num;
            i14 = 0;
            th4 = null;
        }
        return arrayList2;
    }
}
