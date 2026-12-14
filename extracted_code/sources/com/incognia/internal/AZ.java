package com.incognia.internal;

import A.B;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AZ implements L46 {

    /* renamed from: J, reason: collision with root package name */
    public static final String f35152J = (String) wGk.ss.getValue();
    public static final String PqK = (String) wGk.dA.getValue();

    /* renamed from: V, reason: collision with root package name */
    public static final String f35153V = (String) wGk.rz.getValue();
    public static final String olU = (String) wGk.WP.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final Om f35154W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35155b;

    /* renamed from: f9, reason: collision with root package name */
    public final List f35156f9;
    public final jNy gmP;
    public final long sVU;

    public AZ(String str, Om om, List list, long j10, jNy jny) {
        this.f35155b = str;
        this.f35154W = om;
        this.f35156f9 = list;
        this.sVU = j10;
        this.gmP = jny;
    }

    public final JSONObject b() {
        String str = NWf.f36012b;
        Om om = this.f35154W;
        JSONObject jSONObject = new JSONObject();
        Object obj = om.f36144b;
        if (obj != null) {
            jSONObject.put(NWf.f36012b, obj);
        }
        Object obj2 = om.f36141W;
        if (obj2 != null) {
            jSONObject.put(NWf.f36009W, obj2);
        }
        Object obj3 = om.f36147f9;
        if (obj3 != null) {
            jSONObject.put(NWf.f36015f9, obj3);
        }
        Object obj4 = om.sVU;
        if (obj4 != null) {
            jSONObject.put(NWf.sVU, obj4);
        }
        TL tl = om.gmP;
        if (tl != null) {
            String str2 = NWf.gmP;
            String str3 = em6.f37181b;
            JSONObject jSONObject2 = new JSONObject();
            if (tl.f36459b != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = tl.f36459b.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                jSONObject2.put(em6.f37181b, jSONArray);
            }
            String str4 = tl.f36458W;
            if (str4 != null) {
                jSONObject2.put(em6.f37180W, str4);
            }
            jSONObject.put(str2, jSONObject2);
        }
        VJU vju = om.f36128J;
        if (vju != null) {
            String str5 = NWf.f35996J;
            String str6 = nt.f37764b;
            JSONObject jSONObject3 = new JSONObject();
            Long l10 = vju.f36564b;
            if (l10 != null) {
                jSONObject3.put(nt.f37764b, l10.longValue());
            }
            Long l11 = vju.f36563W;
            if (l11 != null) {
                jSONObject3.put(nt.f37763W, l11.longValue());
            }
            Long l12 = vju.f36565f9;
            if (l12 != null) {
                jSONObject3.put(nt.f37765f9, l12.longValue());
            }
            String str7 = vju.sVU;
            if (str7 != null) {
                jSONObject3.put(nt.sVU, str7);
            }
            jSONObject3.put(nt.gmP, vju.gmP);
            String str8 = vju.f36562J;
            if (str8 != null) {
                jSONObject3.put(nt.f37762J, str8);
            }
            if (vju.PqK != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = vju.PqK.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put((String) it2.next());
                }
                jSONObject3.put(nt.PqK, jSONArray2);
            }
            jSONObject.put(str5, jSONObject3);
        }
        Mh mh2 = om.PqK;
        if (mh2 != null) {
            String str9 = NWf.PqK;
            String str10 = Gc.f35588b;
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(Gc.f35588b, mh2.f35950b);
            jSONObject4.put(Gc.f35587W, mh2.f35949W);
            jSONObject4.put(Gc.f35589f9, mh2.f35951f9);
            jSONObject4.put(Gc.sVU, mh2.sVU);
            jSONObject4.put(Gc.gmP, mh2.gmP);
            jSONObject4.put(Gc.f35584J, mh2.f35946J);
            jSONObject4.put(Gc.PqK, mh2.PqK);
            jSONObject4.put(Gc.f35586V, mh2.f35948V);
            String str11 = mh2.olU;
            if (str11 != null) {
                jSONObject4.put(Gc.olU, str11);
            }
            Integer num = mh2.f35947R;
            if (num != null) {
                jSONObject4.put(Gc.f35585R, num.intValue());
            }
            jSONObject.put(str9, jSONObject4);
        }
        s0 s0Var = om.f36140V;
        if (s0Var != null) {
            String str12 = NWf.f36008V;
            String str13 = Kdw.f35804b;
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(Kdw.f35804b, s0Var.f38043b);
            jSONObject5.put(Kdw.f35803W, s0Var.f38042W);
            jSONObject.put(str12, jSONObject5);
        }
        Object obj5 = om.olU;
        if (obj5 != null) {
            jSONObject.put(NWf.olU, obj5);
        }
        Object obj6 = om.f36137R;
        if (obj6 != null) {
            jSONObject.put(NWf.f36005R, obj6);
        }
        DdD ddD = om.DOu;
        if (ddD != null) {
            String str14 = NWf.DOu;
            String str15 = GV.f35570b;
            JSONObject jSONObject6 = new JSONObject();
            String str16 = ddD.f35333b;
            if (str16 != null) {
                jSONObject6.put(GV.f35570b, str16);
            }
            String str17 = ddD.f35331W;
            if (str17 != null) {
                jSONObject6.put(GV.f35568W, str17);
            }
            String str18 = ddD.f35334f9;
            if (str18 != null) {
                jSONObject6.put(GV.f35571f9, str18);
            }
            String str19 = ddD.sVU;
            if (str19 != null) {
                jSONObject6.put(GV.sVU, str19);
            }
            String str20 = ddD.gmP;
            if (str20 != null) {
                jSONObject6.put(GV.gmP, str20);
            }
            String str21 = ddD.f35326J;
            if (str21 != null) {
                jSONObject6.put(GV.f35563J, str21);
            }
            String str22 = ddD.PqK;
            if (str22 != null) {
                jSONObject6.put(GV.PqK, str22);
            }
            String str23 = ddD.f35330V;
            if (str23 != null) {
                jSONObject6.put(GV.f35567V, str23);
            }
            Integer num2 = ddD.olU;
            if (num2 != null) {
                jSONObject6.put(GV.olU, num2.intValue());
            }
            String str24 = ddD.f35329R;
            if (str24 != null) {
                jSONObject6.put(GV.f35566R, str24);
            }
            String str25 = ddD.DOu;
            if (str25 != null) {
                jSONObject6.put(GV.DOu, str25);
            }
            String str26 = ddD.IB;
            if (str26 != null) {
                jSONObject6.put(GV.IB, str26);
            }
            String str27 = ddD.Qs;
            if (str27 != null) {
                jSONObject6.put(GV.Qs, str27);
            }
            String str28 = ddD.f35325E;
            if (str28 != null) {
                jSONObject6.put(GV.f35562E, str28);
            }
            JSONArray jSONArray3 = new JSONArray();
            Iterator it3 = ddD.f35335n9.iterator();
            while (it3.hasNext()) {
                jSONArray3.put((String) it3.next());
            }
            jSONObject6.put(GV.f35572n9, jSONArray3);
            if (ddD.f35332Y != null) {
                JSONArray jSONArray4 = new JSONArray();
                Iterator it4 = ddD.f35332Y.iterator();
                while (it4.hasNext()) {
                    jSONArray4.put((String) it4.next());
                }
                jSONObject6.put(GV.f35569Y, jSONArray4);
            }
            if (ddD.f35328P != null) {
                JSONArray jSONArray5 = new JSONArray();
                Iterator it5 = ddD.f35328P.iterator();
                while (it5.hasNext()) {
                    jSONArray5.put((String) it5.next());
                }
                jSONObject6.put(GV.f35565P, jSONArray5);
            }
            String str29 = ddD.f35327L;
            if (str29 != null) {
                jSONObject6.put(GV.f35564L, str29);
            }
            jSONObject6.put(GV.FL, ddD.FL);
            String str30 = ddD.ar;
            if (str30 != null) {
                jSONObject6.put(GV.ar, str30);
            }
            String str31 = ddD.a2F;
            if (str31 != null) {
                jSONObject6.put(GV.a2F, str31);
            }
            jSONObject.put(str14, jSONObject6);
        }
        rKz rkz = om.IB;
        if (rkz != null) {
            String str32 = NWf.IB;
            String str33 = F6i.f35434b;
            JSONObject jSONObject7 = new JSONObject();
            String str34 = rkz.f38011b;
            if (str34 != null) {
                jSONObject7.put(F6i.f35434b, str34);
            }
            String str35 = rkz.f38010W;
            if (str35 != null) {
                jSONObject7.put(F6i.f35433W, str35);
            }
            String str36 = rkz.f38012f9;
            if (str36 != null) {
                jSONObject7.put(F6i.f35435f9, str36);
            }
            String str37 = rkz.sVU;
            if (str37 != null) {
                jSONObject7.put(F6i.sVU, str37);
            }
            String str38 = rkz.gmP;
            if (str38 != null) {
                jSONObject7.put(F6i.gmP, str38);
            }
            String str39 = rkz.f38007J;
            if (str39 != null) {
                jSONObject7.put(F6i.f35430J, str39);
            }
            String str40 = rkz.PqK;
            if (str40 != null) {
                jSONObject7.put(F6i.PqK, str40);
            }
            String str41 = rkz.f38009V;
            if (str41 != null) {
                jSONObject7.put(F6i.f35432V, str41);
            }
            String str42 = rkz.olU;
            if (str42 != null) {
                jSONObject7.put(F6i.olU, str42);
            }
            String str43 = rkz.f38008R;
            if (str43 != null) {
                jSONObject7.put(F6i.f35431R, str43);
            }
            String str44 = rkz.DOu;
            if (str44 != null) {
                jSONObject7.put(F6i.DOu, str44);
            }
            jSONObject.put(str32, jSONObject7);
        }
        Object obj7 = om.Qs;
        if (obj7 != null) {
            jSONObject.put(NWf.Qs, obj7);
        }
        Object obj8 = om.f36124E;
        if (obj8 != null) {
            jSONObject.put(NWf.f35992E, obj8);
        }
        ao aoVar = om.f36151n9;
        if (aoVar != null) {
            String str45 = NWf.f36019n9;
            String str46 = H6.f35611b;
            JSONObject jSONObject8 = new JSONObject();
            k7Q k7q = aoVar.f36907b;
            if (k7q != null) {
                jSONObject8.put(H6.f35611b, nO.b(k7q));
            }
            NnB nnB = aoVar.f36906W;
            if (nnB != null) {
                jSONObject8.put(H6.f35610W, bU.b(nnB));
            }
            jSONObject.put(str45, jSONObject8);
        }
        FzF fzF = om.f36142Y;
        if (fzF != null) {
            String str47 = NWf.f36010Y;
            String str48 = Yr.f36804b;
            JSONObject jSONObject9 = new JSONObject();
            k7Q k7q2 = fzF.f35532b;
            if (k7q2 != null) {
                jSONObject9.put(Yr.f36804b, nO.b(k7q2));
            }
            zm zmVar = fzF.f35531W;
            if (zmVar != null) {
                String str49 = Yr.f36803W;
                String str50 = d2b.f37064b;
                JSONObject jSONObject10 = new JSONObject();
                jSONObject10.put(d2b.f37064b, zmVar.f38771b);
                jSONObject10.put(d2b.f37063W, zmVar.f38770W);
                Long l13 = zmVar.f38772f9;
                if (l13 != null) {
                    jSONObject10.put(d2b.f37065f9, l13.longValue());
                }
                jSONObject9.put(str49, jSONObject10);
            }
            jSONObject.put(str47, jSONObject9);
        }
        OH oh2 = om.f36134P;
        if (oh2 != null) {
            String str51 = NWf.f36002P;
            String str52 = tuN.f38223b;
            JSONObject jSONObject11 = new JSONObject();
            k7Q k7q3 = oh2.f36086b;
            if (k7q3 != null) {
                jSONObject11.put(tuN.f38223b, nO.b(k7q3));
            }
            NnB nnB2 = oh2.f36085W;
            if (nnB2 != null) {
                jSONObject11.put(tuN.f38222W, bU.b(nnB2));
            }
            jSONObject.put(str51, jSONObject11);
        }
        EG7 eg7 = om.f36130L;
        if (eg7 != null) {
            jSONObject.put(NWf.f35998L, Xj.b(eg7));
        }
        gQi gqi = om.FL;
        if (gqi != null) {
            jSONObject.put(NWf.FL, lpx.b(gqi));
        }
        OME ome = om.ar;
        if (ome != null) {
            jSONObject.put(NWf.ar, Z6m.b(ome));
        }
        IlU ilU = om.a2F;
        if (ilU != null) {
            jSONObject.put(NWf.a2F, MB.b(ilU));
        }
        Y2r y2r = om.f36126H;
        if (y2r != null) {
            jSONObject.put(NWf.f35994H, bb.b(y2r));
        }
        K0 k02 = om.H02;
        if (k02 != null) {
            jSONObject.put(NWf.H02, v05.b(k02));
        }
        Ip7 ip7 = om.jgi;
        if (ip7 != null) {
            jSONObject.put(NWf.jgi, PYw.b(ip7));
        }
        rx4 rx4Var = om.f36129K;
        if (rx4Var != null) {
            jSONObject.put(NWf.f35997K, qss.b(rx4Var));
        }
        RUd rUd = om.qnE;
        if (rUd != null) {
            jSONObject.put(NWf.qnE, MSd.b(rUd));
        }
        jW jWVar = om.f36154s0;
        if (jWVar != null) {
            jSONObject.put(NWf.f36022s0, GfQ.b(jWVar));
        }
        JBP jbp = om.eeB;
        if (jbp != null) {
            jSONObject.put(NWf.eeB, Ink.b(jbp));
        }
        qfn qfnVar = om.Gw;
        if (qfnVar != null) {
            jSONObject.put(NWf.Gw, o3Y.b(qfnVar));
        }
        int i10 = 0;
        if (om.f36125G != null) {
            JSONArray jSONArray6 = new JSONArray();
            ArrayList arrayList = om.f36125G;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj9 = arrayList.get(i11);
                i11++;
                jSONArray6.put(Rht.b((hW4) obj9));
            }
            jSONObject.put(NWf.f35993G, jSONArray6);
        }
        bXV bxv = om.f36135Pk;
        if (bxv != null) {
            jSONObject.put(NWf.f36003Pk, d2i.b(bxv));
        }
        Long l14 = om.fI;
        if (l14 != null) {
            jSONObject.put(NWf.fI, l14.longValue());
        }
        Long l15 = om.WdK;
        if (l15 != null) {
            jSONObject.put(NWf.WdK, l15.longValue());
        }
        fKN fkn = om.Sn;
        if (fkn != null) {
            jSONObject.put(NWf.Sn, ES.b(fkn));
        }
        xf7 xf7Var = om.jG;
        if (xf7Var != null) {
            jSONObject.put(NWf.jG, Vx.b(xf7Var));
        }
        hCR hcr = om.oI;
        if (hcr != null) {
            jSONObject.put(NWf.oI, LxD.b(hcr));
        }
        if (om.iMc != null) {
            JSONArray jSONArray7 = new JSONArray();
            ArrayList arrayList2 = om.iMc;
            int size2 = arrayList2.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj10 = arrayList2.get(i12);
                i12++;
                jSONArray7.put(pIB.b((zhK) obj10));
            }
            jSONObject.put(NWf.iMc, jSONArray7);
        }
        gh ghVar = om.vZZ;
        if (ghVar != null) {
            jSONObject.put(NWf.vZZ, Xy.b(ghVar));
        }
        uK uKVar = om.f36148i;
        if (uKVar != null) {
            jSONObject.put(NWf.f36016i, mTX.b(uKVar));
        }
        D d7 = om.eHc;
        if (d7 != null) {
            jSONObject.put(NWf.eHc, X4G.b(d7));
        }
        SO so = om.f36138S;
        if (so != null) {
            String str53 = NWf.f36006S;
            String str54 = u24.f38235b;
            JSONObject jSONObject12 = new JSONObject();
            Long l16 = so.f36389b;
            if (l16 != null) {
                jSONObject12.put(u24.f38235b, l16.longValue());
            }
            Long l17 = so.f36388W;
            if (l17 != null) {
                jSONObject12.put(u24.f38234W, l17.longValue());
            }
            jSONObject.put(str53, jSONObject12);
        }
        Kq kq = om.mn;
        if (kq != null) {
            jSONObject.put(NWf.mn, AlL.b(kq));
        }
        fKw fkw = om.f36139Uj;
        if (fkw != null) {
            jSONObject.put(NWf.f36007Uj, TBu.b(fkw));
        }
        XOD xod = om.VL;
        if (xod != null) {
            jSONObject.put(NWf.VL, hc6.b(xod));
        }
        Object obj11 = om.wcf;
        if (obj11 != null) {
            jSONObject.put(NWf.wcf, obj11);
        }
        Object obj12 = om.f36131M;
        if (obj12 != null) {
            jSONObject.put(NWf.f35999M, obj12);
        }
        LA0 la0 = om.f36152r;
        if (la0 != null) {
            jSONObject.put(NWf.f36020r, Opd.b(la0));
        }
        XOw xOw = om.s1O;
        if (xOw != null) {
            jSONObject.put(NWf.s1O, hf.b(xOw));
        }
        HLa hLa = om.Lu;
        if (hLa != null) {
            jSONObject.put(NWf.Lu, ALD.b(hLa));
        }
        if (om.f36127H8 != null) {
            JSONArray jSONArray8 = new JSONArray();
            ArrayList arrayList3 = om.f36127H8;
            int size3 = arrayList3.size();
            int i13 = 0;
            while (i13 < size3) {
                Object obj13 = arrayList3.get(i13);
                i13++;
                jSONArray8.put(ff0.b((pBF) obj13));
            }
            jSONObject.put(NWf.f35995H8, jSONArray8);
        }
        Object obj14 = om.n4S;
        if (obj14 != null) {
            jSONObject.put(NWf.n4S, obj14);
        }
        hvw hvwVar = om.CM5;
        if (hvwVar != null) {
            jSONObject.put(NWf.CM5, Pej.b(hvwVar));
        }
        Zyk zyk = om.f36136Q;
        if (zyk != null) {
            jSONObject.put(NWf.f36004Q, Qvm.b(zyk));
        }
        Object obj15 = om.Mo1;
        if (obj15 != null) {
            jSONObject.put(NWf.Mo1, obj15);
        }
        Boolean bool = om.nK;
        if (bool != null) {
            jSONObject.put(NWf.nK, bool.booleanValue());
        }
        py pyVar = om.AL;
        if (pyVar != null) {
            jSONObject.put(NWf.AL, Gmd.b(pyVar));
        }
        Ye8 ye8 = om.OyQ;
        if (ye8 != null) {
            jSONObject.put(NWf.OyQ, u2L.b(ye8));
        }
        oVD ovd = om.f36159z;
        if (ovd != null) {
            jSONObject.put(NWf.f36027z, Unn.b(ovd));
        }
        p8 p8Var = om.f36123C;
        if (p8Var != null) {
            jSONObject.put(NWf.f35991C, l8M.b(p8Var));
        }
        Boolean bool2 = om.OJ;
        if (bool2 != null) {
            jSONObject.put(NWf.OJ, bool2.booleanValue());
        }
        mqI mqi = om.TF1;
        if (mqi != null) {
            jSONObject.put(NWf.TF1, WsE.b(mqi));
        }
        FCF fcf = om.f36150mi;
        if (fcf != null) {
            jSONObject.put(NWf.f36018mi, uXH.b(fcf));
        }
        if (om.b8 != null) {
            JSONArray jSONArray9 = new JSONArray();
            Iterator it6 = om.b8.iterator();
            while (it6.hasNext()) {
                jSONArray9.put(uNM.b((MM) it6.next()));
            }
            jSONObject.put(NWf.b8, jSONArray9);
        }
        N6W n6w = om.nT;
        if (n6w != null) {
            jSONObject.put(NWf.nT, MXa.b(n6w));
        }
        vY vYVar = om.hod;
        if (vYVar != null) {
            jSONObject.put(NWf.hod, Fmy.b(vYVar));
        }
        Boolean bool3 = om.f36132Ni;
        if (bool3 != null) {
            jSONObject.put(NWf.f36000Ni, bool3.booleanValue());
        }
        Object obj16 = om.f36143Y3;
        if (obj16 != null) {
            jSONObject.put(NWf.f36011Y3, obj16);
        }
        Object obj17 = om.iM;
        if (obj17 != null) {
            jSONObject.put(NWf.iM, obj17);
        }
        Boolean bool4 = om.f36157xg;
        if (bool4 != null) {
            jSONObject.put(NWf.f36025xg, bool4.booleanValue());
        }
        Object obj18 = om.Wdw;
        if (obj18 != null) {
            jSONObject.put(NWf.Wdw, obj18);
        }
        Object obj19 = om.jQN;
        if (obj19 != null) {
            jSONObject.put(NWf.jQN, obj19);
        }
        Object obj20 = om.UhN;
        if (obj20 != null) {
            jSONObject.put(NWf.UhN, obj20);
        }
        if (om.zX != null) {
            JSONArray jSONArray10 = new JSONArray();
            ArrayList arrayList4 = om.zX;
            int size4 = arrayList4.size();
            int i14 = 0;
            while (i14 < size4) {
                Object obj21 = arrayList4.get(i14);
                i14++;
                jSONArray10.put((String) obj21);
            }
            jSONObject.put(NWf.zX, jSONArray10);
        }
        if (om.f36133O != null) {
            JSONArray jSONArray11 = new JSONArray();
            ArrayList arrayList5 = om.f36133O;
            int size5 = arrayList5.size();
            int i15 = 0;
            while (i15 < size5) {
                Object obj22 = arrayList5.get(i15);
                i15++;
                jSONArray11.put((String) obj22);
            }
            jSONObject.put(NWf.f36001O, jSONArray11);
        }
        if (om.f36158y != null) {
            JSONArray jSONArray12 = new JSONArray();
            ArrayList arrayList6 = om.f36158y;
            int size6 = arrayList6.size();
            int i16 = 0;
            while (i16 < size6) {
                Object obj23 = arrayList6.get(i16);
                i16++;
                jSONArray12.put((String) obj23);
            }
            jSONObject.put(NWf.f36026y, jSONArray12);
        }
        if (om.pTL != null) {
            JSONArray jSONArray13 = new JSONArray();
            ArrayList arrayList7 = om.pTL;
            int size7 = arrayList7.size();
            int i17 = 0;
            while (i17 < size7) {
                Object obj24 = arrayList7.get(i17);
                i17++;
                jSONArray13.put((String) obj24);
            }
            jSONObject.put(NWf.pTL, jSONArray13);
        }
        Object obj25 = om.PRS;
        if (obj25 != null) {
            jSONObject.put(NWf.PRS, obj25);
        }
        Integer num3 = om.GT;
        if (num3 != null) {
            jSONObject.put(NWf.GT, num3.intValue());
        }
        Object obj26 = om.k8u;
        if (obj26 != null) {
            jSONObject.put(NWf.k8u, obj26);
        }
        ORV orv = om.oRC;
        if (orv != null) {
            jSONObject.put(NWf.oRC, AMm.b(orv));
        }
        if (om.f36153s != null) {
            JSONArray jSONArray14 = new JSONArray();
            Iterator it7 = om.f36153s.iterator();
            while (it7.hasNext()) {
                jSONArray14.put(byU.b((zVT) it7.next()));
            }
            jSONObject.put(NWf.f36021s, jSONArray14);
        }
        P6 p62 = om.YaL;
        if (p62 != null) {
            String str55 = NWf.YaL;
            String str56 = GbW.f35582b;
            JSONObject jSONObject13 = new JSONObject();
            JSONObject jSONObject14 = new JSONObject();
            for (Map.Entry entry : p62.f36182b.entrySet()) {
                jSONObject14.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            jSONObject13.put(GbW.f35582b, jSONObject14);
            jSONObject.put(str55, jSONObject13);
        }
        if (om.Btp != null) {
            JSONArray jSONArray15 = new JSONArray();
            Iterator it8 = om.Btp.iterator();
            while (it8.hasNext()) {
                jSONArray15.put((String) it8.next());
            }
            jSONObject.put(NWf.Btp, jSONArray15);
        }
        GW gw = om.f36146el;
        if (gw != null) {
            jSONObject.put(NWf.f36014el, yOi.b(gw));
        }
        G4 g42 = om.j43;
        if (g42 != null) {
            jSONObject.put(NWf.j43, yq.b(g42));
        }
        Integer num4 = om.JE;
        if (num4 != null) {
            jSONObject.put(NWf.JE, num4.intValue());
        }
        if (om.f36145d != null) {
            JSONArray jSONArray16 = new JSONArray();
            for (sh shVar : om.f36145d) {
                String str57 = wJ.f38567b;
                JSONObject jSONObject15 = new JSONObject();
                jSONObject15.put(wJ.f38567b, shVar.f38105b);
                jSONObject15.put(wJ.f38566W, shVar.f38104W);
                String str58 = shVar.f38106f9;
                if (str58 != null) {
                    jSONObject15.put(wJ.f38568f9, str58);
                }
                jSONArray16.put(jSONObject15);
            }
            jSONObject.put(NWf.f36013d, jSONArray16);
        }
        if (om.f36155w != null) {
            JSONObject jSONObject16 = new JSONObject();
            for (Map.Entry entry2 : om.f36155w.entrySet()) {
                jSONObject16.put((String) entry2.getKey(), entry2.getValue());
            }
            jSONObject.put(NWf.f36023w, jSONObject16);
        }
        if (om.nMp != null) {
            JSONArray jSONArray17 = new JSONArray();
            Iterator it9 = om.nMp.iterator();
            while (it9.hasNext()) {
                jSONArray17.put((String) it9.next());
            }
            jSONObject.put(NWf.nMp, jSONArray17);
        }
        N8 n82 = om.i2a;
        if (n82 != null) {
            jSONObject.put(NWf.i2a, q.b(n82));
        }
        Boolean bool5 = om.kTC;
        if (bool5 != null) {
            jSONObject.put(NWf.kTC, bool5.booleanValue());
        }
        Object obj27 = om.grA;
        if (obj27 != null) {
            jSONObject.put(NWf.grA, obj27);
        }
        Integer num5 = om.rkR;
        if (num5 != null) {
            jSONObject.put(NWf.rkR, num5.intValue());
        }
        Object obj28 = om.f36156x;
        if (obj28 != null) {
            jSONObject.put(NWf.f36024x, obj28);
        }
        Object obj29 = om.P7;
        if (obj29 != null) {
            jSONObject.put(NWf.P7, obj29);
        }
        Object obj30 = om.As;
        if (obj30 != null) {
            jSONObject.put(NWf.As, obj30);
        }
        Boolean bool6 = om.gG;
        if (bool6 != null) {
            jSONObject.put(NWf.gG, bool6.booleanValue());
        }
        if (om.sA != null) {
            JSONArray jSONArray18 = new JSONArray();
            Iterator it10 = om.sA.iterator();
            while (it10.hasNext()) {
                jSONArray18.put(asQ.b((Z1e) it10.next()));
            }
            jSONObject.put(NWf.sA, jSONArray18);
        }
        if (om.Hz != null) {
            JSONArray jSONArray19 = new JSONArray();
            Iterator it11 = om.Hz.iterator();
            while (it11.hasNext()) {
                jSONArray19.put(jKj.b((Ve) it11.next()));
            }
            jSONObject.put(NWf.Hz, jSONArray19);
        }
        Object obj31 = om.u;
        if (obj31 != null) {
            jSONObject.put(NWf.u, obj31);
        }
        if (om.lCi != null) {
            JSONArray jSONArray20 = new JSONArray();
            Iterator it12 = om.lCi.iterator();
            while (it12.hasNext()) {
                jSONArray20.put(Yyr.b((s8) it12.next()));
            }
            jSONObject.put(NWf.lCi, jSONArray20);
        }
        if (om.f36149k != null) {
            JSONArray jSONArray21 = new JSONArray();
            ArrayList arrayList8 = om.f36149k;
            int size8 = arrayList8.size();
            while (i10 < size8) {
                Object obj32 = arrayList8.get(i10);
                i10++;
                c7p c7pVar = (c7p) obj32;
                String str59 = M9r.f35892b;
                JSONObject jSONObject17 = new JSONObject();
                jSONObject17.put(M9r.f35892b, c7pVar.f37018b);
                jSONObject17.put(M9r.f35891W, c7pVar.f37017W);
                jSONArray21.put(jSONObject17);
            }
            jSONObject.put(NWf.f36017k, jSONArray21);
        }
        Object obj33 = om.bCl;
        if (obj33 != null) {
            jSONObject.put(NWf.bCl, obj33);
        }
        if (jSONObject.length() <= 0) {
            return null;
        }
        jSONObject.put(f35152J, this.f35155b);
        String str60 = PqK;
        List list = this.f35156f9;
        Ej ej2 = Ej.f35411b;
        JSONArray jSONArray22 = new JSONArray();
        Iterator it13 = list.iterator();
        while (it13.hasNext()) {
            jSONArray22.put(ej2.invoke(it13.next()));
        }
        jSONObject.put(str60, jSONArray22);
        jSONObject.put(f35153V, this.sVU);
        String str61 = olU;
        String str62 = pdK.f37875b;
        jNy jny = this.gmP;
        JSONObject jSONObject18 = new JSONObject();
        jSONObject18.put(pdK.f37875b, jny.f37473b);
        jSONObject18.put(pdK.f37874W, jny.f37472W);
        Object obj34 = jny.f37474f9;
        if (obj34 != null) {
            jSONObject18.put(pdK.f37876f9, obj34);
        }
        Long l18 = jny.sVU;
        if (l18 != null) {
            jSONObject18.put(pdK.sVU, l18.longValue());
        }
        Long l19 = jny.gmP;
        if (l19 != null) {
            jSONObject18.put(pdK.gmP, l19.longValue());
        }
        if (jny.f37471J != null) {
            JSONArray jSONArray23 = new JSONArray();
            for (C3K c3k : jny.f37471J) {
                String str63 = uVa.f38272b;
                JSONObject jSONObject19 = new JSONObject();
                jSONObject19.put(uVa.f38272b, c3k.f35222b);
                Long l20 = c3k.f35221W;
                if (l20 != null) {
                    jSONObject19.put(uVa.f38271W, l20.longValue());
                }
                Long l21 = c3k.f35223f9;
                if (l21 != null) {
                    jSONObject19.put(uVa.f38273f9, l21.longValue());
                }
                Long l22 = c3k.sVU;
                if (l22 != null) {
                    jSONObject19.put(uVa.sVU, l22.longValue());
                }
                jSONArray23.put(jSONObject19);
            }
            jSONObject18.put(pdK.f37873J, jSONArray23);
        }
        jSONObject.put(str61, jSONObject18);
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AZ)) {
            return false;
        }
        AZ az = (AZ) obj;
        return Intrinsics.areEqual(this.f35155b, az.f35155b) && Intrinsics.areEqual(this.f35154W, az.f35154W) && Intrinsics.areEqual(this.f35156f9, az.f35156f9) && this.sVU == az.sVU && Intrinsics.areEqual(this.gmP, az.gmP);
    }

    public final int hashCode() {
        return this.gmP.hashCode() + lci.b(this.sVU, B.g((this.f35154W.hashCode() + (this.f35155b.hashCode() * 31)) * 31, 31, this.f35156f9), 31);
    }
}
