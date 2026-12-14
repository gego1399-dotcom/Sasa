package z2;

import hd.l0;

/* loaded from: classes.dex */
public final class Y {

    /* renamed from: b, reason: collision with root package name */
    public static final Y f58860b;

    /* renamed from: a, reason: collision with root package name */
    public final hd.J f58861a;

    static {
        hd.F f6 = hd.J.f46228b;
        f58860b = new Y(l0.f46302e);
        C2.P.L(0);
    }

    public Y(l0 l0Var) {
        this.f58861a = hd.J.D(l0Var);
    }

    public final boolean a(int i10) {
        int i11 = 0;
        while (true) {
            hd.J j10 = this.f58861a;
            if (i11 >= j10.size()) {
                return false;
            }
            X x10 = (X) j10.get(i11);
            if (x10.d() && x10.c() == i10) {
                return true;
            }
            i11++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Y.class != obj.getClass()) {
            return false;
        }
        return this.f58861a.equals(((Y) obj).f58861a);
    }

    public final int hashCode() {
        return this.f58861a.hashCode();
    }
}
