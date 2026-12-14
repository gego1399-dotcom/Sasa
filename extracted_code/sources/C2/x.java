package C2;

import com.google.android.gms.internal.measurement.AbstractC2245n0;
import com.google.android.gms.internal.measurement.C2155e0;
import com.google.android.gms.internal.measurement.C2255o0;
import com.google.android.gms.internal.measurement.C2354y0;
import com.google.android.gms.internal.measurement.C2364z0;
import com.google.android.gms.internal.measurement.D0;
import com.google.android.gms.internal.measurement.EnumC2186h1;
import com.google.android.gms.internal.measurement.InterfaceC2344x0;
import com.google.android.gms.internal.measurement.Q0;
import com.google.android.gms.internal.measurement.T0;
import com.google.android.gms.internal.measurement.V;
import com.google.android.gms.internal.measurement.Y;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2390a;

    /* renamed from: b, reason: collision with root package name */
    public Object f2391b;

    /* renamed from: c, reason: collision with root package name */
    public int f2392c;

    /* renamed from: d, reason: collision with root package name */
    public int f2393d;

    /* renamed from: e, reason: collision with root package name */
    public int f2394e;

    public x(Y y6) {
        this.f2390a = 2;
        this.f2394e = 0;
        this.f2391b = y6;
        y6.f30083c = this;
    }

    public static final void Q(int i10) {
        if ((i10 & 3) != 0) {
            throw new C2364z0("Failed to parse the message.");
        }
    }

    public static final void R(int i10) {
        if ((i10 & 7) != 0) {
            throw new C2364z0("Failed to parse the message.");
        }
    }

    public void A(InterfaceC2344x0 interfaceC2344x0, boolean z5) {
        String y6;
        int n;
        Y y10 = (Y) this.f2391b;
        if ((this.f2392c & 7) != 2) {
            throw new C2354y0();
        }
        do {
            if (z5) {
                L(2);
                y6 = y10.z();
            } else {
                L(2);
                y6 = y10.y();
            }
            interfaceC2344x0.add(y6);
            if (y10.f()) {
                return;
            } else {
                n = y10.n();
            }
        } while (n == this.f2392c);
        this.f2394e = n;
    }

    public void B(InterfaceC2344x0 interfaceC2344x0, T0 t02, C2155e0 c2155e0) {
        int n;
        int i10 = this.f2392c;
        if ((i10 & 7) != 2) {
            throw new C2354y0();
        }
        do {
            AbstractC2245n0 b7 = t02.b();
            M(b7, t02, c2155e0);
            t02.d(b7);
            interfaceC2344x0.add(b7);
            Y y6 = (Y) this.f2391b;
            if (y6.f() || this.f2394e != 0) {
                return;
            } else {
                n = y6.n();
            }
        } while (n == i10);
        this.f2394e = n;
    }

    public void C(InterfaceC2344x0 interfaceC2344x0, T0 t02, C2155e0 c2155e0) {
        int n;
        int i10 = this.f2392c;
        if ((i10 & 7) != 3) {
            throw new C2354y0();
        }
        do {
            AbstractC2245n0 b7 = t02.b();
            N(b7, t02, c2155e0);
            t02.d(b7);
            interfaceC2344x0.add(b7);
            Y y6 = (Y) this.f2391b;
            if (y6.f() || this.f2394e != 0) {
                return;
            } else {
                n = y6.n();
            }
        } while (n == i10);
        this.f2394e = n;
    }

    public void D(InterfaceC2344x0 interfaceC2344x0) {
        int n;
        if ((this.f2392c & 7) != 2) {
            throw new C2354y0();
        }
        do {
            interfaceC2344x0.add(T());
            Y y6 = (Y) this.f2391b;
            if (y6.f()) {
                return;
            } else {
                n = y6.n();
            }
        } while (n == this.f2392c);
        this.f2394e = n;
    }

    public void E(InterfaceC2344x0 interfaceC2344x0) {
        int n;
        int i10;
        Y y6 = (Y) this.f2391b;
        if (interfaceC2344x0 instanceof C2255o0) {
            C2255o0 c2255o0 = (C2255o0) interfaceC2344x0;
            int i11 = this.f2392c & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C2354y0();
                }
                int g8 = y6.g() + y6.C();
                do {
                    c2255o0.s(y6.C());
                } while (y6.g() < g8);
                P(g8);
                return;
            }
            do {
                c2255o0.s(y6.C());
                if (y6.f()) {
                    return;
                } else {
                    i10 = y6.n();
                }
            } while (i10 == this.f2392c);
        } else {
            int i12 = this.f2392c & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new C2354y0();
                }
                int g9 = y6.g() + y6.C();
                do {
                    interfaceC2344x0.add(Integer.valueOf(y6.C()));
                } while (y6.g() < g9);
                P(g9);
                return;
            }
            do {
                interfaceC2344x0.add(Integer.valueOf(y6.C()));
                if (y6.f()) {
                    return;
                } else {
                    n = y6.n();
                }
            } while (n == this.f2392c);
            i10 = n;
        }
        this.f2394e = i10;
    }

    public void F(InterfaceC2344x0 interfaceC2344x0) {
        int n;
        int i10;
        Y y6 = (Y) this.f2391b;
        if (interfaceC2344x0 instanceof C2255o0) {
            C2255o0 c2255o0 = (C2255o0) interfaceC2344x0;
            int i11 = this.f2392c & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C2354y0();
                }
                int g8 = y6.g() + y6.C();
                do {
                    c2255o0.s(y6.D());
                } while (y6.g() < g8);
                P(g8);
                return;
            }
            do {
                c2255o0.s(y6.D());
                if (y6.f()) {
                    return;
                } else {
                    i10 = y6.n();
                }
            } while (i10 == this.f2392c);
        } else {
            int i12 = this.f2392c & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new C2354y0();
                }
                int g9 = y6.g() + y6.C();
                do {
                    interfaceC2344x0.add(Integer.valueOf(y6.D()));
                } while (y6.g() < g9);
                P(g9);
                return;
            }
            do {
                interfaceC2344x0.add(Integer.valueOf(y6.D()));
                if (y6.f()) {
                    return;
                } else {
                    n = y6.n();
                }
            } while (n == this.f2392c);
            i10 = n;
        }
        this.f2394e = i10;
    }

    public void G(InterfaceC2344x0 interfaceC2344x0) {
        int n;
        int i10;
        Y y6 = (Y) this.f2391b;
        if (interfaceC2344x0 instanceof C2255o0) {
            C2255o0 c2255o0 = (C2255o0) interfaceC2344x0;
            int i11 = this.f2392c & 7;
            if (i11 == 2) {
                int C9 = y6.C();
                Q(C9);
                int g8 = y6.g() + C9;
                do {
                    c2255o0.s(y6.E());
                } while (y6.g() < g8);
                return;
            }
            if (i11 != 5) {
                throw new C2354y0();
            }
            do {
                c2255o0.s(y6.E());
                if (y6.f()) {
                    return;
                } else {
                    i10 = y6.n();
                }
            } while (i10 == this.f2392c);
        } else {
            int i12 = this.f2392c & 7;
            if (i12 == 2) {
                int C10 = y6.C();
                Q(C10);
                int g9 = y6.g() + C10;
                do {
                    interfaceC2344x0.add(Integer.valueOf(y6.E()));
                } while (y6.g() < g9);
                return;
            }
            if (i12 != 5) {
                throw new C2354y0();
            }
            do {
                interfaceC2344x0.add(Integer.valueOf(y6.E()));
                if (y6.f()) {
                    return;
                } else {
                    n = y6.n();
                }
            } while (n == this.f2392c);
            i10 = n;
        }
        this.f2394e = i10;
    }

    public void H(InterfaceC2344x0 interfaceC2344x0) {
        int n;
        int i10;
        Y y6 = (Y) this.f2391b;
        if (interfaceC2344x0 instanceof D0) {
            D0 d02 = (D0) interfaceC2344x0;
            int i11 = this.f2392c & 7;
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new C2354y0();
                }
                int C9 = y6.C();
                R(C9);
                int g8 = y6.g() + C9;
                do {
                    d02.t(y6.F());
                } while (y6.g() < g8);
                return;
            }
            do {
                d02.t(y6.F());
                if (y6.f()) {
                    return;
                } else {
                    i10 = y6.n();
                }
            } while (i10 == this.f2392c);
        } else {
            int i12 = this.f2392c & 7;
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new C2354y0();
                }
                int C10 = y6.C();
                R(C10);
                int g9 = y6.g() + C10;
                do {
                    interfaceC2344x0.add(Long.valueOf(y6.F()));
                } while (y6.g() < g9);
                return;
            }
            do {
                interfaceC2344x0.add(Long.valueOf(y6.F()));
                if (y6.f()) {
                    return;
                } else {
                    n = y6.n();
                }
            } while (n == this.f2392c);
            i10 = n;
        }
        this.f2394e = i10;
    }

    public void I(InterfaceC2344x0 interfaceC2344x0) {
        int n;
        int i10;
        Y y6 = (Y) this.f2391b;
        if (interfaceC2344x0 instanceof C2255o0) {
            C2255o0 c2255o0 = (C2255o0) interfaceC2344x0;
            int i11 = this.f2392c & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C2354y0();
                }
                int g8 = y6.g() + y6.C();
                do {
                    c2255o0.s(y6.G());
                } while (y6.g() < g8);
                P(g8);
                return;
            }
            do {
                c2255o0.s(y6.G());
                if (y6.f()) {
                    return;
                } else {
                    i10 = y6.n();
                }
            } while (i10 == this.f2392c);
        } else {
            int i12 = this.f2392c & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new C2354y0();
                }
                int g9 = y6.g() + y6.C();
                do {
                    interfaceC2344x0.add(Integer.valueOf(y6.G()));
                } while (y6.g() < g9);
                P(g9);
                return;
            }
            do {
                interfaceC2344x0.add(Integer.valueOf(y6.G()));
                if (y6.f()) {
                    return;
                } else {
                    n = y6.n();
                }
            } while (n == this.f2392c);
            i10 = n;
        }
        this.f2394e = i10;
    }

    public void J(InterfaceC2344x0 interfaceC2344x0) {
        int n;
        int i10;
        Y y6 = (Y) this.f2391b;
        if (interfaceC2344x0 instanceof D0) {
            D0 d02 = (D0) interfaceC2344x0;
            int i11 = this.f2392c & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C2354y0();
                }
                int g8 = y6.g() + y6.C();
                do {
                    d02.t(y6.H());
                } while (y6.g() < g8);
                P(g8);
                return;
            }
            do {
                d02.t(y6.H());
                if (y6.f()) {
                    return;
                } else {
                    i10 = y6.n();
                }
            } while (i10 == this.f2392c);
        } else {
            int i12 = this.f2392c & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new C2354y0();
                }
                int g9 = y6.g() + y6.C();
                do {
                    interfaceC2344x0.add(Long.valueOf(y6.H()));
                } while (y6.g() < g9);
                P(g9);
                return;
            }
            do {
                interfaceC2344x0.add(Long.valueOf(y6.H()));
                if (y6.f()) {
                    return;
                } else {
                    n = y6.n();
                }
            } while (n == this.f2392c);
            i10 = n;
        }
        this.f2394e = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x007e, code lost:
    
        r12.put(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0081, code lost:
    
        r1.d(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0084, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0042 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void K(com.google.android.gms.internal.measurement.G0 r12, com.google.android.gms.auth.api.signin.internal.i r13, com.google.android.gms.internal.measurement.C2155e0 r14) {
        /*
            r11 = this;
            r0 = 2
            r11.L(r0)
            java.lang.Object r1 = r11.f2391b
            com.google.android.gms.internal.measurement.Y r1 = (com.google.android.gms.internal.measurement.Y) r1
            int r2 = r1.C()
            int r2 = r1.c(r2)
            java.lang.Object r3 = r13.f28679d
            java.lang.String r4 = ""
            r5 = r3
        L15:
            int r6 = r11.S()     // Catch: java.lang.Throwable -> L49
            r7 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r7) goto L7e
            boolean r7 = r1.f()     // Catch: java.lang.Throwable -> L49
            if (r7 == 0) goto L25
            goto L7e
        L25:
            r7 = 1
            r8 = 0
            java.lang.String r9 = "Unable to parse map entry."
            if (r6 == r7) goto L5a
            if (r6 == r0) goto L4d
            boolean r6 = r1.f()     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C2354y0 -> L4b
            if (r6 != 0) goto L3f
            int r6 = r11.f2392c     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C2354y0 -> L4b
            int r7 = r11.f2393d     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C2354y0 -> L4b
            if (r6 != r7) goto L3a
            goto L3f
        L3a:
            boolean r6 = r1.p(r6)     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C2354y0 -> L4b
            goto L40
        L3f:
            r6 = r8
        L40:
            if (r6 == 0) goto L43
            goto L15
        L43:
            com.google.android.gms.internal.measurement.z0 r6 = new com.google.android.gms.internal.measurement.z0     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C2354y0 -> L4b
            r6.<init>(r9)     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C2354y0 -> L4b
            throw r6     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C2354y0 -> L4b
        L49:
            r12 = move-exception
            goto L85
        L4b:
            r6 = move-exception
            goto L64
        L4d:
            java.lang.Object r6 = r13.f28678c     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C2354y0 -> L4b
            com.google.android.gms.internal.measurement.h1 r6 = (com.google.android.gms.internal.measurement.EnumC2186h1) r6     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C2354y0 -> L4b
            java.lang.Class r7 = r3.getClass()     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C2354y0 -> L4b
            java.lang.Object r5 = r11.O(r6, r7, r14)     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C2354y0 -> L4b
            goto L15
        L5a:
            java.lang.Object r6 = r13.f28677b     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C2354y0 -> L4b
            com.google.android.gms.internal.measurement.h1 r6 = (com.google.android.gms.internal.measurement.EnumC2186h1) r6     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C2354y0 -> L4b
            r7 = 0
            java.lang.Object r4 = r11.O(r6, r7, r7)     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C2354y0 -> L4b
            goto L15
        L64:
            boolean r7 = r1.f()     // Catch: java.lang.Throwable -> L49
            if (r7 != 0) goto L75
            int r7 = r11.f2392c     // Catch: java.lang.Throwable -> L49
            int r10 = r11.f2393d     // Catch: java.lang.Throwable -> L49
            if (r7 != r10) goto L71
            goto L75
        L71:
            boolean r8 = r1.p(r7)     // Catch: java.lang.Throwable -> L49
        L75:
            if (r8 == 0) goto L78
            goto L15
        L78:
            com.google.android.gms.internal.measurement.z0 r12 = new com.google.android.gms.internal.measurement.z0     // Catch: java.lang.Throwable -> L49
            r12.<init>(r9, r6)     // Catch: java.lang.Throwable -> L49
            throw r12     // Catch: java.lang.Throwable -> L49
        L7e:
            r12.put(r4, r5)     // Catch: java.lang.Throwable -> L49
            r1.d(r2)
            return
        L85:
            r1.d(r2)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: C2.x.K(com.google.android.gms.internal.measurement.G0, com.google.android.gms.auth.api.signin.internal.i, com.google.android.gms.internal.measurement.e0):void");
    }

    public void L(int i10) {
        if ((this.f2392c & 7) != i10) {
            throw new C2354y0();
        }
    }

    public void M(Object obj, T0 t02, C2155e0 c2155e0) {
        Y y6 = (Y) this.f2391b;
        int C9 = y6.C();
        if (y6.f30081a + y6.f30082b >= 100) {
            throw new C2364z0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int c2 = y6.c(C9);
        y6.f30081a++;
        t02.e(obj, this, c2155e0);
        y6.o(0);
        y6.f30081a--;
        y6.d(c2);
    }

    public void N(Object obj, T0 t02, C2155e0 c2155e0) {
        int i10 = this.f2393d;
        this.f2393d = ((this.f2392c >>> 3) << 3) | 4;
        try {
            t02.e(obj, this, c2155e0);
            if (this.f2392c == this.f2393d) {
            } else {
                throw new C2364z0("Failed to parse the message.");
            }
        } finally {
            this.f2393d = i10;
        }
    }

    public Object O(EnumC2186h1 enumC2186h1, Class cls, C2155e0 c2155e0) {
        Y y6 = (Y) this.f2391b;
        EnumC2186h1 enumC2186h12 = EnumC2186h1.f30227c;
        switch (enumC2186h1.ordinal()) {
            case 0:
                L(1);
                return Double.valueOf(y6.q());
            case 1:
                L(5);
                return Float.valueOf(y6.r());
            case 2:
                L(0);
                return Long.valueOf(y6.t());
            case 3:
                L(0);
                return Long.valueOf(y6.s());
            case 4:
                L(0);
                return Integer.valueOf(y6.u());
            case 5:
                L(1);
                return Long.valueOf(y6.v());
            case 6:
                L(5);
                return Integer.valueOf(y6.w());
            case 7:
                L(0);
                return Boolean.valueOf(y6.x());
            case 8:
                L(2);
                return y6.z();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                L(2);
                T0 a2 = Q0.f29935c.a(cls);
                AbstractC2245n0 b7 = a2.b();
                M(b7, a2, c2155e0);
                a2.d(b7);
                return b7;
            case 11:
                return T();
            case 12:
                L(0);
                return Integer.valueOf(y6.C());
            case 13:
                L(0);
                return Integer.valueOf(y6.D());
            case 14:
                L(5);
                return Integer.valueOf(y6.E());
            case 15:
                L(1);
                return Long.valueOf(y6.F());
            case 16:
                L(0);
                return Integer.valueOf(y6.G());
            case 17:
                L(0);
                return Long.valueOf(y6.H());
        }
    }

    public void P(int i10) {
        if (((Y) this.f2391b).g() != i10) {
            throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public int S() {
        int i10 = this.f2394e;
        if (i10 != 0) {
            this.f2392c = i10;
            this.f2394e = 0;
        } else {
            i10 = ((Y) this.f2391b).n();
            this.f2392c = i10;
        }
        if (i10 == 0 || i10 == this.f2393d) {
            return Integer.MAX_VALUE;
        }
        return i10 >>> 3;
    }

    public V T() {
        L(2);
        return ((Y) this.f2391b).A();
    }

    public void U(InterfaceC2344x0 interfaceC2344x0) {
        int n;
        Y y6 = (Y) this.f2391b;
        int i10 = this.f2392c & 7;
        if (i10 == 1) {
            do {
                interfaceC2344x0.add(Double.valueOf(y6.q()));
                if (y6.f()) {
                    return;
                } else {
                    n = y6.n();
                }
            } while (n == this.f2392c);
            this.f2394e = n;
            return;
        }
        if (i10 != 2) {
            throw new C2354y0();
        }
        int C9 = y6.C();
        R(C9);
        int g8 = y6.g() + C9;
        do {
            interfaceC2344x0.add(Double.valueOf(y6.q()));
        } while (y6.g() < g8);
    }

    public void V(InterfaceC2344x0 interfaceC2344x0) {
        int n;
        Y y6 = (Y) this.f2391b;
        int i10 = this.f2392c & 7;
        if (i10 == 2) {
            int C9 = y6.C();
            Q(C9);
            int g8 = y6.g() + C9;
            do {
                interfaceC2344x0.add(Float.valueOf(y6.r()));
            } while (y6.g() < g8);
            return;
        }
        if (i10 != 5) {
            throw new C2354y0();
        }
        do {
            interfaceC2344x0.add(Float.valueOf(y6.r()));
            if (y6.f()) {
                return;
            } else {
                n = y6.n();
            }
        } while (n == this.f2392c);
        this.f2394e = n;
    }

    public void W(InterfaceC2344x0 interfaceC2344x0) {
        int n;
        int i10;
        Y y6 = (Y) this.f2391b;
        if (interfaceC2344x0 instanceof D0) {
            D0 d02 = (D0) interfaceC2344x0;
            int i11 = this.f2392c & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C2354y0();
                }
                int g8 = y6.g() + y6.C();
                do {
                    d02.t(y6.s());
                } while (y6.g() < g8);
                P(g8);
                return;
            }
            do {
                d02.t(y6.s());
                if (y6.f()) {
                    return;
                } else {
                    i10 = y6.n();
                }
            } while (i10 == this.f2392c);
        } else {
            int i12 = this.f2392c & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new C2354y0();
                }
                int g9 = y6.g() + y6.C();
                do {
                    interfaceC2344x0.add(Long.valueOf(y6.s()));
                } while (y6.g() < g9);
                P(g9);
                return;
            }
            do {
                interfaceC2344x0.add(Long.valueOf(y6.s()));
                if (y6.f()) {
                    return;
                } else {
                    n = y6.n();
                }
            } while (n == this.f2392c);
            i10 = n;
        }
        this.f2394e = i10;
    }

    public void a() {
        int i10;
        int i11;
        switch (this.f2390a) {
            case 0:
                int i12 = this.f2392c;
                P4.y.x(i12 >= 0 && (i12 < (i10 = this.f2394e) || (i12 == i10 && this.f2393d == 0)));
                break;
            default:
                int i13 = this.f2393d;
                P4.y.x(i13 >= 0 && (i13 < (i11 = this.f2392c) || (i13 == i11 && this.f2394e == 0)));
                break;
        }
    }

    public int b() {
        return ((this.f2394e - this.f2392c) * 8) - this.f2393d;
    }

    public void c() {
        if (this.f2393d == 0) {
            return;
        }
        this.f2393d = 0;
        this.f2392c++;
        a();
    }

    public boolean d(int i10) {
        int i11 = this.f2393d;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        int i14 = (this.f2394e + i10) - (i12 * 8);
        if (i14 > 7) {
            i13++;
            i14 -= 8;
        }
        while (true) {
            i11++;
            if (i11 > i13 || i13 >= this.f2392c) {
                break;
            }
            if (r(i11)) {
                i13++;
                i11 += 2;
            }
        }
        int i15 = this.f2392c;
        if (i13 >= i15) {
            return i13 == i15 && i14 == 0;
        }
        return true;
    }

    public boolean e() {
        int i10 = this.f2393d;
        int i11 = this.f2394e;
        int i12 = 0;
        while (this.f2393d < this.f2392c && !h()) {
            i12++;
        }
        boolean z5 = this.f2393d == this.f2392c;
        this.f2393d = i10;
        this.f2394e = i11;
        return !z5 && d((i12 * 2) + 1);
    }

    public int f() {
        P4.y.x(this.f2393d == 0);
        return this.f2392c;
    }

    public int g() {
        return (this.f2392c * 8) + this.f2393d;
    }

    public boolean h() {
        switch (this.f2390a) {
            case 0:
                boolean z5 = (((byte[]) this.f2391b)[this.f2392c] & (128 >> this.f2393d)) != 0;
                s();
                return z5;
            default:
                boolean z6 = (((byte[]) this.f2391b)[this.f2393d] & (128 >> this.f2394e)) != 0;
                s();
                return z6;
        }
    }

    public int i(int i10) {
        switch (this.f2390a) {
            case 0:
                if (i10 == 0) {
                    return 0;
                }
                this.f2393d += i10;
                int i11 = 0;
                while (true) {
                    int i12 = this.f2393d;
                    if (i12 <= 8) {
                        byte[] bArr = (byte[]) this.f2391b;
                        int i13 = this.f2392c;
                        int i14 = ((-1) >>> (32 - i10)) & (i11 | ((bArr[i13] & 255) >> (8 - i12)));
                        if (i12 == 8) {
                            this.f2393d = 0;
                            this.f2392c = i13 + 1;
                        }
                        a();
                        return i14;
                    }
                    int i15 = i12 - 8;
                    this.f2393d = i15;
                    byte[] bArr2 = (byte[]) this.f2391b;
                    int i16 = this.f2392c;
                    this.f2392c = i16 + 1;
                    i11 |= (bArr2[i16] & 255) << i15;
                }
            default:
                this.f2394e += i10;
                int i17 = 0;
                while (true) {
                    int i18 = this.f2394e;
                    if (i18 <= 8) {
                        byte[] bArr3 = (byte[]) this.f2391b;
                        int i19 = this.f2393d;
                        int i20 = ((-1) >>> (32 - i10)) & (i17 | ((bArr3[i19] & 255) >> (8 - i18)));
                        if (i18 == 8) {
                            this.f2394e = 0;
                            this.f2393d = i19 + (r(i19 + 1) ? 2 : 1);
                        }
                        a();
                        return i20;
                    }
                    int i21 = i18 - 8;
                    this.f2394e = i21;
                    byte[] bArr4 = (byte[]) this.f2391b;
                    int i22 = this.f2393d;
                    i17 |= (bArr4[i22] & 255) << i21;
                    if (!r(i22 + 1)) {
                        r3 = 1;
                    }
                    this.f2393d = i22 + r3;
                }
        }
    }

    public void j(int i10, byte[] bArr) {
        int i11 = i10 >> 3;
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr2 = (byte[]) this.f2391b;
            int i13 = this.f2392c;
            int i14 = i13 + 1;
            this.f2392c = i14;
            byte b7 = bArr2[i13];
            int i15 = this.f2393d;
            byte b8 = (byte) (b7 << i15);
            bArr[i12] = b8;
            bArr[i12] = (byte) (((255 & bArr2[i14]) >> (8 - i15)) | b8);
        }
        int i16 = i10 & 7;
        if (i16 == 0) {
            return;
        }
        byte b10 = (byte) (bArr[i11] & (255 >> i16));
        bArr[i11] = b10;
        int i17 = this.f2393d;
        if (i17 + i16 > 8) {
            byte[] bArr3 = (byte[]) this.f2391b;
            int i18 = this.f2392c;
            this.f2392c = i18 + 1;
            bArr[i11] = (byte) (b10 | ((bArr3[i18] & 255) << i17));
            this.f2393d = i17 - 8;
        }
        int i19 = this.f2393d + i16;
        this.f2393d = i19;
        byte[] bArr4 = (byte[]) this.f2391b;
        int i20 = this.f2392c;
        bArr[i11] = (byte) (((byte) (((255 & bArr4[i20]) >> (8 - i19)) << (8 - i16))) | bArr[i11]);
        if (i19 == 8) {
            this.f2393d = 0;
            this.f2392c = i20 + 1;
        }
        a();
    }

    public long k(int i10) {
        if (i10 <= 32) {
            int i11 = i(i10);
            String str = P.f2293a;
            return 4294967295L & i11;
        }
        int i12 = i(i10 - 32);
        int i13 = i(32);
        String str2 = P.f2293a;
        return (4294967295L & i13) | ((i12 & 4294967295L) << 32);
    }

    public void l(int i10, byte[] bArr) {
        P4.y.x(this.f2393d == 0);
        System.arraycopy((byte[]) this.f2391b, this.f2392c, bArr, 0, i10);
        this.f2392c += i10;
        a();
    }

    public int m() {
        int i10 = 0;
        while (!h()) {
            i10++;
        }
        return ((1 << i10) - 1) + (i10 > 0 ? i(i10) : 0);
    }

    public int n() {
        int m = m();
        return ((m + 1) / 2) * (m % 2 == 0 ? -1 : 1);
    }

    public void o(int i10, byte[] bArr) {
        this.f2391b = bArr;
        this.f2392c = 0;
        this.f2393d = 0;
        this.f2394e = i10;
    }

    public void p(y yVar) {
        o(yVar.f2401c, yVar.f2399a);
        q(yVar.f2400b * 8);
    }

    public void q(int i10) {
        int i11 = i10 / 8;
        this.f2392c = i11;
        this.f2393d = i10 - (i11 * 8);
        a();
    }

    public boolean r(int i10) {
        if (2 > i10 || i10 >= this.f2392c) {
            return false;
        }
        byte[] bArr = (byte[]) this.f2391b;
        return bArr[i10] == 3 && bArr[i10 + (-2)] == 0 && bArr[i10 - 1] == 0;
    }

    public void s() {
        switch (this.f2390a) {
            case 0:
                int i10 = this.f2393d + 1;
                this.f2393d = i10;
                if (i10 == 8) {
                    this.f2393d = 0;
                    this.f2392c++;
                }
                a();
                break;
            default:
                int i11 = this.f2394e + 1;
                this.f2394e = i11;
                if (i11 == 8) {
                    this.f2394e = 0;
                    int i12 = this.f2393d;
                    this.f2393d = i12 + (r(i12 + 1) ? 2 : 1);
                }
                a();
                break;
        }
    }

    public void t(int i10) {
        switch (this.f2390a) {
            case 0:
                int i11 = i10 / 8;
                int i12 = this.f2392c + i11;
                this.f2392c = i12;
                int i13 = (i10 - (i11 * 8)) + this.f2393d;
                this.f2393d = i13;
                if (i13 > 7) {
                    this.f2392c = i12 + 1;
                    this.f2393d = i13 - 8;
                }
                a();
                break;
            default:
                int i14 = this.f2393d;
                int i15 = i10 / 8;
                int i16 = i14 + i15;
                this.f2393d = i16;
                int i17 = (i10 - (i15 * 8)) + this.f2394e;
                this.f2394e = i17;
                if (i17 > 7) {
                    this.f2393d = i16 + 1;
                    this.f2394e = i17 - 8;
                }
                while (true) {
                    i14++;
                    if (i14 > this.f2393d) {
                        a();
                        break;
                    } else if (r(i14)) {
                        this.f2393d++;
                        i14 += 2;
                    }
                }
        }
    }

    public void u(int i10) {
        P4.y.x(this.f2393d == 0);
        this.f2392c += i10;
        a();
    }

    public void v(InterfaceC2344x0 interfaceC2344x0) {
        int n;
        int i10;
        Y y6 = (Y) this.f2391b;
        if (interfaceC2344x0 instanceof D0) {
            D0 d02 = (D0) interfaceC2344x0;
            int i11 = this.f2392c & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C2354y0();
                }
                int g8 = y6.g() + y6.C();
                do {
                    d02.t(y6.t());
                } while (y6.g() < g8);
                P(g8);
                return;
            }
            do {
                d02.t(y6.t());
                if (y6.f()) {
                    return;
                } else {
                    i10 = y6.n();
                }
            } while (i10 == this.f2392c);
        } else {
            int i12 = this.f2392c & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new C2354y0();
                }
                int g9 = y6.g() + y6.C();
                do {
                    interfaceC2344x0.add(Long.valueOf(y6.t()));
                } while (y6.g() < g9);
                P(g9);
                return;
            }
            do {
                interfaceC2344x0.add(Long.valueOf(y6.t()));
                if (y6.f()) {
                    return;
                } else {
                    n = y6.n();
                }
            } while (n == this.f2392c);
            i10 = n;
        }
        this.f2394e = i10;
    }

    public void w(InterfaceC2344x0 interfaceC2344x0) {
        int n;
        int i10;
        Y y6 = (Y) this.f2391b;
        if (interfaceC2344x0 instanceof C2255o0) {
            C2255o0 c2255o0 = (C2255o0) interfaceC2344x0;
            int i11 = this.f2392c & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C2354y0();
                }
                int g8 = y6.g() + y6.C();
                do {
                    c2255o0.s(y6.u());
                } while (y6.g() < g8);
                P(g8);
                return;
            }
            do {
                c2255o0.s(y6.u());
                if (y6.f()) {
                    return;
                } else {
                    i10 = y6.n();
                }
            } while (i10 == this.f2392c);
        } else {
            int i12 = this.f2392c & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new C2354y0();
                }
                int g9 = y6.g() + y6.C();
                do {
                    interfaceC2344x0.add(Integer.valueOf(y6.u()));
                } while (y6.g() < g9);
                P(g9);
                return;
            }
            do {
                interfaceC2344x0.add(Integer.valueOf(y6.u()));
                if (y6.f()) {
                    return;
                } else {
                    n = y6.n();
                }
            } while (n == this.f2392c);
            i10 = n;
        }
        this.f2394e = i10;
    }

    public void x(InterfaceC2344x0 interfaceC2344x0) {
        int n;
        int i10;
        Y y6 = (Y) this.f2391b;
        if (interfaceC2344x0 instanceof D0) {
            D0 d02 = (D0) interfaceC2344x0;
            int i11 = this.f2392c & 7;
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new C2354y0();
                }
                int C9 = y6.C();
                R(C9);
                int g8 = y6.g() + C9;
                do {
                    d02.t(y6.v());
                } while (y6.g() < g8);
                return;
            }
            do {
                d02.t(y6.v());
                if (y6.f()) {
                    return;
                } else {
                    i10 = y6.n();
                }
            } while (i10 == this.f2392c);
        } else {
            int i12 = this.f2392c & 7;
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new C2354y0();
                }
                int C10 = y6.C();
                R(C10);
                int g9 = y6.g() + C10;
                do {
                    interfaceC2344x0.add(Long.valueOf(y6.v()));
                } while (y6.g() < g9);
                return;
            }
            do {
                interfaceC2344x0.add(Long.valueOf(y6.v()));
                if (y6.f()) {
                    return;
                } else {
                    n = y6.n();
                }
            } while (n == this.f2392c);
            i10 = n;
        }
        this.f2394e = i10;
    }

    public void y(InterfaceC2344x0 interfaceC2344x0) {
        int n;
        int i10;
        Y y6 = (Y) this.f2391b;
        if (interfaceC2344x0 instanceof C2255o0) {
            C2255o0 c2255o0 = (C2255o0) interfaceC2344x0;
            int i11 = this.f2392c & 7;
            if (i11 == 2) {
                int C9 = y6.C();
                Q(C9);
                int g8 = y6.g() + C9;
                do {
                    c2255o0.s(y6.w());
                } while (y6.g() < g8);
                return;
            }
            if (i11 != 5) {
                throw new C2354y0();
            }
            do {
                c2255o0.s(y6.w());
                if (y6.f()) {
                    return;
                } else {
                    i10 = y6.n();
                }
            } while (i10 == this.f2392c);
        } else {
            int i12 = this.f2392c & 7;
            if (i12 == 2) {
                int C10 = y6.C();
                Q(C10);
                int g9 = y6.g() + C10;
                do {
                    interfaceC2344x0.add(Integer.valueOf(y6.w()));
                } while (y6.g() < g9);
                return;
            }
            if (i12 != 5) {
                throw new C2354y0();
            }
            do {
                interfaceC2344x0.add(Integer.valueOf(y6.w()));
                if (y6.f()) {
                    return;
                } else {
                    n = y6.n();
                }
            } while (n == this.f2392c);
            i10 = n;
        }
        this.f2394e = i10;
    }

    public void z(InterfaceC2344x0 interfaceC2344x0) {
        int n;
        Y y6 = (Y) this.f2391b;
        int i10 = this.f2392c & 7;
        if (i10 == 0) {
            do {
                interfaceC2344x0.add(Boolean.valueOf(y6.x()));
                if (y6.f()) {
                    return;
                } else {
                    n = y6.n();
                }
            } while (n == this.f2392c);
            this.f2394e = n;
            return;
        }
        if (i10 != 2) {
            throw new C2354y0();
        }
        int g8 = y6.g() + y6.C();
        do {
            interfaceC2344x0.add(Boolean.valueOf(y6.x()));
        } while (y6.g() < g8);
        P(g8);
    }

    public x() {
        this.f2390a = 0;
        this.f2391b = P.f2294b;
    }

    public x(int i10, int i11, byte[] bArr) {
        this.f2390a = 1;
        this.f2391b = bArr;
        this.f2393d = i10;
        this.f2392c = i11;
        this.f2394e = 0;
        a();
    }

    public x(int i10, byte[] bArr) {
        this.f2390a = 0;
        this.f2391b = bArr;
        this.f2394e = i10;
    }
}
