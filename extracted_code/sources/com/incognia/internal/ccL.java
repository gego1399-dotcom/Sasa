package com.incognia.internal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.t;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ccL {

    /* renamed from: W, reason: collision with root package name */
    public static final String f37046W = (String) wGk.ORU.getValue();

    /* renamed from: f9, reason: collision with root package name */
    public static final Map f37047f9;

    /* renamed from: b, reason: collision with root package name */
    public final S0A f37048b;

    static {
        String str = (String) wGk.f38496b.getValue();
        int i10 = AI.f35133V;
        Pair pair = new Pair(str, OiT.b(false));
        Pair pair2 = new Pair((String) wGk.f38479W.getValue(), OiT.b(false));
        Pair pair3 = new Pair((String) wGk.f38509f9.getValue(), OiT.b(false));
        Pair pair4 = new Pair((String) wGk.sVU.getValue(), OiT.b(false));
        Pair pair5 = new Pair((String) wGk.gmP.getValue(), OiT.b(false));
        Pair pair6 = new Pair((String) wGk.PqK.getValue(), OiT.b(false));
        Pair pair7 = new Pair((String) wGk.f38476V.getValue(), OiT.b(false));
        Pair pair8 = new Pair((String) wGk.olU.getValue(), OiT.b(false));
        Pair pair9 = new Pair((String) wGk.f38559w.getValue(), OiT.b(false));
        Pair pair10 = new Pair((String) wGk.f38462R.getValue(), OiT.b(false));
        String str2 = (String) wGk.DOu.getValue();
        TimeUnit timeUnit = TimeUnit.DAYS;
        Long valueOf = Long.valueOf(timeUnit.toMillis(7L));
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = Boolean.TRUE;
        f37047f9 = kotlin.collections.y.q(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, new Pair(str2, new AI(valueOf, bool, bool2, bool2, (Boolean) null, 40)), new Pair((String) wGk.IB.getValue(), OiT.b(false)), new Pair((String) wGk.f38531n9.getValue(), OiT.b(false)), new Pair((String) wGk.f38486Y.getValue(), OiT.b()), new Pair((String) wGk.Qs.getValue(), OiT.b(true)), new Pair((String) wGk.f38414E.getValue(), OiT.b(false)), new Pair((String) wGk.f38521k.getValue(), OiT.b()), new Pair((String) wGk.f38452P.getValue(), OiT.b(false)), new Pair((String) wGk.kTC.getValue(), OiT.b(false)), new Pair((String) wGk.f38435L.getValue(), OiT.b(false)), new Pair((String) wGk.FL.getValue(), OiT.b(false)), new Pair((String) wGk.ar.getValue(), OiT.b(false)), new Pair((String) wGk.H02.getValue(), OiT.b(false)), new Pair((String) wGk.jgi.getValue(), OiT.b(false)), new Pair((String) wGk.f38433K.getValue(), OiT.b(false)), new Pair((String) wGk.P7.getValue(), new AI(Long.valueOf(timeUnit.toMillis(1L)), bool, bool2, bool2, bool2, 8)), new Pair((String) wGk.qnE.getValue(), OiT.b(false)), new Pair((String) wGk.f38546s0.getValue(), OiT.b(false)), new Pair((String) wGk.eeB.getValue(), OiT.b(false)), new Pair((String) wGk.Gw.getValue(), OiT.b(false)), new Pair((String) wGk.f38560x.getValue(), new AI(Long.valueOf(timeUnit.toMillis(1L)), bool, bool2, bool2, bool2, 8)), new Pair((String) wGk.f38417G.getValue(), OiT.b(false)), new Pair((String) wGk.Sn.getValue(), OiT.b(false)), new Pair((String) wGk.jG.getValue(), OiT.b(false)), new Pair((String) wGk.iMc.getValue(), OiT.b(false)), new Pair((String) wGk.lCi.getValue(), OiT.b()), new Pair((String) wGk.bCl.getValue(), OiT.b()), new Pair((String) wGk.f38517i.getValue(), OiT.b(true)), new Pair((String) wGk.eHc.getValue(), OiT.b()), new Pair((String) wGk.f38468S.getValue(), OiT.b()), new Pair((String) wGk.mn.getValue(), OiT.b(false)), new Pair((String) wGk.f38475Uj.getValue(), OiT.b(false)), new Pair((String) wGk.VL.getValue(), OiT.b()), new Pair((String) wGk.wcf.getValue(), OiT.b(false)), new Pair((String) wGk.f38439M.getValue(), OiT.b(false)), new Pair((String) wGk.f38541r.getValue(), OiT.b()), new Pair((String) wGk.s1O.getValue(), OiT.b(false)), new Pair((String) wGk.Lu.getValue(), OiT.b(false)), new Pair((String) wGk.f38424H8.getValue(), new AI(Long.valueOf(timeUnit.toMillis(1L)), bool, bool2, bool, bool2, 8)), new Pair((String) wGk.n4S.getValue(), OiT.b(false)), new Pair((String) wGk.CM5.getValue(), OiT.b(false)), new Pair((String) wGk.i2a.getValue(), OiT.b(false)), new Pair((String) wGk.f38459Q.getValue(), OiT.b(true)), new Pair((String) wGk.rkR.getValue(), OiT.b()), new Pair((String) wGk.AL.getValue(), OiT.b()), new Pair((String) wGk.OyQ.getValue(), OiT.b()), new Pair((String) wGk.f38564z.getValue(), OiT.b(false)), new Pair((String) wGk.f38407C.getValue(), OiT.b(false)), new Pair((String) wGk.OJ.getValue(), OiT.b(false)), new Pair((String) wGk.TF1.getValue(), OiT.b(false)), new Pair((String) wGk.f38528mi.getValue(), OiT.b(false)), new Pair((String) wGk.b8.getValue(), OiT.b(false)), new Pair((String) wGk.nT.getValue(), OiT.b(false)), new Pair((String) wGk.hod.getValue(), OiT.b(false)), new Pair((String) wGk.f38448Ni.getValue(), OiT.b()), new Pair((String) wGk.grA.getValue(), OiT.b(false)), new Pair((String) wGk.iM.getValue(), OiT.b(true)), new Pair((String) wGk.f38561xg.getValue(), OiT.b(false)), new Pair((String) wGk.Wdw.getValue(), OiT.b(false)), new Pair((String) wGk.zX.getValue(), OiT.b(false)), new Pair((String) wGk.f38563y.getValue(), OiT.b(false)), new Pair((String) wGk.pTL.getValue(), OiT.b(false)), new Pair((String) wGk.PRS.getValue(), OiT.b(false)), new Pair((String) wGk.GT.getValue(), OiT.b(false)), new Pair((String) wGk.oRC.getValue(), OiT.b(false)), new Pair((String) wGk.f38545s.getValue(), OiT.b(false)), new Pair((String) wGk.YaL.getValue(), OiT.b(false)), new Pair((String) wGk.f38506el.getValue(), OiT.b(false)), new Pair((String) wGk.j43.getValue(), OiT.b(false)), new Pair((String) wGk.JE.getValue(), OiT.b(false)));
    }

    public ccL(S0A s0a) {
        this.f37048b = s0a;
    }

    public final boolean W(String str) {
        Boolean bool;
        AI b7 = b(str);
        if (b7 == null || (bool = b7.f35137f9) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public final AI b(String str) {
        Map map;
        JSONObject optJSONObject;
        ArrayList arrayList;
        JSONObject optJSONObject2 = ((JSONObject) this.f37048b.f36368b.get()).optJSONObject(f37046W);
        if (optJSONObject2 == null) {
            map = t.f50853a;
        } else {
            HashMap hashMap = new HashMap();
            Iterator<String> keys = optJSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (next != null && (optJSONObject = optJSONObject2.optJSONObject(next)) != null) {
                    hashMap.put(next, optJSONObject);
                }
            }
            map = hashMap;
        }
        JSONObject jSONObject = (JSONObject) map.get(str);
        if (jSONObject == null) {
            return (AI) f37047f9.get(str);
        }
        String str2 = uTx.f38269b;
        Long valueOf = !jSONObject.isNull(str2) ? Long.valueOf(jSONObject.getLong(str2)) : null;
        String str3 = uTx.f38268W;
        Boolean valueOf2 = !jSONObject.isNull(str3) ? Boolean.valueOf(jSONObject.getBoolean(str3)) : null;
        String str4 = uTx.f38270f9;
        Boolean valueOf3 = !jSONObject.isNull(str4) ? Boolean.valueOf(jSONObject.getBoolean(str4)) : null;
        String str5 = uTx.sVU;
        if (jSONObject.isNull(str5)) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            JSONArray jSONArray = jSONObject.getJSONArray(str5);
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                arrayList2.add(jSONArray.getString(i10));
            }
            arrayList = arrayList2;
        }
        String str6 = uTx.gmP;
        Boolean valueOf4 = !jSONObject.isNull(str6) ? Boolean.valueOf(jSONObject.getBoolean(str6)) : null;
        String str7 = uTx.f38267J;
        return new AI(valueOf, valueOf2, valueOf3, arrayList, valueOf4, jSONObject.isNull(str7) ? null : Boolean.valueOf(jSONObject.getBoolean(str7)));
    }
}
