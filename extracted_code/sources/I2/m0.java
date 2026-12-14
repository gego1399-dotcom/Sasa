package I2;

import android.os.SystemClock;
import c3.C1550C;
import java.util.List;

/* loaded from: classes.dex */
public final class m0 {
    public static final C1550C u = new C1550C(new Object());

    /* renamed from: a, reason: collision with root package name */
    public final z2.Q f7281a;

    /* renamed from: b, reason: collision with root package name */
    public final C1550C f7282b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7283c;

    /* renamed from: d, reason: collision with root package name */
    public final long f7284d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7285e;

    /* renamed from: f, reason: collision with root package name */
    public final C0493k f7286f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f7287g;

    /* renamed from: h, reason: collision with root package name */
    public final c3.n0 f7288h;

    /* renamed from: i, reason: collision with root package name */
    public final f3.x f7289i;

    /* renamed from: j, reason: collision with root package name */
    public final List f7290j;

    /* renamed from: k, reason: collision with root package name */
    public final C1550C f7291k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f7292l;
    public final int m;
    public final int n;

    /* renamed from: o, reason: collision with root package name */
    public final z2.H f7293o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f7294p;

    /* renamed from: q, reason: collision with root package name */
    public volatile long f7295q;

    /* renamed from: r, reason: collision with root package name */
    public volatile long f7296r;

    /* renamed from: s, reason: collision with root package name */
    public volatile long f7297s;

    /* renamed from: t, reason: collision with root package name */
    public volatile long f7298t;

    public m0(z2.Q q5, C1550C c1550c, long j10, long j11, int i10, C0493k c0493k, boolean z5, c3.n0 n0Var, f3.x xVar, List list, C1550C c1550c2, boolean z6, int i11, int i12, z2.H h6, long j12, long j13, long j14, long j15, boolean z10) {
        this.f7281a = q5;
        this.f7282b = c1550c;
        this.f7283c = j10;
        this.f7284d = j11;
        this.f7285e = i10;
        this.f7286f = c0493k;
        this.f7287g = z5;
        this.f7288h = n0Var;
        this.f7289i = xVar;
        this.f7290j = list;
        this.f7291k = c1550c2;
        this.f7292l = z6;
        this.m = i11;
        this.n = i12;
        this.f7293o = h6;
        this.f7295q = j12;
        this.f7296r = j13;
        this.f7297s = j14;
        this.f7298t = j15;
        this.f7294p = z10;
    }

    public static m0 k(f3.x xVar) {
        z2.N n = z2.Q.f58806a;
        c3.n0 n0Var = c3.n0.f23488d;
        hd.l0 l0Var = hd.l0.f46302e;
        z2.H h6 = z2.H.f58768d;
        C1550C c1550c = u;
        return new m0(n, c1550c, -9223372036854775807L, 0L, 1, null, false, n0Var, xVar, l0Var, c1550c, false, 1, 0, h6, 0L, 0L, 0L, 0L, false);
    }

    public final m0 a() {
        return new m0(this.f7281a, this.f7282b, this.f7283c, this.f7284d, this.f7285e, this.f7286f, this.f7287g, this.f7288h, this.f7289i, this.f7290j, this.f7291k, this.f7292l, this.m, this.n, this.f7293o, this.f7295q, this.f7296r, l(), SystemClock.elapsedRealtime(), this.f7294p);
    }

    public final m0 b(boolean z5) {
        return new m0(this.f7281a, this.f7282b, this.f7283c, this.f7284d, this.f7285e, this.f7286f, z5, this.f7288h, this.f7289i, this.f7290j, this.f7291k, this.f7292l, this.m, this.n, this.f7293o, this.f7295q, this.f7296r, this.f7297s, this.f7298t, this.f7294p);
    }

    public final m0 c(C1550C c1550c) {
        return new m0(this.f7281a, this.f7282b, this.f7283c, this.f7284d, this.f7285e, this.f7286f, this.f7287g, this.f7288h, this.f7289i, this.f7290j, c1550c, this.f7292l, this.m, this.n, this.f7293o, this.f7295q, this.f7296r, this.f7297s, this.f7298t, this.f7294p);
    }

    public final m0 d(C1550C c1550c, long j10, long j11, long j12, long j13, c3.n0 n0Var, f3.x xVar, List list) {
        return new m0(this.f7281a, c1550c, j11, j12, this.f7285e, this.f7286f, this.f7287g, n0Var, xVar, list, this.f7291k, this.f7292l, this.m, this.n, this.f7293o, this.f7295q, j13, j10, SystemClock.elapsedRealtime(), this.f7294p);
    }

    public final m0 e(int i10, int i11, boolean z5) {
        return new m0(this.f7281a, this.f7282b, this.f7283c, this.f7284d, this.f7285e, this.f7286f, this.f7287g, this.f7288h, this.f7289i, this.f7290j, this.f7291k, z5, i10, i11, this.f7293o, this.f7295q, this.f7296r, this.f7297s, this.f7298t, this.f7294p);
    }

    public final m0 f(C0493k c0493k) {
        return new m0(this.f7281a, this.f7282b, this.f7283c, this.f7284d, this.f7285e, c0493k, this.f7287g, this.f7288h, this.f7289i, this.f7290j, this.f7291k, this.f7292l, this.m, this.n, this.f7293o, this.f7295q, this.f7296r, this.f7297s, this.f7298t, this.f7294p);
    }

    public final m0 g(z2.H h6) {
        return new m0(this.f7281a, this.f7282b, this.f7283c, this.f7284d, this.f7285e, this.f7286f, this.f7287g, this.f7288h, this.f7289i, this.f7290j, this.f7291k, this.f7292l, this.m, this.n, h6, this.f7295q, this.f7296r, this.f7297s, this.f7298t, this.f7294p);
    }

    public final m0 h(int i10) {
        return new m0(this.f7281a, this.f7282b, this.f7283c, this.f7284d, i10, this.f7286f, this.f7287g, this.f7288h, this.f7289i, this.f7290j, this.f7291k, this.f7292l, this.m, this.n, this.f7293o, this.f7295q, this.f7296r, this.f7297s, this.f7298t, this.f7294p);
    }

    public final m0 i(boolean z5) {
        return new m0(this.f7281a, this.f7282b, this.f7283c, this.f7284d, this.f7285e, this.f7286f, this.f7287g, this.f7288h, this.f7289i, this.f7290j, this.f7291k, this.f7292l, this.m, this.n, this.f7293o, this.f7295q, this.f7296r, this.f7297s, this.f7298t, z5);
    }

    public final m0 j(z2.Q q5) {
        return new m0(q5, this.f7282b, this.f7283c, this.f7284d, this.f7285e, this.f7286f, this.f7287g, this.f7288h, this.f7289i, this.f7290j, this.f7291k, this.f7292l, this.m, this.n, this.f7293o, this.f7295q, this.f7296r, this.f7297s, this.f7298t, this.f7294p);
    }

    public final long l() {
        long j10;
        long j11;
        if (!m()) {
            return this.f7297s;
        }
        do {
            j10 = this.f7298t;
            j11 = this.f7297s;
        } while (j10 != this.f7298t);
        return C2.P.Q(C2.P.e0(j11) + ((long) ((SystemClock.elapsedRealtime() - j10) * this.f7293o.f58769a)));
    }

    public final boolean m() {
        return this.f7285e == 3 && this.f7292l && this.n == 0;
    }
}
