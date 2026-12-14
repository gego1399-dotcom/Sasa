package com.incognia.internal;

import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class vM {
    public static final String sVU = (String) wGk.hQ.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final KE f38338W;

    /* renamed from: b, reason: collision with root package name */
    public final S0A f38339b;

    /* renamed from: f9, reason: collision with root package name */
    public final gSi f38340f9;

    public vM(S0A s0a, KE ke, gSi gsi) {
        this.f38339b = s0a;
        this.f38338W = ke;
        this.f38340f9 = gsi;
    }

    public final Cs5 b(syj syjVar) {
        S0A s0a = this.f38339b;
        int optInt = ((JSONObject) s0a.f36368b.get()).optInt(sVU, JosStatusCodes.RTN_CODE_COMMON_ERROR);
        JSONObject jSONObject = (JSONObject) this.f38340f9.invoke(syjVar);
        int length = jSONObject.toString().length();
        if (length <= optInt) {
            return new Cs5(jSONObject, Bae.f35207W, length, null);
        }
        KE ke = this.f38338W;
        String b7 = ke.b(syjVar.f38134b);
        String W5 = KE.W(syjVar.f38132W);
        String b8 = ke.b(syjVar.f38135f9);
        String W10 = KE.W(syjVar.sVU);
        String b10 = ke.b(syjVar.gmP);
        Long l10 = syjVar.f38120J;
        String b11 = ke.b(syjVar.PqK);
        Boolean bool = syjVar.f38131V;
        Integer num = syjVar.olU;
        Integer num2 = syjVar.f38128R;
        Double d7 = syjVar.DOu;
        Integer num3 = syjVar.IB;
        String b12 = ke.b(syjVar.Qs);
        String b13 = ke.b(syjVar.f38116E);
        String b14 = ke.b(syjVar.f38138n9);
        String b15 = ke.b(syjVar.f38133Y);
        String b16 = ke.b(syjVar.f38125P);
        String W11 = KE.W(syjVar.FL);
        Long l11 = syjVar.ar;
        Long l12 = syjVar.a2F;
        Boolean bool2 = syjVar.f38118H;
        Boolean bool3 = syjVar.H02;
        String b17 = ke.b(syjVar.jgi);
        String b18 = ke.b(syjVar.f38121K);
        List b19 = ke.b(syjVar.qnE, Ol.olU);
        List b20 = ke.b(syjVar.f38140s0, jCW.f37460Y);
        Long l13 = syjVar.eeB;
        Float f6 = syjVar.Gw;
        Double d8 = syjVar.f38117G;
        Double d10 = syjVar.f38126Pk;
        Boolean bool4 = syjVar.fI;
        Boolean bool5 = syjVar.WdK;
        String b21 = ke.b(syjVar.Sn);
        Long l14 = syjVar.jG;
        String b22 = ke.b(syjVar.oI);
        Boolean bool6 = syjVar.iMc;
        String W12 = KE.W(syjVar.vZZ);
        String b23 = ke.b(syjVar.f38136i);
        Long l15 = syjVar.eHc;
        Long l16 = syjVar.f38129S;
        String b24 = ke.b(syjVar.mn);
        String b25 = ke.b(syjVar.f38130Uj);
        Integer num4 = syjVar.VL;
        String b26 = ke.b(syjVar.wcf);
        String b27 = ke.b(syjVar.f38123M);
        Long l17 = syjVar.f38139r;
        String b28 = ke.b(syjVar.s1O);
        String b29 = ke.b(syjVar.Lu);
        List b30 = ke.b(syjVar.f38119H8, CollectionsKt.emptyList());
        String b31 = ke.b(syjVar.n4S);
        List b32 = ke.b(syjVar.CM5, Ol.f36119V);
        List b33 = ke.b(syjVar.f38127Q, jCW.f37462n9);
        List b34 = ke.b(syjVar.Mo1, jCW.f37452E);
        Integer num5 = syjVar.nK;
        List b35 = ke.b(syjVar.AL, CollectionsKt.emptyList());
        List b36 = ke.b(syjVar.OyQ, CollectionsKt.emptyList());
        List b37 = ke.b(syjVar.f38141z, CollectionsKt.emptyList());
        List b38 = ke.b(syjVar.f38115C, CollectionsKt.h0(EGE.f35386E, EGE.f35395n9));
        List b39 = ke.b(syjVar.OJ, EGE.FL);
        List b40 = ke.b(syjVar.TF1, Qfa.f36304J);
        List b41 = ke.b(syjVar.f38137mi, jCW.f37455L);
        String b42 = ke.b(syjVar.b8);
        Long l18 = syjVar.nT;
        Long l19 = syjVar.hod;
        JSONObject jSONObject2 = (JSONObject) this.f38340f9.invoke(new syj(b7, W5, b8, W10, b10, l10, b11, bool, num, num2, d7, num3, b12, b13, b14, b15, b16, W11, l11, l12, bool2, bool3, b17, b18, b19, b20, l13, f6, d8, d10, bool4, bool5, b21, l14, b22, bool6, W12, b23, l15, l16, b24, b25, num4, b26, b27, l17, b28, b29, b30, b31, b32, b33, b34, num5, b35, b36, b37, b38, b39, b40, b41, b42, l18, l19, syjVar.f38124Ni, 131072, 0, 0));
        int length2 = jSONObject2.toString().length();
        if (length2 <= optInt) {
            return new Cs5(jSONObject2, fx3.f37240W, length2, Integer.valueOf(length));
        }
        JSONObject jSONObject3 = (JSONObject) this.f38340f9.invoke(new syj(null, W5, null, W10, null, null, null, null, null, null, null, null, null, null, null, null, null, W11, null, l12, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, W12, null, l15, null, null, null, null, null, null, null, b28, b29, null, null, null, null, null, num5, null, null, null, null, null, null, null, b42, l18, l19, null, -1310731, 1069449055, 2));
        return new Cs5(jSONObject3, lT1.f37617W, jSONObject3.toString().length(), Integer.valueOf(length));
    }
}
