package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class L2 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f29810a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29811b;

    public L2(int i10) {
        this.f29811b = i10;
    }

    public static F2 c(B.V0 v02, List list) {
        P2 p22 = P2.ADD;
        K0.c.T("FN", 2, list);
        G2 d7 = ((M2) v02.f1077b).d(v02, (G2) list.get(0));
        G2 d8 = ((M2) v02.f1077b).d(v02, (G2) list.get(1));
        if (!(d8 instanceof C2284r0)) {
            throw new IllegalArgumentException(Rh.C.p("FN requires an ArrayValue of parameter names found ", d8.getClass().getCanonicalName()));
        }
        List z5 = ((C2284r0) d8).z();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new F2(d7.c(), (ArrayList) z5, arrayList, v02);
    }

    public static boolean d(G2 g22, G2 g23) {
        if (g22 instanceof C2) {
            g22 = new J2(g22.c());
        }
        if (g23 instanceof C2) {
            g23 = new J2(g23.c());
        }
        if ((g22 instanceof J2) && (g23 instanceof J2)) {
            return ((J2) g22).f29754a.compareTo(((J2) g23).f29754a) < 0;
        }
        double doubleValue = g22.f().doubleValue();
        double doubleValue2 = g23.f().doubleValue();
        return (Double.isNaN(doubleValue) || Double.isNaN(doubleValue2) || (doubleValue == 0.0d && doubleValue2 == 0.0d) || ((doubleValue == 0.0d && doubleValue2 == 0.0d) || Double.compare(doubleValue, doubleValue2) >= 0)) ? false : true;
    }

    public static G2 e(O2 o22, G2 g22, G2 g23) {
        if (g22 instanceof Iterable) {
            return g(o22, ((Iterable) g22).iterator(), g23);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    public static boolean f(G2 g22, G2 g23) {
        if (g22.getClass().equals(g23.getClass())) {
            if ((g22 instanceof K2) || (g22 instanceof E2)) {
                return true;
            }
            return g22 instanceof C2305t1 ? (Double.isNaN(g22.f().doubleValue()) || Double.isNaN(g23.f().doubleValue()) || g22.f().doubleValue() != g23.f().doubleValue()) ? false : true : g22 instanceof J2 ? g22.c().equals(g23.c()) : g22 instanceof I0 ? g22.a().equals(g23.a()) : g22 == g23;
        }
        if (((g22 instanceof K2) || (g22 instanceof E2)) && ((g23 instanceof K2) || (g23 instanceof E2))) {
            return true;
        }
        boolean z5 = g22 instanceof C2305t1;
        if (z5 && (g23 instanceof J2)) {
            return f(g22, new C2305t1(g23.f()));
        }
        boolean z6 = g22 instanceof J2;
        if ((!z6 || !(g23 instanceof C2305t1)) && !(g22 instanceof I0)) {
            if (g23 instanceof I0) {
                return f(g22, new C2305t1(g23.f()));
            }
            if ((z6 || z5) && (g23 instanceof C2)) {
                return f(g22, new J2(g23.c()));
            }
            if ((g22 instanceof C2) && ((g23 instanceof J2) || (g23 instanceof C2305t1))) {
                return f(new J2(g22.c()), g23);
            }
            return false;
        }
        return f(new C2305t1(g22.f()), g23);
    }

    public static G2 g(O2 o22, Iterator it, G2 g22) {
        B.V0 O6;
        if (it != null) {
            while (it.hasNext()) {
                G2 g23 = (G2) it.next();
                switch (o22.f29848a) {
                    case 0:
                        O6 = o22.f29849b.O();
                        String str = o22.f29850c;
                        O6.R(str, g23);
                        ((HashMap) O6.f1079d).put(str, Boolean.TRUE);
                        break;
                    case 1:
                        O6 = o22.f29849b.O();
                        O6.R(o22.f29850c, g23);
                        break;
                    default:
                        O6 = o22.f29849b;
                        O6.R(o22.f29850c, g23);
                        break;
                }
                G2 N4 = O6.N((C2284r0) g22);
                if (N4 instanceof Y0) {
                    Y0 y02 = (Y0) N4;
                    String str2 = y02.f30085b;
                    if ("break".equals(str2)) {
                        return G2.f29674n0;
                    }
                    if ("return".equals(str2)) {
                        return y02;
                    }
                }
            }
        }
        return G2.f29674n0;
    }

    public static boolean h(G2 g22, G2 g23) {
        if (g22 instanceof C2) {
            g22 = new J2(g22.c());
        }
        if (g23 instanceof C2) {
            g23 = new J2(g23.c());
        }
        return (((g22 instanceof J2) && (g23 instanceof J2)) || !(Double.isNaN(g22.f().doubleValue()) || Double.isNaN(g23.f().doubleValue()))) && !d(g23, g22);
    }

    /* JADX WARN: Code restructure failed: missing block: B:361:0x090d, code lost:
    
        if ("return".equals(r4) != false) goto L303;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.G2 a(java.lang.String r12, B.V0 r13, java.util.ArrayList r14) {
        /*
            Method dump skipped, instructions count: 3856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.L2.a(java.lang.String, B.V0, java.util.ArrayList):com.google.android.gms.internal.measurement.G2");
    }

    public final void b(String str) {
        if (!this.f29810a.contains(K0.c.W(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
    }
}
