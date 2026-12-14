package Qk;

import A.AbstractC0032a;
import g0.AbstractC3328c;

/* loaded from: classes4.dex */
public abstract class U {
    public abstract int a();

    public abstract AbstractC0744z b();

    public abstract boolean c();

    public abstract U d(Rk.f fVar);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u = (U) obj;
        return c() == u.c() && a() == u.a() && b().equals(u.b());
    }

    public final int hashCode() {
        int d7 = AbstractC3328c.d(a());
        if (c0.m(b())) {
            return (d7 * 31) + 19;
        }
        return (d7 * 31) + (c() ? 17 : b().hashCode());
    }

    public final String toString() {
        if (c()) {
            return "*";
        }
        if (a() == 1) {
            return b().toString();
        }
        return AbstractC0032a.p(a()) + " " + b();
    }
}
