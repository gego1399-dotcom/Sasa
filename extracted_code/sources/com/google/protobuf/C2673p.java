package com.google.protobuf;

import java.util.List;

/* renamed from: com.google.protobuf.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2673p {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC2671o f33492a;

    /* renamed from: b, reason: collision with root package name */
    public int f33493b;

    /* renamed from: c, reason: collision with root package name */
    public int f33494c;

    /* renamed from: d, reason: collision with root package name */
    public int f33495d = 0;

    public C2673p(AbstractC2671o abstractC2671o) {
        V.a(abstractC2671o, "input");
        this.f33492a = abstractC2671o;
        abstractC2671o.f33490b = this;
    }

    public static void y(int i10) {
        if ((i10 & 3) != 0) {
            throw W.f();
        }
    }

    public static void z(int i10) {
        if ((i10 & 7) != 0) {
            throw W.f();
        }
    }

    public final int a() {
        int i10 = this.f33495d;
        if (i10 != 0) {
            this.f33493b = i10;
            this.f33495d = 0;
        } else {
            this.f33493b = this.f33492a.z();
        }
        int i11 = this.f33493b;
        if (i11 == 0 || i11 == this.f33494c) {
            return Integer.MAX_VALUE;
        }
        return B0.T(i11);
    }

    public final void b(Object obj, y0 y0Var, C2688x c2688x) {
        int i10 = this.f33494c;
        this.f33494c = B0.W(B0.T(this.f33493b), 4);
        try {
            y0Var.g(obj, this, c2688x);
            if (this.f33493b == this.f33494c) {
            } else {
                throw W.f();
            }
        } finally {
            this.f33494c = i10;
        }
    }

    public final void c(Object obj, y0 y0Var, C2688x c2688x) {
        AbstractC2671o abstractC2671o = this.f33492a;
        int A9 = abstractC2671o.A();
        if (abstractC2671o.f33489a >= 100) {
            throw new W("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int i10 = abstractC2671o.i(A9);
        abstractC2671o.f33489a++;
        y0Var.g(obj, this, c2688x);
        abstractC2671o.a(0);
        abstractC2671o.f33489a--;
        abstractC2671o.h(i10);
    }

    public final void d(List list) {
        int z5;
        int z6;
        boolean z10 = list instanceof C2653f;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (!z10) {
            int U10 = B0.U(this.f33493b);
            if (U10 == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC2671o.j()));
                    if (abstractC2671o.e()) {
                        return;
                    } else {
                        z5 = abstractC2671o.z();
                    }
                } while (z5 == this.f33493b);
                this.f33495d = z5;
                return;
            }
            if (U10 != 2) {
                throw W.c();
            }
            int d7 = abstractC2671o.d() + abstractC2671o.A();
            do {
                list.add(Boolean.valueOf(abstractC2671o.j()));
            } while (abstractC2671o.d() < d7);
            v(d7);
            return;
        }
        C2653f c2653f = (C2653f) list;
        int U11 = B0.U(this.f33493b);
        if (U11 == 0) {
            do {
                c2653f.n(abstractC2671o.j());
                if (abstractC2671o.e()) {
                    return;
                } else {
                    z6 = abstractC2671o.z();
                }
            } while (z6 == this.f33493b);
            this.f33495d = z6;
            return;
        }
        if (U11 != 2) {
            throw W.c();
        }
        int d8 = abstractC2671o.d() + abstractC2671o.A();
        do {
            c2653f.n(abstractC2671o.j());
        } while (abstractC2671o.d() < d8);
        v(d8);
    }

    public final AbstractC2663k e() {
        w(2);
        return this.f33492a.k();
    }

    public final void f(List list) {
        int z5;
        if (B0.U(this.f33493b) != 2) {
            throw W.c();
        }
        do {
            list.add(e());
            AbstractC2671o abstractC2671o = this.f33492a;
            if (abstractC2671o.e()) {
                return;
            } else {
                z5 = abstractC2671o.z();
            }
        } while (z5 == this.f33493b);
        this.f33495d = z5;
    }

    public final void g(List list) {
        int z5;
        int z6;
        boolean z10 = list instanceof C2682u;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (!z10) {
            int U10 = B0.U(this.f33493b);
            if (U10 == 1) {
                do {
                    list.add(Double.valueOf(abstractC2671o.l()));
                    if (abstractC2671o.e()) {
                        return;
                    } else {
                        z5 = abstractC2671o.z();
                    }
                } while (z5 == this.f33493b);
                this.f33495d = z5;
                return;
            }
            if (U10 != 2) {
                throw W.c();
            }
            int A9 = abstractC2671o.A();
            z(A9);
            int d7 = abstractC2671o.d() + A9;
            do {
                list.add(Double.valueOf(abstractC2671o.l()));
            } while (abstractC2671o.d() < d7);
            return;
        }
        C2682u c2682u = (C2682u) list;
        int U11 = B0.U(this.f33493b);
        if (U11 == 1) {
            do {
                c2682u.n(abstractC2671o.l());
                if (abstractC2671o.e()) {
                    return;
                } else {
                    z6 = abstractC2671o.z();
                }
            } while (z6 == this.f33493b);
            this.f33495d = z6;
            return;
        }
        if (U11 != 2) {
            throw W.c();
        }
        int A10 = abstractC2671o.A();
        z(A10);
        int d8 = abstractC2671o.d() + A10;
        do {
            c2682u.n(abstractC2671o.l());
        } while (abstractC2671o.d() < d8);
    }

    public final void h(List list) {
        int z5;
        int z6;
        boolean z10 = list instanceof K;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (!z10) {
            int U10 = B0.U(this.f33493b);
            if (U10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2671o.m()));
                    if (abstractC2671o.e()) {
                        return;
                    } else {
                        z5 = abstractC2671o.z();
                    }
                } while (z5 == this.f33493b);
                this.f33495d = z5;
                return;
            }
            if (U10 != 2) {
                throw W.c();
            }
            int d7 = abstractC2671o.d() + abstractC2671o.A();
            do {
                list.add(Integer.valueOf(abstractC2671o.m()));
            } while (abstractC2671o.d() < d7);
            v(d7);
            return;
        }
        K k10 = (K) list;
        int U11 = B0.U(this.f33493b);
        if (U11 == 0) {
            do {
                k10.n(abstractC2671o.m());
                if (abstractC2671o.e()) {
                    return;
                } else {
                    z6 = abstractC2671o.z();
                }
            } while (z6 == this.f33493b);
            this.f33495d = z6;
            return;
        }
        if (U11 != 2) {
            throw W.c();
        }
        int d8 = abstractC2671o.d() + abstractC2671o.A();
        do {
            k10.n(abstractC2671o.m());
        } while (abstractC2671o.d() < d8);
        v(d8);
    }

    public final Object i(V0 v02, Class cls, C2688x c2688x) {
        int ordinal = v02.ordinal();
        AbstractC2671o abstractC2671o = this.f33492a;
        switch (ordinal) {
            case 0:
                w(1);
                return Double.valueOf(abstractC2671o.l());
            case 1:
                w(5);
                return Float.valueOf(abstractC2671o.p());
            case 2:
                w(0);
                return Long.valueOf(abstractC2671o.r());
            case 3:
                w(0);
                return Long.valueOf(abstractC2671o.B());
            case 4:
                w(0);
                return Integer.valueOf(abstractC2671o.q());
            case 5:
                w(1);
                return Long.valueOf(abstractC2671o.o());
            case 6:
                w(5);
                return Integer.valueOf(abstractC2671o.n());
            case 7:
                w(0);
                return Boolean.valueOf(abstractC2671o.j());
            case 8:
                w(2);
                return abstractC2671o.y();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                w(2);
                y0 a2 = C2685v0.f33528c.a(cls);
                Object c2 = a2.c();
                c(c2, a2, c2688x);
                a2.a(c2);
                return c2;
            case 11:
                return e();
            case 12:
                w(0);
                return Integer.valueOf(abstractC2671o.A());
            case 13:
                w(0);
                return Integer.valueOf(abstractC2671o.m());
            case 14:
                w(5);
                return Integer.valueOf(abstractC2671o.t());
            case 15:
                w(1);
                return Long.valueOf(abstractC2671o.u());
            case 16:
                w(0);
                return Integer.valueOf(abstractC2671o.v());
            case 17:
                w(0);
                return Long.valueOf(abstractC2671o.w());
        }
    }

    public final void j(List list) {
        int z5;
        int z6;
        boolean z10 = list instanceof K;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (!z10) {
            int U10 = B0.U(this.f33493b);
            if (U10 == 2) {
                int A9 = abstractC2671o.A();
                y(A9);
                int d7 = abstractC2671o.d() + A9;
                do {
                    list.add(Integer.valueOf(abstractC2671o.n()));
                } while (abstractC2671o.d() < d7);
                return;
            }
            if (U10 != 5) {
                throw W.c();
            }
            do {
                list.add(Integer.valueOf(abstractC2671o.n()));
                if (abstractC2671o.e()) {
                    return;
                } else {
                    z5 = abstractC2671o.z();
                }
            } while (z5 == this.f33493b);
            this.f33495d = z5;
            return;
        }
        K k10 = (K) list;
        int U11 = B0.U(this.f33493b);
        if (U11 == 2) {
            int A10 = abstractC2671o.A();
            y(A10);
            int d8 = abstractC2671o.d() + A10;
            do {
                k10.n(abstractC2671o.n());
            } while (abstractC2671o.d() < d8);
            return;
        }
        if (U11 != 5) {
            throw W.c();
        }
        do {
            k10.n(abstractC2671o.n());
            if (abstractC2671o.e()) {
                return;
            } else {
                z6 = abstractC2671o.z();
            }
        } while (z6 == this.f33493b);
        this.f33495d = z6;
    }

    public final void k(List list) {
        int z5;
        int z6;
        boolean z10 = list instanceof C2650d0;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (!z10) {
            int U10 = B0.U(this.f33493b);
            if (U10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC2671o.o()));
                    if (abstractC2671o.e()) {
                        return;
                    } else {
                        z5 = abstractC2671o.z();
                    }
                } while (z5 == this.f33493b);
                this.f33495d = z5;
                return;
            }
            if (U10 != 2) {
                throw W.c();
            }
            int A9 = abstractC2671o.A();
            z(A9);
            int d7 = abstractC2671o.d() + A9;
            do {
                list.add(Long.valueOf(abstractC2671o.o()));
            } while (abstractC2671o.d() < d7);
            return;
        }
        C2650d0 c2650d0 = (C2650d0) list;
        int U11 = B0.U(this.f33493b);
        if (U11 == 1) {
            do {
                c2650d0.n(abstractC2671o.o());
                if (abstractC2671o.e()) {
                    return;
                } else {
                    z6 = abstractC2671o.z();
                }
            } while (z6 == this.f33493b);
            this.f33495d = z6;
            return;
        }
        if (U11 != 2) {
            throw W.c();
        }
        int A10 = abstractC2671o.A();
        z(A10);
        int d8 = abstractC2671o.d() + A10;
        do {
            c2650d0.n(abstractC2671o.o());
        } while (abstractC2671o.d() < d8);
    }

    public final void l(List list) {
        int z5;
        int z6;
        boolean z10 = list instanceof C;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (!z10) {
            int U10 = B0.U(this.f33493b);
            if (U10 == 2) {
                int A9 = abstractC2671o.A();
                y(A9);
                int d7 = abstractC2671o.d() + A9;
                do {
                    list.add(Float.valueOf(abstractC2671o.p()));
                } while (abstractC2671o.d() < d7);
                return;
            }
            if (U10 != 5) {
                throw W.c();
            }
            do {
                list.add(Float.valueOf(abstractC2671o.p()));
                if (abstractC2671o.e()) {
                    return;
                } else {
                    z5 = abstractC2671o.z();
                }
            } while (z5 == this.f33493b);
            this.f33495d = z5;
            return;
        }
        C c2 = (C) list;
        int U11 = B0.U(this.f33493b);
        if (U11 == 2) {
            int A10 = abstractC2671o.A();
            y(A10);
            int d8 = abstractC2671o.d() + A10;
            do {
                c2.n(abstractC2671o.p());
            } while (abstractC2671o.d() < d8);
            return;
        }
        if (U11 != 5) {
            throw W.c();
        }
        do {
            c2.n(abstractC2671o.p());
            if (abstractC2671o.e()) {
                return;
            } else {
                z6 = abstractC2671o.z();
            }
        } while (z6 == this.f33493b);
        this.f33495d = z6;
    }

    public final void m(List list) {
        int z5;
        int z6;
        boolean z10 = list instanceof K;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (!z10) {
            int U10 = B0.U(this.f33493b);
            if (U10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2671o.q()));
                    if (abstractC2671o.e()) {
                        return;
                    } else {
                        z5 = abstractC2671o.z();
                    }
                } while (z5 == this.f33493b);
                this.f33495d = z5;
                return;
            }
            if (U10 != 2) {
                throw W.c();
            }
            int d7 = abstractC2671o.d() + abstractC2671o.A();
            do {
                list.add(Integer.valueOf(abstractC2671o.q()));
            } while (abstractC2671o.d() < d7);
            v(d7);
            return;
        }
        K k10 = (K) list;
        int U11 = B0.U(this.f33493b);
        if (U11 == 0) {
            do {
                k10.n(abstractC2671o.q());
                if (abstractC2671o.e()) {
                    return;
                } else {
                    z6 = abstractC2671o.z();
                }
            } while (z6 == this.f33493b);
            this.f33495d = z6;
            return;
        }
        if (U11 != 2) {
            throw W.c();
        }
        int d8 = abstractC2671o.d() + abstractC2671o.A();
        do {
            k10.n(abstractC2671o.q());
        } while (abstractC2671o.d() < d8);
        v(d8);
    }

    public final void n(List list) {
        int z5;
        int z6;
        boolean z10 = list instanceof C2650d0;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (!z10) {
            int U10 = B0.U(this.f33493b);
            if (U10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC2671o.r()));
                    if (abstractC2671o.e()) {
                        return;
                    } else {
                        z5 = abstractC2671o.z();
                    }
                } while (z5 == this.f33493b);
                this.f33495d = z5;
                return;
            }
            if (U10 != 2) {
                throw W.c();
            }
            int d7 = abstractC2671o.d() + abstractC2671o.A();
            do {
                list.add(Long.valueOf(abstractC2671o.r()));
            } while (abstractC2671o.d() < d7);
            v(d7);
            return;
        }
        C2650d0 c2650d0 = (C2650d0) list;
        int U11 = B0.U(this.f33493b);
        if (U11 == 0) {
            do {
                c2650d0.n(abstractC2671o.r());
                if (abstractC2671o.e()) {
                    return;
                } else {
                    z6 = abstractC2671o.z();
                }
            } while (z6 == this.f33493b);
            this.f33495d = z6;
            return;
        }
        if (U11 != 2) {
            throw W.c();
        }
        int d8 = abstractC2671o.d() + abstractC2671o.A();
        do {
            c2650d0.n(abstractC2671o.r());
        } while (abstractC2671o.d() < d8);
        v(d8);
    }

    public final void o(List list) {
        int z5;
        int z6;
        boolean z10 = list instanceof K;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (!z10) {
            int U10 = B0.U(this.f33493b);
            if (U10 == 2) {
                int A9 = abstractC2671o.A();
                y(A9);
                int d7 = abstractC2671o.d() + A9;
                do {
                    list.add(Integer.valueOf(abstractC2671o.t()));
                } while (abstractC2671o.d() < d7);
                return;
            }
            if (U10 != 5) {
                throw W.c();
            }
            do {
                list.add(Integer.valueOf(abstractC2671o.t()));
                if (abstractC2671o.e()) {
                    return;
                } else {
                    z5 = abstractC2671o.z();
                }
            } while (z5 == this.f33493b);
            this.f33495d = z5;
            return;
        }
        K k10 = (K) list;
        int U11 = B0.U(this.f33493b);
        if (U11 == 2) {
            int A10 = abstractC2671o.A();
            y(A10);
            int d8 = abstractC2671o.d() + A10;
            do {
                k10.n(abstractC2671o.t());
            } while (abstractC2671o.d() < d8);
            return;
        }
        if (U11 != 5) {
            throw W.c();
        }
        do {
            k10.n(abstractC2671o.t());
            if (abstractC2671o.e()) {
                return;
            } else {
                z6 = abstractC2671o.z();
            }
        } while (z6 == this.f33493b);
        this.f33495d = z6;
    }

    public final void p(List list) {
        int z5;
        int z6;
        boolean z10 = list instanceof C2650d0;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (!z10) {
            int U10 = B0.U(this.f33493b);
            if (U10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC2671o.u()));
                    if (abstractC2671o.e()) {
                        return;
                    } else {
                        z5 = abstractC2671o.z();
                    }
                } while (z5 == this.f33493b);
                this.f33495d = z5;
                return;
            }
            if (U10 != 2) {
                throw W.c();
            }
            int A9 = abstractC2671o.A();
            z(A9);
            int d7 = abstractC2671o.d() + A9;
            do {
                list.add(Long.valueOf(abstractC2671o.u()));
            } while (abstractC2671o.d() < d7);
            return;
        }
        C2650d0 c2650d0 = (C2650d0) list;
        int U11 = B0.U(this.f33493b);
        if (U11 == 1) {
            do {
                c2650d0.n(abstractC2671o.u());
                if (abstractC2671o.e()) {
                    return;
                } else {
                    z6 = abstractC2671o.z();
                }
            } while (z6 == this.f33493b);
            this.f33495d = z6;
            return;
        }
        if (U11 != 2) {
            throw W.c();
        }
        int A10 = abstractC2671o.A();
        z(A10);
        int d8 = abstractC2671o.d() + A10;
        do {
            c2650d0.n(abstractC2671o.u());
        } while (abstractC2671o.d() < d8);
    }

    public final void q(List list) {
        int z5;
        int z6;
        boolean z10 = list instanceof K;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (!z10) {
            int U10 = B0.U(this.f33493b);
            if (U10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2671o.v()));
                    if (abstractC2671o.e()) {
                        return;
                    } else {
                        z5 = abstractC2671o.z();
                    }
                } while (z5 == this.f33493b);
                this.f33495d = z5;
                return;
            }
            if (U10 != 2) {
                throw W.c();
            }
            int d7 = abstractC2671o.d() + abstractC2671o.A();
            do {
                list.add(Integer.valueOf(abstractC2671o.v()));
            } while (abstractC2671o.d() < d7);
            v(d7);
            return;
        }
        K k10 = (K) list;
        int U11 = B0.U(this.f33493b);
        if (U11 == 0) {
            do {
                k10.n(abstractC2671o.v());
                if (abstractC2671o.e()) {
                    return;
                } else {
                    z6 = abstractC2671o.z();
                }
            } while (z6 == this.f33493b);
            this.f33495d = z6;
            return;
        }
        if (U11 != 2) {
            throw W.c();
        }
        int d8 = abstractC2671o.d() + abstractC2671o.A();
        do {
            k10.n(abstractC2671o.v());
        } while (abstractC2671o.d() < d8);
        v(d8);
    }

    public final void r(List list) {
        int z5;
        int z6;
        boolean z10 = list instanceof C2650d0;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (!z10) {
            int U10 = B0.U(this.f33493b);
            if (U10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC2671o.w()));
                    if (abstractC2671o.e()) {
                        return;
                    } else {
                        z5 = abstractC2671o.z();
                    }
                } while (z5 == this.f33493b);
                this.f33495d = z5;
                return;
            }
            if (U10 != 2) {
                throw W.c();
            }
            int d7 = abstractC2671o.d() + abstractC2671o.A();
            do {
                list.add(Long.valueOf(abstractC2671o.w()));
            } while (abstractC2671o.d() < d7);
            v(d7);
            return;
        }
        C2650d0 c2650d0 = (C2650d0) list;
        int U11 = B0.U(this.f33493b);
        if (U11 == 0) {
            do {
                c2650d0.n(abstractC2671o.w());
                if (abstractC2671o.e()) {
                    return;
                } else {
                    z6 = abstractC2671o.z();
                }
            } while (z6 == this.f33493b);
            this.f33495d = z6;
            return;
        }
        if (U11 != 2) {
            throw W.c();
        }
        int d8 = abstractC2671o.d() + abstractC2671o.A();
        do {
            c2650d0.n(abstractC2671o.w());
        } while (abstractC2671o.d() < d8);
        v(d8);
    }

    public final void s(List list, boolean z5) {
        String x10;
        int z6;
        int z10;
        if (B0.U(this.f33493b) != 2) {
            throw W.c();
        }
        boolean z11 = list instanceof Z;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (z11 && !z5) {
            Z z12 = (Z) list;
            do {
                z12.p(e());
                if (abstractC2671o.e()) {
                    return;
                } else {
                    z10 = abstractC2671o.z();
                }
            } while (z10 == this.f33493b);
            this.f33495d = z10;
            return;
        }
        do {
            if (z5) {
                w(2);
                x10 = abstractC2671o.y();
            } else {
                w(2);
                x10 = abstractC2671o.x();
            }
            list.add(x10);
            if (abstractC2671o.e()) {
                return;
            } else {
                z6 = abstractC2671o.z();
            }
        } while (z6 == this.f33493b);
        this.f33495d = z6;
    }

    public final void t(List list) {
        int z5;
        int z6;
        boolean z10 = list instanceof K;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (!z10) {
            int U10 = B0.U(this.f33493b);
            if (U10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2671o.A()));
                    if (abstractC2671o.e()) {
                        return;
                    } else {
                        z5 = abstractC2671o.z();
                    }
                } while (z5 == this.f33493b);
                this.f33495d = z5;
                return;
            }
            if (U10 != 2) {
                throw W.c();
            }
            int d7 = abstractC2671o.d() + abstractC2671o.A();
            do {
                list.add(Integer.valueOf(abstractC2671o.A()));
            } while (abstractC2671o.d() < d7);
            v(d7);
            return;
        }
        K k10 = (K) list;
        int U11 = B0.U(this.f33493b);
        if (U11 == 0) {
            do {
                k10.n(abstractC2671o.A());
                if (abstractC2671o.e()) {
                    return;
                } else {
                    z6 = abstractC2671o.z();
                }
            } while (z6 == this.f33493b);
            this.f33495d = z6;
            return;
        }
        if (U11 != 2) {
            throw W.c();
        }
        int d8 = abstractC2671o.d() + abstractC2671o.A();
        do {
            k10.n(abstractC2671o.A());
        } while (abstractC2671o.d() < d8);
        v(d8);
    }

    public final void u(List list) {
        int z5;
        int z6;
        boolean z10 = list instanceof C2650d0;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (!z10) {
            int U10 = B0.U(this.f33493b);
            if (U10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC2671o.B()));
                    if (abstractC2671o.e()) {
                        return;
                    } else {
                        z5 = abstractC2671o.z();
                    }
                } while (z5 == this.f33493b);
                this.f33495d = z5;
                return;
            }
            if (U10 != 2) {
                throw W.c();
            }
            int d7 = abstractC2671o.d() + abstractC2671o.A();
            do {
                list.add(Long.valueOf(abstractC2671o.B()));
            } while (abstractC2671o.d() < d7);
            v(d7);
            return;
        }
        C2650d0 c2650d0 = (C2650d0) list;
        int U11 = B0.U(this.f33493b);
        if (U11 == 0) {
            do {
                c2650d0.n(abstractC2671o.B());
                if (abstractC2671o.e()) {
                    return;
                } else {
                    z6 = abstractC2671o.z();
                }
            } while (z6 == this.f33493b);
            this.f33495d = z6;
            return;
        }
        if (U11 != 2) {
            throw W.c();
        }
        int d8 = abstractC2671o.d() + abstractC2671o.A();
        do {
            c2650d0.n(abstractC2671o.B());
        } while (abstractC2671o.d() < d8);
        v(d8);
    }

    public final void v(int i10) {
        if (this.f33492a.d() != i10) {
            throw W.g();
        }
    }

    public final void w(int i10) {
        if (B0.U(this.f33493b) != i10) {
            throw W.c();
        }
    }

    public final boolean x() {
        int i10;
        AbstractC2671o abstractC2671o = this.f33492a;
        if (abstractC2671o.e() || (i10 = this.f33493b) == this.f33494c) {
            return false;
        }
        return abstractC2671o.C(i10);
    }
}
