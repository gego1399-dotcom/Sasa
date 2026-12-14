package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2215k0 implements J0, InterfaceC2304t0 {

    /* renamed from: b, reason: collision with root package name */
    public static final C2215k0 f30284b = new C2215k0(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30285a;

    public /* synthetic */ C2215k0(int i10) {
        this.f30285a = i10;
    }

    public static final InterfaceC2344x0 c(long j10, Object obj) {
        InterfaceC2344x0 interfaceC2344x0 = (InterfaceC2344x0) AbstractC2156e1.i(j10, obj);
        if (((N) interfaceC2344x0).f29837a) {
            return interfaceC2344x0;
        }
        int size = interfaceC2344x0.size();
        InterfaceC2344x0 h6 = interfaceC2344x0.h(size == 0 ? 10 : size + size);
        AbstractC2156e1.j(j10, obj, h6);
        return h6;
    }

    public static final G0 d(Object obj, Object obj2) {
        G0 g02 = (G0) obj;
        G0 g03 = (G0) obj2;
        if (!g03.isEmpty()) {
            if (!g02.e()) {
                g02 = g02.c();
            }
            g02.b(g03);
        }
        return g02;
    }

    public static /* bridge */ Z0 e(Object obj) {
        AbstractC2245n0 abstractC2245n0 = (AbstractC2245n0) obj;
        Z0 z02 = abstractC2245n0.zzc;
        if (z02 != Z0.f30108f) {
            return z02;
        }
        Z0 a2 = Z0.a();
        abstractC2245n0.zzc = a2;
        return a2;
    }

    public static boolean f(int i10, C2.x xVar, Object obj) {
        Y y6 = (Y) xVar.f2391b;
        int i11 = xVar.f2392c;
        int i12 = i11 >>> 3;
        int i13 = i11 & 7;
        if (i13 == 0) {
            xVar.L(0);
            ((Z0) obj).d(i12 << 3, Long.valueOf(y6.t()));
            return true;
        }
        if (i13 == 1) {
            xVar.L(1);
            ((Z0) obj).d((i12 << 3) | 1, Long.valueOf(y6.v()));
            return true;
        }
        if (i13 == 2) {
            ((Z0) obj).d((i12 << 3) | 2, xVar.T());
            return true;
        }
        if (i13 != 3) {
            if (i13 == 4) {
                if (i10 != 0) {
                    return false;
                }
                throw new C2364z0("Protocol message end-group tag did not match expected tag.");
            }
            if (i13 != 5) {
                throw new C2354y0();
            }
            xVar.L(5);
            ((Z0) obj).d(5 | (i12 << 3), Integer.valueOf(y6.w()));
            return true;
        }
        Z0 a2 = Z0.a();
        int i14 = i12 << 3;
        int i15 = i10 + 1;
        if (i15 >= 100) {
            throw new C2364z0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (xVar.S() != Integer.MAX_VALUE && f(i15, xVar, a2)) {
        }
        if ((i14 | 4) != xVar.f2392c) {
            throw new C2364z0("Protocol message end-group tag did not match expected tag.");
        }
        if (a2.f30113e) {
            a2.f30113e = false;
        }
        ((Z0) obj).d(i14 | 3, a2);
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.J0
    public boolean a(Class cls) {
        switch (this.f30285a) {
            case 0:
                return AbstractC2245n0.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.internal.measurement.J0
    public S0 b(Class cls) {
        switch (this.f30285a) {
            case 0:
                if (!AbstractC2245n0.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (S0) AbstractC2245n0.m(cls.asSubclass(AbstractC2245n0.class)).r(3);
                } catch (Exception e10) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
