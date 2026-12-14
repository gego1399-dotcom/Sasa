package z2;

import android.util.Pair;

/* loaded from: classes.dex */
public abstract class Q {

    /* renamed from: a, reason: collision with root package name */
    public static final N f58806a = new N();

    static {
        C2.P.L(0);
        C2.P.L(1);
        C2.P.L(2);
    }

    public int a(boolean z5) {
        return p() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z5) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i10, O o3, P p10, int i11, boolean z5) {
        int i12 = f(i10, o3, false).f58785c;
        if (m(i12, p10, 0L).f58804o != i10) {
            return i10 + 1;
        }
        int e10 = e(i12, i11, z5);
        if (e10 == -1) {
            return -1;
        }
        return m(e10, p10, 0L).n;
    }

    public int e(int i10, int i11, boolean z5) {
        if (i11 == 0) {
            if (i10 == c(z5)) {
                return -1;
            }
            return i10 + 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == c(z5) ? a(z5) : i10 + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        int c2;
        if (this != obj) {
            if (obj instanceof Q) {
                Q q5 = (Q) obj;
                if (q5.o() == o() && q5.h() == h()) {
                    P p10 = new P();
                    O o3 = new O();
                    P p11 = new P();
                    O o10 = new O();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= o()) {
                            int i11 = 0;
                            while (true) {
                                if (i11 >= h()) {
                                    int a2 = a(true);
                                    if (a2 == q5.a(true) && (c2 = c(true)) == q5.c(true)) {
                                        while (a2 != c2) {
                                            int e10 = e(a2, 0, true);
                                            if (e10 == q5.e(a2, 0, true)) {
                                                a2 = e10;
                                            }
                                        }
                                    }
                                } else {
                                    if (!f(i11, o3, true).equals(q5.f(i11, o10, true))) {
                                        break;
                                    }
                                    i11++;
                                }
                            }
                        } else {
                            if (!m(i10, p10, 0L).equals(q5.m(i10, p11, 0L))) {
                                break;
                            }
                            i10++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract O f(int i10, O o3, boolean z5);

    public O g(Object obj, O o3) {
        return f(b(obj), o3, true);
    }

    public abstract int h();

    public int hashCode() {
        P p10 = new P();
        O o3 = new O();
        int o10 = o() + 217;
        for (int i10 = 0; i10 < o(); i10++) {
            o10 = (o10 * 31) + m(i10, p10, 0L).hashCode();
        }
        int h6 = h() + (o10 * 31);
        for (int i11 = 0; i11 < h(); i11++) {
            h6 = (h6 * 31) + f(i11, o3, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h6 = (h6 * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h6;
    }

    public final Pair i(P p10, O o3, int i10, long j10) {
        Pair j11 = j(p10, o3, i10, j10, 0L);
        j11.getClass();
        return j11;
    }

    public final Pair j(P p10, O o3, int i10, long j10, long j11) {
        P4.y.n(i10, o());
        m(i10, p10, j11);
        if (j10 == -9223372036854775807L) {
            j10 = p10.f58803l;
            if (j10 == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = p10.n;
        f(i11, o3, false);
        while (i11 < p10.f58804o && o3.f58787e != j10) {
            int i12 = i11 + 1;
            if (f(i12, o3, false).f58787e > j10) {
                break;
            }
            i11 = i12;
        }
        f(i11, o3, true);
        long j12 = j10 - o3.f58787e;
        long j13 = o3.f58786d;
        if (j13 != -9223372036854775807L) {
            j12 = Math.min(j12, j13 - 1);
        }
        long max = Math.max(0L, j12);
        Object obj = o3.f58784b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int k(int i10, int i11, boolean z5) {
        if (i11 == 0) {
            if (i10 == a(z5)) {
                return -1;
            }
            return i10 - 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == a(z5) ? c(z5) : i10 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object l(int i10);

    public abstract P m(int i10, P p10, long j10);

    public final void n(int i10, P p10) {
        m(i10, p10, 0L);
    }

    public abstract int o();

    public final boolean p() {
        return o() == 0;
    }
}
