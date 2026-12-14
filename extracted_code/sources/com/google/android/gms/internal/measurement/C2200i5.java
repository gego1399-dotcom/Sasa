package com.google.android.gms.internal.measurement;

import com.huawei.hms.push.constant.RemoteMessageConst;
import dc.C2912h0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import nc.C4372c0;
import nc.CallableC4369b0;
import vi.C5066c;

/* renamed from: com.google.android.gms.internal.measurement.i5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2200i5 extends U1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f30251c = 4;

    /* renamed from: d, reason: collision with root package name */
    public final Object f30252d;

    public C2200i5(M2 m22) {
        super("internal.registerCallback");
        this.f30252d = m22;
    }

    @Override // com.google.android.gms.internal.measurement.U1
    public final G2 b(B.V0 v02, List list) {
        TreeMap treeMap;
        switch (this.f30251c) {
            case 0:
                K0.c.S(this.f29990a, 3, list);
                String c2 = ((M2) v02.f1077b).d(v02, (G2) list.get(0)).c();
                G2 g22 = (G2) list.get(1);
                M2 m22 = (M2) v02.f1077b;
                long Z10 = (long) K0.c.Z(m22.d(v02, g22).f().doubleValue());
                G2 d7 = m22.d(v02, (G2) list.get(2));
                HashMap b0 = d7 instanceof D2 ? K0.c.b0((D2) d7) : new HashMap();
                C5066c c5066c = (C5066c) this.f30252d;
                c5066c.getClass();
                HashMap hashMap = new HashMap();
                for (String str : b0.keySet()) {
                    HashMap hashMap2 = ((C2124b) c5066c.f56856b).f30149c;
                    hashMap.put(str, C2124b.b(hashMap2.containsKey(str) ? hashMap2.get(str) : null, b0.get(str), str));
                }
                ((ArrayList) c5066c.f56858d).add(new C2124b(c2, Z10, hashMap));
                return G2.f29674n0;
            case 1:
                K0.c.S("getValue", 2, list);
                G2 d8 = ((M2) v02.f1077b).d(v02, (G2) list.get(0));
                G2 d10 = ((M2) v02.f1077b).d(v02, (G2) list.get(1));
                String c4 = d8.c();
                C2912h0 c2912h0 = (C2912h0) this.f30252d;
                Map map = (Map) ((C4372c0) c2912h0.f42120c).f52582e.get((String) c2912h0.f42119b);
                String str2 = (map == null || !map.containsKey(c4)) ? null : (String) map.get(c4);
                return str2 != null ? new J2(str2) : d10;
            case 2:
                return G2.f29674n0;
            case 3:
                try {
                    return Mj.a.Z(((CallableC4369b0) this.f30252d).call());
                } catch (Exception unused) {
                    return G2.f29674n0;
                }
            default:
                K0.c.S(this.f29990a, 3, list);
                ((M2) v02.f1077b).d(v02, (G2) list.get(0)).c();
                G2 g23 = (G2) list.get(1);
                M2 m23 = (M2) v02.f1077b;
                G2 d11 = m23.d(v02, g23);
                if (!(d11 instanceof F2)) {
                    throw new IllegalArgumentException("Invalid callback type");
                }
                G2 d12 = m23.d(v02, (G2) list.get(2));
                if (!(d12 instanceof D2)) {
                    throw new IllegalArgumentException("Invalid callback params");
                }
                D2 d22 = (D2) d12;
                HashMap hashMap3 = d22.f29622a;
                if (!hashMap3.containsKey("type")) {
                    throw new IllegalArgumentException("Undefined rule type");
                }
                String c10 = d22.r("type").c();
                int Y10 = hashMap3.containsKey(RemoteMessageConst.Notification.PRIORITY) ? K0.c.Y(d22.r(RemoteMessageConst.Notification.PRIORITY).f().doubleValue()) : 1000;
                M2 m24 = (M2) this.f30252d;
                F2 f22 = (F2) d11;
                m24.getClass();
                if ("create".equals(c10)) {
                    treeMap = (TreeMap) m24.f29821c;
                } else {
                    if (!"edit".equals(c10)) {
                        throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(c10)));
                    }
                    treeMap = (TreeMap) m24.f29820b;
                }
                if (treeMap.containsKey(Integer.valueOf(Y10))) {
                    Y10 = ((Integer) treeMap.lastKey()).intValue() + 1;
                }
                treeMap.put(Integer.valueOf(Y10), f22);
                return G2.f29674n0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2200i5(C2131b6 c2131b6, C2912h0 c2912h0) {
        super("getValue");
        this.f30252d = c2912h0;
    }

    public C2200i5(io.flutter.plugin.platform.y yVar) {
        super("internal.logger");
        this.f30252d = yVar;
        this.f29991b.put("log", new C2311t7(this, false, true));
        this.f29991b.put("silent", new C2131b6("silent", 1));
        ((U1) this.f29991b.get("silent")).s("log", new C2311t7(this, true, true));
        this.f29991b.put("unmonitored", new C2131b6("unmonitored", 2));
        ((U1) this.f29991b.get("unmonitored")).s("log", new C2311t7(this, false, false));
    }

    public C2200i5(CallableC4369b0 callableC4369b0) {
        super("internal.appMetadata");
        this.f30252d = callableC4369b0;
    }

    public C2200i5(C5066c c5066c) {
        super("internal.eventLogger");
        this.f30252d = c5066c;
    }
}
