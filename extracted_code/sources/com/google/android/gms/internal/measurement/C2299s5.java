package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import vi.C5066c;

/* renamed from: com.google.android.gms.internal.measurement.s5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2299s5 extends D2 {

    /* renamed from: b, reason: collision with root package name */
    public final C5066c f30417b;

    public C2299s5(C5066c c5066c) {
        this.f30417b = c5066c;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.measurement.D2, com.google.android.gms.internal.measurement.G2
    public final G2 t(String str, B.V0 v02, ArrayList arrayList) {
        int hashCode = str.hashCode();
        C5066c c5066c = this.f30417b;
        switch (hashCode) {
            case 21624207:
                if (str.equals("getEventName")) {
                    K0.c.S("getEventName", 0, arrayList);
                    return new J2(((C2124b) c5066c.f56857c).f30147a);
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    K0.c.S("getTimestamp", 0, arrayList);
                    return new C2305t1(Double.valueOf(((C2124b) c5066c.f56857c).f30148b));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    K0.c.S("getParamValue", 1, arrayList);
                    String c2 = ((M2) v02.f1077b).d(v02, (G2) arrayList.get(0)).c();
                    HashMap hashMap = ((C2124b) c5066c.f56857c).f30149c;
                    return Mj.a.Z(hashMap.containsKey(c2) ? hashMap.get(c2) : null);
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    K0.c.S("getParams", 0, arrayList);
                    HashMap hashMap2 = ((C2124b) c5066c.f56857c).f30149c;
                    D2 d22 = new D2();
                    for (String str2 : hashMap2.keySet()) {
                        d22.s(str2, Mj.a.Z(hashMap2.get(str2)));
                    }
                    return d22;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    K0.c.S("setParamValue", 2, arrayList);
                    String c4 = ((M2) v02.f1077b).d(v02, (G2) arrayList.get(0)).c();
                    G2 d7 = ((M2) v02.f1077b).d(v02, (G2) arrayList.get(1));
                    C2124b c2124b = (C2124b) c5066c.f56857c;
                    Object a02 = K0.c.a0(d7);
                    HashMap hashMap3 = c2124b.f30149c;
                    if (a02 == null) {
                        hashMap3.remove(c4);
                        return d7;
                    }
                    hashMap3.put(c4, C2124b.b(hashMap3.get(c4), a02, c4));
                    return d7;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    K0.c.S("setEventName", 1, arrayList);
                    G2 d8 = ((M2) v02.f1077b).d(v02, (G2) arrayList.get(0));
                    if (G2.f29674n0.equals(d8) || G2.f29675o0.equals(d8)) {
                        throw new IllegalArgumentException("Illegal event name");
                    }
                    ((C2124b) c5066c.f56857c).f30147a = d8.c();
                    return new J2(d8.c());
                }
                break;
        }
        return super.t(str, v02, arrayList);
    }
}
