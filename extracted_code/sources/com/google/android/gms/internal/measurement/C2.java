package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public interface C2 {
    static G2 n(C2 c2, J2 j22, B.V0 v02, ArrayList arrayList) {
        String str = j22.f29754a;
        if (c2.x(str)) {
            G2 r5 = c2.r(str);
            if (r5 instanceof U1) {
                return ((U1) r5).b(v02, arrayList);
            }
            throw new IllegalArgumentException(j0.f.h(str, " is not a function"));
        }
        if (!"hasOwnProperty".equals(str)) {
            throw new IllegalArgumentException(Rh.C.p("Object has no function ", str));
        }
        K0.c.S("hasOwnProperty", 1, arrayList);
        return c2.x(((M2) v02.f1077b).d(v02, (G2) arrayList.get(0)).c()) ? G2.f29679s0 : G2.f29680t0;
    }

    G2 r(String str);

    void s(String str, G2 g22);

    boolean x(String str);
}
