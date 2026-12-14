package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final /* synthetic */ class Z6 implements gd.e {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ Z6 f30119b = new Z6(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ Z6 f30120c = new Z6(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30121a;

    public /* synthetic */ Z6(int i10) {
        this.f30121a = i10;
    }

    @Override // gd.e
    public final Object apply(Object obj) {
        switch (this.f30121a) {
            case 0:
                P5 p52 = (P5) obj;
                C2152d7 y6 = C2162e7.y();
                if (p52 == null) {
                    return (C2162e7) y6.f();
                }
                for (R5 r5 : p52.w()) {
                    C2172f7 y10 = C2182g7.y();
                    String s6 = r5.s();
                    y10.c();
                    ((C2182g7) y10.f30299b).z(s6);
                    int G5 = r5.G();
                    int i10 = G5 - 1;
                    if (G5 == 0) {
                        throw null;
                    }
                    if (i10 == 0) {
                        long t9 = r5.t();
                        y10.c();
                        ((C2182g7) y10.f30299b).A(t9);
                    } else if (i10 == 1) {
                        boolean u = r5.u();
                        y10.c();
                        ((C2182g7) y10.f30299b).B(u);
                    } else if (i10 == 2) {
                        double v10 = r5.v();
                        y10.c();
                        ((C2182g7) y10.f30299b).C(v10);
                    } else if (i10 == 3) {
                        String w6 = r5.w();
                        y10.c();
                        ((C2182g7) y10.f30299b).D(w6);
                    } else {
                        if (i10 != 4) {
                            throw new IllegalStateException("No known flag type");
                        }
                        V x10 = r5.x();
                        y10.c();
                        ((C2182g7) y10.f30299b).E(x10);
                    }
                    C2182g7 c2182g7 = (C2182g7) y10.f();
                    y6.c();
                    ((C2162e7) y6.f30299b).E(c2182g7);
                }
                String v11 = p52.v();
                y6.c();
                ((C2162e7) y6.f30299b).C(v11);
                String s10 = p52.s();
                y6.c();
                ((C2162e7) y6.f30299b).A(s10);
                long x11 = p52.x();
                y6.c();
                ((C2162e7) y6.f30299b).D(x11);
                if (p52.t()) {
                    V u6 = p52.u();
                    y6.c();
                    ((C2162e7) y6.f30299b).B(u6);
                }
                return (C2162e7) y6.f();
            default:
                S5 s52 = (S5) obj;
                if (s52.f29960a != 29514) {
                    throw s52;
                }
                C2201i6 v12 = C2211j6.v();
                C2161e6 F5 = C2171f6.F();
                long currentTimeMillis = System.currentTimeMillis();
                F5.c();
                ((C2171f6) F5.f30299b).H(currentTimeMillis);
                v12.c();
                ((C2211j6) v12.f30299b).w((C2171f6) F5.f());
                return (C2211j6) v12.f();
        }
    }
}
