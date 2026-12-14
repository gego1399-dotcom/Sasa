package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* renamed from: androidx.datastore.preferences.protobuf.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1277k {

    /* renamed from: a, reason: collision with root package name */
    public final Bd.f f21295a;

    /* renamed from: b, reason: collision with root package name */
    public int f21296b;

    /* renamed from: c, reason: collision with root package name */
    public int f21297c;

    /* renamed from: d, reason: collision with root package name */
    public int f21298d = 0;

    public C1277k(Bd.f fVar) {
        Charset charset = B.f21200a;
        this.f21295a = fVar;
        fVar.f1953b = this;
    }

    public static void y(int i10) {
        if ((i10 & 3) != 0) {
            throw new C("Failed to parse the message.");
        }
    }

    public static void z(int i10) {
        if ((i10 & 7) != 0) {
            throw new C("Failed to parse the message.");
        }
    }

    public final int a() {
        int i10 = this.f21298d;
        if (i10 != 0) {
            this.f21296b = i10;
            this.f21298d = 0;
        } else {
            this.f21296b = this.f21295a.u();
        }
        int i11 = this.f21296b;
        if (i11 == 0 || i11 == this.f21297c) {
            return Integer.MAX_VALUE;
        }
        return i11 >>> 3;
    }

    public final void b(Object obj, a0 a0Var, C1282p c1282p) {
        int i10 = this.f21297c;
        this.f21297c = ((this.f21296b >>> 3) << 3) | 4;
        try {
            a0Var.f(obj, this, c1282p);
            if (this.f21296b == this.f21297c) {
            } else {
                throw new C("Failed to parse the message.");
            }
        } finally {
            this.f21297c = i10;
        }
    }

    public final void c(Object obj, a0 a0Var, C1282p c1282p) {
        Bd.f fVar = this.f21295a;
        int v10 = fVar.v();
        if (fVar.f1952a >= 100) {
            throw new C("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int e10 = fVar.e(v10);
        fVar.f1952a++;
        a0Var.f(obj, this, c1282p);
        fVar.a(0);
        fVar.f1952a--;
        fVar.d(e10);
    }

    public final void d(A a2) {
        int u;
        int i10 = this.f21296b & 7;
        Bd.f fVar = this.f21295a;
        if (i10 == 0) {
            do {
                a2.add(Boolean.valueOf(fVar.f()));
                if (fVar.c()) {
                    return;
                } else {
                    u = fVar.u();
                }
            } while (u == this.f21296b);
            this.f21298d = u;
            return;
        }
        if (i10 != 2) {
            throw C.b();
        }
        int b7 = fVar.b() + fVar.v();
        do {
            a2.add(Boolean.valueOf(fVar.f()));
        } while (fVar.b() < b7);
        v(b7);
    }

    public final C1273g e() {
        w(2);
        return this.f21295a.g();
    }

    public final void f(A a2) {
        int u;
        if ((this.f21296b & 7) != 2) {
            throw C.b();
        }
        do {
            a2.add(e());
            Bd.f fVar = this.f21295a;
            if (fVar.c()) {
                return;
            } else {
                u = fVar.u();
            }
        } while (u == this.f21296b);
        this.f21298d = u;
    }

    public final void g(A a2) {
        int u;
        int i10 = this.f21296b & 7;
        Bd.f fVar = this.f21295a;
        if (i10 == 1) {
            do {
                a2.add(Double.valueOf(fVar.h()));
                if (fVar.c()) {
                    return;
                } else {
                    u = fVar.u();
                }
            } while (u == this.f21296b);
            this.f21298d = u;
            return;
        }
        if (i10 != 2) {
            throw C.b();
        }
        int v10 = fVar.v();
        z(v10);
        int b7 = fVar.b() + v10;
        do {
            a2.add(Double.valueOf(fVar.h()));
        } while (fVar.b() < b7);
    }

    public final void h(A a2) {
        int u;
        int i10 = this.f21296b & 7;
        Bd.f fVar = this.f21295a;
        if (i10 == 0) {
            do {
                a2.add(Integer.valueOf(fVar.i()));
                if (fVar.c()) {
                    return;
                } else {
                    u = fVar.u();
                }
            } while (u == this.f21296b);
            this.f21298d = u;
            return;
        }
        if (i10 != 2) {
            throw C.b();
        }
        int b7 = fVar.b() + fVar.v();
        do {
            a2.add(Integer.valueOf(fVar.i()));
        } while (fVar.b() < b7);
        v(b7);
    }

    public final Object i(v0 v0Var, Class cls, C1282p c1282p) {
        int ordinal = v0Var.ordinal();
        Bd.f fVar = this.f21295a;
        switch (ordinal) {
            case 0:
                w(1);
                return Double.valueOf(fVar.h());
            case 1:
                w(5);
                return Float.valueOf(fVar.l());
            case 2:
                w(0);
                return Long.valueOf(fVar.n());
            case 3:
                w(0);
                return Long.valueOf(fVar.w());
            case 4:
                w(0);
                return Integer.valueOf(fVar.m());
            case 5:
                w(1);
                return Long.valueOf(fVar.k());
            case 6:
                w(5);
                return Integer.valueOf(fVar.j());
            case 7:
                w(0);
                return Boolean.valueOf(fVar.f());
            case 8:
                w(2);
                return fVar.t();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                w(2);
                a0 a2 = X.f21243c.a(cls);
                AbstractC1290y c2 = a2.c();
                c(c2, a2, c1282p);
                a2.a(c2);
                return c2;
            case 11:
                return e();
            case 12:
                w(0);
                return Integer.valueOf(fVar.v());
            case 13:
                w(0);
                return Integer.valueOf(fVar.i());
            case 14:
                w(5);
                return Integer.valueOf(fVar.o());
            case 15:
                w(1);
                return Long.valueOf(fVar.p());
            case 16:
                w(0);
                return Integer.valueOf(fVar.q());
            case 17:
                w(0);
                return Long.valueOf(fVar.r());
        }
    }

    public final void j(A a2) {
        int u;
        int i10 = this.f21296b & 7;
        Bd.f fVar = this.f21295a;
        if (i10 == 2) {
            int v10 = fVar.v();
            y(v10);
            int b7 = fVar.b() + v10;
            do {
                a2.add(Integer.valueOf(fVar.j()));
            } while (fVar.b() < b7);
            return;
        }
        if (i10 != 5) {
            throw C.b();
        }
        do {
            a2.add(Integer.valueOf(fVar.j()));
            if (fVar.c()) {
                return;
            } else {
                u = fVar.u();
            }
        } while (u == this.f21296b);
        this.f21298d = u;
    }

    public final void k(A a2) {
        int u;
        int i10 = this.f21296b & 7;
        Bd.f fVar = this.f21295a;
        if (i10 == 1) {
            do {
                a2.add(Long.valueOf(fVar.k()));
                if (fVar.c()) {
                    return;
                } else {
                    u = fVar.u();
                }
            } while (u == this.f21296b);
            this.f21298d = u;
            return;
        }
        if (i10 != 2) {
            throw C.b();
        }
        int v10 = fVar.v();
        z(v10);
        int b7 = fVar.b() + v10;
        do {
            a2.add(Long.valueOf(fVar.k()));
        } while (fVar.b() < b7);
    }

    public final void l(A a2) {
        int u;
        int i10 = this.f21296b & 7;
        Bd.f fVar = this.f21295a;
        if (i10 == 2) {
            int v10 = fVar.v();
            y(v10);
            int b7 = fVar.b() + v10;
            do {
                a2.add(Float.valueOf(fVar.l()));
            } while (fVar.b() < b7);
            return;
        }
        if (i10 != 5) {
            throw C.b();
        }
        do {
            a2.add(Float.valueOf(fVar.l()));
            if (fVar.c()) {
                return;
            } else {
                u = fVar.u();
            }
        } while (u == this.f21296b);
        this.f21298d = u;
    }

    public final void m(A a2) {
        int u;
        int i10 = this.f21296b & 7;
        Bd.f fVar = this.f21295a;
        if (i10 == 0) {
            do {
                a2.add(Integer.valueOf(fVar.m()));
                if (fVar.c()) {
                    return;
                } else {
                    u = fVar.u();
                }
            } while (u == this.f21296b);
            this.f21298d = u;
            return;
        }
        if (i10 != 2) {
            throw C.b();
        }
        int b7 = fVar.b() + fVar.v();
        do {
            a2.add(Integer.valueOf(fVar.m()));
        } while (fVar.b() < b7);
        v(b7);
    }

    public final void n(A a2) {
        int u;
        int i10 = this.f21296b & 7;
        Bd.f fVar = this.f21295a;
        if (i10 == 0) {
            do {
                a2.add(Long.valueOf(fVar.n()));
                if (fVar.c()) {
                    return;
                } else {
                    u = fVar.u();
                }
            } while (u == this.f21296b);
            this.f21298d = u;
            return;
        }
        if (i10 != 2) {
            throw C.b();
        }
        int b7 = fVar.b() + fVar.v();
        do {
            a2.add(Long.valueOf(fVar.n()));
        } while (fVar.b() < b7);
        v(b7);
    }

    public final void o(A a2) {
        int u;
        int i10 = this.f21296b & 7;
        Bd.f fVar = this.f21295a;
        if (i10 == 2) {
            int v10 = fVar.v();
            y(v10);
            int b7 = fVar.b() + v10;
            do {
                a2.add(Integer.valueOf(fVar.o()));
            } while (fVar.b() < b7);
            return;
        }
        if (i10 != 5) {
            throw C.b();
        }
        do {
            a2.add(Integer.valueOf(fVar.o()));
            if (fVar.c()) {
                return;
            } else {
                u = fVar.u();
            }
        } while (u == this.f21296b);
        this.f21298d = u;
    }

    public final void p(A a2) {
        int u;
        int i10 = this.f21296b & 7;
        Bd.f fVar = this.f21295a;
        if (i10 == 1) {
            do {
                a2.add(Long.valueOf(fVar.p()));
                if (fVar.c()) {
                    return;
                } else {
                    u = fVar.u();
                }
            } while (u == this.f21296b);
            this.f21298d = u;
            return;
        }
        if (i10 != 2) {
            throw C.b();
        }
        int v10 = fVar.v();
        z(v10);
        int b7 = fVar.b() + v10;
        do {
            a2.add(Long.valueOf(fVar.p()));
        } while (fVar.b() < b7);
    }

    public final void q(A a2) {
        int u;
        int i10 = this.f21296b & 7;
        Bd.f fVar = this.f21295a;
        if (i10 == 0) {
            do {
                a2.add(Integer.valueOf(fVar.q()));
                if (fVar.c()) {
                    return;
                } else {
                    u = fVar.u();
                }
            } while (u == this.f21296b);
            this.f21298d = u;
            return;
        }
        if (i10 != 2) {
            throw C.b();
        }
        int b7 = fVar.b() + fVar.v();
        do {
            a2.add(Integer.valueOf(fVar.q()));
        } while (fVar.b() < b7);
        v(b7);
    }

    public final void r(A a2) {
        int u;
        int i10 = this.f21296b & 7;
        Bd.f fVar = this.f21295a;
        if (i10 == 0) {
            do {
                a2.add(Long.valueOf(fVar.r()));
                if (fVar.c()) {
                    return;
                } else {
                    u = fVar.u();
                }
            } while (u == this.f21296b);
            this.f21298d = u;
            return;
        }
        if (i10 != 2) {
            throw C.b();
        }
        int b7 = fVar.b() + fVar.v();
        do {
            a2.add(Long.valueOf(fVar.r()));
        } while (fVar.b() < b7);
        v(b7);
    }

    public final void s(A a2, boolean z5) {
        String s6;
        int u;
        if ((this.f21296b & 7) != 2) {
            throw C.b();
        }
        do {
            Bd.f fVar = this.f21295a;
            if (z5) {
                w(2);
                s6 = fVar.t();
            } else {
                w(2);
                s6 = fVar.s();
            }
            a2.add(s6);
            if (fVar.c()) {
                return;
            } else {
                u = fVar.u();
            }
        } while (u == this.f21296b);
        this.f21298d = u;
    }

    public final void t(A a2) {
        int u;
        int i10 = this.f21296b & 7;
        Bd.f fVar = this.f21295a;
        if (i10 == 0) {
            do {
                a2.add(Integer.valueOf(fVar.v()));
                if (fVar.c()) {
                    return;
                } else {
                    u = fVar.u();
                }
            } while (u == this.f21296b);
            this.f21298d = u;
            return;
        }
        if (i10 != 2) {
            throw C.b();
        }
        int b7 = fVar.b() + fVar.v();
        do {
            a2.add(Integer.valueOf(fVar.v()));
        } while (fVar.b() < b7);
        v(b7);
    }

    public final void u(A a2) {
        int u;
        int i10 = this.f21296b & 7;
        Bd.f fVar = this.f21295a;
        if (i10 == 0) {
            do {
                a2.add(Long.valueOf(fVar.w()));
                if (fVar.c()) {
                    return;
                } else {
                    u = fVar.u();
                }
            } while (u == this.f21296b);
            this.f21298d = u;
            return;
        }
        if (i10 != 2) {
            throw C.b();
        }
        int b7 = fVar.b() + fVar.v();
        do {
            a2.add(Long.valueOf(fVar.w()));
        } while (fVar.b() < b7);
        v(b7);
    }

    public final void v(int i10) {
        if (this.f21295a.b() != i10) {
            throw C.e();
        }
    }

    public final void w(int i10) {
        if ((this.f21296b & 7) != i10) {
            throw C.b();
        }
    }

    public final boolean x() {
        int i10;
        Bd.f fVar = this.f21295a;
        if (fVar.c() || (i10 = this.f21296b) == this.f21297c) {
            return false;
        }
        return fVar.x(i10);
    }
}
