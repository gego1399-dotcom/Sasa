package com.incognia.internal;

import dg.C2972c;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class NA extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jp f35977b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NA(jp jpVar) {
        super(1);
        this.f35977b = jpVar;
    }

    public static final void b(jp jpVar, AZ az) {
        ArrayList arrayList;
        String str;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList2;
        String str5;
        Long l10;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        String str6;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        zhK zhk;
        zhK zhk2;
        zhK zhk3;
        zhK zhk4;
        BGx bGx;
        BGx bGx2;
        BGx bGx3;
        BGx bGx4;
        BGx bGx5;
        BGx bGx6;
        BGx bGx7;
        if (jpVar.gmP.b()) {
            h3 h3Var = jpVar.f37511f9;
            Om om = az.f35154W;
            Integer num = om.f36135Pk != null ? 70901 : null;
            bXV bxv = om.f36135Pk;
            String str7 = bxv != null ? bxv.f36981b : null;
            String str8 = bxv != null ? bxv.f36980W : null;
            OME ome = om.ar;
            String str9 = ome != null ? ome.f36092f9 : null;
            String str10 = ome != null ? ome.sVU : null;
            String str11 = ome != null ? ome.f36091b : null;
            String str12 = ome != null ? ome.f36090W : null;
            D d7 = om.eHc;
            String str13 = d7 != null ? d7.f35293J : null;
            String str14 = d7 != null ? d7.sVU : null;
            String str15 = d7 != null ? d7.gmP : null;
            Long valueOf = d7 != null ? Long.valueOf(d7.f35296b) : null;
            D d8 = om.eHc;
            Long valueOf2 = d8 != null ? Long.valueOf(d8.f35295W) : null;
            D d10 = om.eHc;
            Long valueOf3 = d10 != null ? Long.valueOf(d10.f35297f9) : null;
            gQi gqi = om.FL;
            Boolean valueOf4 = gqi != null ? Boolean.valueOf(gqi.f37271b) : null;
            gQi gqi2 = om.FL;
            Boolean valueOf5 = gqi2 != null ? Boolean.valueOf(gqi2.f37270W) : null;
            fKw fkw = om.f36139Uj;
            String str16 = fkw != null ? fkw.f37201b : null;
            DdD ddD = om.DOu;
            String str17 = ddD != null ? ddD.sVU : null;
            String str18 = ddD != null ? ddD.f35326J : null;
            String str19 = ddD != null ? ddD.f35329R : null;
            String str20 = ddD != null ? ddD.f35333b : null;
            String str21 = ddD != null ? ddD.f35331W : null;
            String str22 = ddD != null ? ddD.f35334f9 : null;
            String str23 = ddD != null ? ddD.gmP : null;
            List list = ddD != null ? ddD.f35335n9 : null;
            String str24 = ddD != null ? ddD.f35327L : null;
            Mh mh2 = om.PqK;
            Boolean valueOf6 = mh2 != null ? Boolean.valueOf(mh2.f35949W) : null;
            Mh mh3 = om.PqK;
            Integer valueOf7 = mh3 != null ? Integer.valueOf(mh3.gmP) : null;
            Mh mh4 = om.PqK;
            Integer valueOf8 = mh4 != null ? Integer.valueOf(mh4.f35946J) : null;
            Mh mh5 = om.PqK;
            Integer valueOf9 = mh5 != null ? Integer.valueOf(mh5.f35948V) : null;
            Mh mh6 = om.PqK;
            Double valueOf10 = mh6 != null ? Double.valueOf(mh6.PqK) : null;
            JBP jbp = om.eeB;
            Boolean bool = jbp != null ? jbp.f35723W : null;
            jW jWVar = om.f36154s0;
            Double valueOf11 = (jWVar == null || (bGx7 = jWVar.f37485b) == null) ? null : Double.valueOf(bGx7.f35197b);
            jW jWVar2 = om.f36154s0;
            Double valueOf12 = (jWVar2 == null || (bGx6 = jWVar2.f37485b) == null) ? null : Double.valueOf(bGx6.f35196W);
            jW jWVar3 = om.f36154s0;
            Float valueOf13 = (jWVar3 == null || (bGx5 = jWVar3.f37485b) == null) ? null : Float.valueOf(bGx5.f35198f9);
            jW jWVar4 = om.f36154s0;
            String str25 = (jWVar4 == null || (bGx4 = jWVar4.f37485b) == null) ? null : bGx4.IB;
            Long valueOf14 = (jWVar4 == null || (bGx3 = jWVar4.f37485b) == null) ? null : Long.valueOf(bGx3.sVU);
            jW jWVar5 = om.f36154s0;
            Boolean valueOf15 = (jWVar5 == null || (bGx2 = jWVar5.f37485b) == null) ? null : Boolean.valueOf(bGx2.gmP);
            jW jWVar6 = om.f36154s0;
            Boolean bool2 = (jWVar6 == null || (bGx = jWVar6.f37485b) == null) ? null : bGx.Qs;
            String str26 = om.Mo1;
            ArrayList arrayList9 = om.iMc;
            Long valueOf16 = (arrayList9 == null || (zhk4 = (zhK) CollectionsKt.L(arrayList9)) == null) ? null : Long.valueOf(zhk4.gmP);
            ArrayList arrayList10 = om.iMc;
            Integer valueOf17 = (arrayList10 == null || (zhk3 = (zhK) CollectionsKt.L(arrayList10)) == null) ? null : Integer.valueOf(zhk3.f38763W);
            ArrayList arrayList11 = om.iMc;
            String str27 = (arrayList11 == null || (zhk2 = (zhK) CollectionsKt.L(arrayList11)) == null) ? null : zhk2.f38762J;
            ArrayList arrayList12 = om.iMc;
            String str28 = (arrayList12 == null || (zhk = (zhK) CollectionsKt.L(arrayList12)) == null) ? null : zhk.PqK;
            Boolean bool3 = om.OJ;
            String str29 = om.Wdw;
            Ip7 ip7 = om.jgi;
            ArrayList arrayList13 = ip7 != null ? ip7.f35710W : null;
            XOD xod = om.VL;
            List list2 = xod != null ? xod.PqK : null;
            List list3 = xod != null ? xod.f36710J : null;
            Zyk zyk = om.f36136Q;
            ArrayList arrayList14 = zyk != null ? zyk.f36870b : null;
            ArrayList arrayList15 = om.zX;
            py pyVar = om.AL;
            ArrayList arrayList16 = pyVar != null ? pyVar.f37903b : null;
            String str30 = om.f36141W;
            ArrayList arrayList17 = om.f36149k;
            Long valueOf18 = Long.valueOf(az.gmP.f37473b);
            String str31 = az.f35155b;
            Long valueOf19 = Long.valueOf(az.sVU);
            XOD xod2 = az.f35154W.VL;
            ArrayList arrayList18 = xod2 != null ? xod2.f36714b : null;
            if (arrayList18 != null) {
                ArrayList arrayList19 = new ArrayList();
                int size = arrayList18.size();
                arrayList = arrayList15;
                int i10 = 0;
                while (i10 < size) {
                    int i11 = size;
                    Object obj = arrayList18.get(i10);
                    int i12 = i10 + 1;
                    String str32 = (String) obj;
                    String str33 = str26;
                    jCW jcw = h3Var.f37311W;
                    String str34 = str7;
                    S0A s0a = jcw.f37463b;
                    String str35 = str13;
                    String str36 = jCW.f37459W;
                    String str37 = str30;
                    ArrayList arrayList20 = jCW.f37452E;
                    LinkedHashSet J02 = CollectionsKt.J0(s0a.b(str36, arrayList20));
                    String str38 = str14;
                    if (((JSONObject) jcw.f37463b.f36368b.get()).optBoolean(jCW.f37461f9, true)) {
                        J02.addAll(arrayList20);
                    }
                    if (J02.contains(str32)) {
                        arrayList19.add(obj);
                    }
                    size = i11;
                    i10 = i12;
                    str26 = str33;
                    str7 = str34;
                    str13 = str35;
                    str30 = str37;
                    str14 = str38;
                }
                String str39 = str26;
                str = str7;
                str2 = str13;
                str3 = str30;
                str4 = str14;
                ArrayList arrayList21 = new ArrayList();
                int size2 = arrayList18.size();
                int i13 = 0;
                while (i13 < size2) {
                    Object obj2 = arrayList18.get(i13);
                    int i14 = i13 + 1;
                    String str40 = (String) obj2;
                    jCW jcw2 = h3Var.f37311W;
                    S0A s0a2 = jcw2.f37463b;
                    ArrayList arrayList22 = arrayList19;
                    String str41 = jCW.sVU;
                    int i15 = size2;
                    ArrayList arrayList23 = jCW.f37462n9;
                    LinkedHashSet J03 = CollectionsKt.J0(s0a2.b(str41, arrayList23));
                    if (((JSONObject) jcw2.f37463b.f36368b.get()).optBoolean(jCW.gmP, false)) {
                        J03.addAll(arrayList23);
                    }
                    if (J03.contains(str40)) {
                        arrayList21.add(obj2);
                    }
                    arrayList19 = arrayList22;
                    size2 = i15;
                    i13 = i14;
                }
                ArrayList arrayList24 = arrayList19;
                ArrayList arrayList25 = new ArrayList();
                int size3 = arrayList18.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj3 = arrayList18.get(i16);
                    int i17 = i16 + 1;
                    String str42 = (String) obj3;
                    jCW jcw3 = h3Var.f37311W;
                    S0A s0a3 = jcw3.f37463b;
                    ArrayList arrayList26 = arrayList21;
                    String str43 = jCW.f37454J;
                    int i18 = size3;
                    ArrayList arrayList27 = jCW.f37460Y;
                    LinkedHashSet J04 = CollectionsKt.J0(s0a3.b(str43, arrayList27));
                    if (((JSONObject) jcw3.f37463b.f36368b.get()).optBoolean(jCW.PqK, false)) {
                        J04.addAll(arrayList27);
                    }
                    if (J04.contains(str42)) {
                        arrayList25.add(obj3);
                    }
                    arrayList21 = arrayList26;
                    size3 = i18;
                    i16 = i17;
                }
                ArrayList arrayList28 = arrayList21;
                arrayList6 = new ArrayList();
                int size4 = arrayList18.size();
                int i19 = 0;
                while (i19 < size4) {
                    Object obj4 = arrayList18.get(i19);
                    i19++;
                    String str44 = (String) obj4;
                    jCW jcw4 = h3Var.f37311W;
                    S0A s0a4 = jcw4.f37463b;
                    ArrayList arrayList29 = arrayList25;
                    String str45 = jCW.f37457R;
                    ArrayList arrayList30 = arrayList18;
                    ArrayList arrayList31 = jCW.f37455L;
                    LinkedHashSet J05 = CollectionsKt.J0(s0a4.b(str45, arrayList31));
                    int i20 = size4;
                    if (((JSONObject) jcw4.f37463b.f36368b.get()).optBoolean(jCW.DOu, false)) {
                        J05.addAll(arrayList31);
                    }
                    if (J05.contains(str44)) {
                        arrayList6.add(obj4);
                    }
                    arrayList25 = arrayList29;
                    arrayList18 = arrayList30;
                    size4 = i20;
                }
                ArrayList arrayList32 = arrayList25;
                arrayList2 = arrayList17;
                str5 = str31;
                l10 = valueOf19;
                str6 = str29;
                arrayList3 = arrayList24;
                str26 = str39;
                arrayList4 = arrayList32;
                arrayList5 = arrayList28;
            } else {
                arrayList = arrayList15;
                str = str7;
                str2 = str13;
                str3 = str30;
                str4 = str14;
                arrayList2 = arrayList17;
                str5 = str31;
                l10 = valueOf19;
                arrayList3 = null;
                arrayList4 = null;
                arrayList5 = null;
                str6 = str29;
                arrayList6 = null;
            }
            Ip7 ip72 = az.f35154W.jgi;
            ArrayList arrayList33 = ip72 != null ? ip72.f35711b : null;
            if (arrayList33 != null) {
                ArrayList arrayList34 = new ArrayList();
                int size5 = arrayList33.size();
                int i21 = 0;
                while (i21 < size5) {
                    Object obj5 = arrayList33.get(i21);
                    i21++;
                    if (h3Var.f37312b.W().contains((String) obj5)) {
                        arrayList34.add(obj5);
                    }
                }
                ArrayList arrayList35 = new ArrayList();
                int size6 = arrayList33.size();
                int i22 = 0;
                while (i22 < size6) {
                    Object obj6 = arrayList33.get(i22);
                    i22++;
                    ArrayList arrayList36 = arrayList33;
                    if (h3Var.f37312b.b().contains((String) obj6)) {
                        arrayList35.add(obj6);
                    }
                    arrayList33 = arrayList36;
                }
                arrayList8 = arrayList34;
                arrayList7 = arrayList35;
            } else {
                arrayList7 = null;
                arrayList8 = null;
            }
            Long valueOf20 = Long.valueOf(System.currentTimeMillis());
            String id2 = TimeZone.getDefault().getID();
            kT kTVar = QHn.f36287f9;
            String str46 = jp.f37504E;
            Long sVU = kTVar.sVU(str46);
            jpVar.f37508V = new syj(str26, str, str2, str3, str4, valueOf, str15, valueOf6, valueOf7, valueOf8, valueOf10, valueOf9, str20, str21, str22, str23, str24, arrayList2, str5, l10, valueOf18, valueOf5, valueOf4, str17, str6, arrayList7, arrayList4, valueOf3, valueOf13, valueOf11, valueOf12, valueOf15, bool2, str25, valueOf14, str18, bool, str8, str16, kTVar.sVU(jp.f37505n9), valueOf2, str11, str12, valueOf17, str27, str28, valueOf16, str9, str10, arrayList13, str19, arrayList8, arrayList5, arrayList3, num, list, list2, list3, arrayList14, arrayList, arrayList16, arrayList6, id2, Long.valueOf(sVU != null ? sVU.longValue() : 0L), valueOf20, bool3);
            Long sVU2 = kTVar.sVU(str46);
            kTVar.b(str46, Long.valueOf((sVU2 != null ? sVU2.longValue() : 0L) + 1));
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((AZ) obj);
        return Unit.INSTANCE;
    }

    public final void b(AZ az) {
        jp jpVar = this.f35977b;
        njO.b(jpVar, new C2972c(5, jpVar, az));
    }
}
