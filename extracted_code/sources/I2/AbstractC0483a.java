package I2;

import c3.C1550C;
import z2.C5387m;

/* renamed from: I2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0483a implements o0 {

    /* renamed from: b, reason: collision with root package name */
    public final int f7136b;

    /* renamed from: d, reason: collision with root package name */
    public s0 f7138d;

    /* renamed from: e, reason: collision with root package name */
    public int f7139e;

    /* renamed from: f, reason: collision with root package name */
    public J2.i f7140f;

    /* renamed from: g, reason: collision with root package name */
    public C2.I f7141g;

    /* renamed from: h, reason: collision with root package name */
    public int f7142h;

    /* renamed from: i, reason: collision with root package name */
    public c3.e0 f7143i;

    /* renamed from: j, reason: collision with root package name */
    public androidx.media3.common.b[] f7144j;

    /* renamed from: k, reason: collision with root package name */
    public long f7145k;

    /* renamed from: l, reason: collision with root package name */
    public long f7146l;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f7147o;

    /* renamed from: q, reason: collision with root package name */
    public C1550C f7149q;

    /* renamed from: r, reason: collision with root package name */
    public f3.q f7150r;

    /* renamed from: a, reason: collision with root package name */
    public final Object f7135a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f7137c = new io.sentry.internal.debugmeta.b(10);
    public long m = Long.MIN_VALUE;

    /* renamed from: p, reason: collision with root package name */
    public z2.Q f7148p = z2.Q.f58806a;

    public AbstractC0483a(int i10) {
        this.f7136b = i10;
    }

    public static int f(int i10, int i11, int i12, int i13) {
        return i10 | i11 | i12 | 128 | i13;
    }

    public static boolean n(int i10, boolean z5) {
        int i11 = i10 & 7;
        if (i11 != 4) {
            return z5 && i11 == 3;
        }
        return true;
    }

    public final void A(androidx.media3.common.b[] bVarArr, c3.e0 e0Var, long j10, long j11, C1550C c1550c) {
        P4.y.x(!this.n);
        this.f7143i = e0Var;
        this.f7149q = c1550c;
        if (this.m == Long.MIN_VALUE) {
            this.m = j10;
        }
        this.f7144j = bVarArr;
        this.f7145k = j11;
        w(bVarArr, j10, j11, c1550c);
    }

    public final void B(long j10, boolean z5, boolean z6) {
        this.n = false;
        this.f7146l = j10;
        this.m = j10;
        if (!z6) {
            c3.e0 e0Var = this.f7143i;
            e0Var.getClass();
            z6 = e0Var.m(j10 - this.f7145k) != 0;
        }
        r(j10, z5, z6);
    }

    public void C(float f6, float f10) {
    }

    public abstract int D(androidx.media3.common.b bVar);

    public int E() {
        return 0;
    }

    public boolean F(long j10) {
        return false;
    }

    @Override // I2.o0
    public void b(int i10, Object obj) {
    }

    public final C0493k g(Exception exc, androidx.media3.common.b bVar, boolean z5, int i10) {
        int i11;
        if (bVar != null && !this.f7147o) {
            this.f7147o = true;
            try {
                i11 = D(bVar) & 7;
            } catch (C0493k unused) {
            } finally {
                this.f7147o = false;
            }
            return C0493k.b(exc, k(), this.f7139e, bVar, i11, this.f7149q, z5, i10);
        }
        i11 = 4;
        return C0493k.b(exc, k(), this.f7139e, bVar, i11, this.f7149q, z5, i10);
    }

    public void h() {
    }

    public long i(long j10, long j11) {
        if (this.f7142h == 1) {
            return (o() || m()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public X j() {
        return null;
    }

    public abstract String k();

    public final boolean l() {
        return this.m == Long.MIN_VALUE;
    }

    public abstract boolean m();

    public abstract boolean o();

    public abstract void p();

    public void q(boolean z5, boolean z6) {
    }

    public abstract void r(long j10, boolean z5, boolean z6);

    public void s() {
    }

    public void t() {
    }

    public void u() {
    }

    public void v() {
    }

    public void w(androidx.media3.common.b[] bVarArr, long j10, long j11, C1550C c1550c) {
    }

    public void x() {
    }

    public final int y(io.sentry.internal.debugmeta.b bVar, H2.f fVar, int i10) {
        c3.e0 e0Var = this.f7143i;
        e0Var.getClass();
        int n = e0Var.n(bVar, fVar, i10);
        if (n == -4) {
            if (fVar.b(4)) {
                this.m = Long.MIN_VALUE;
                return this.n ? -4 : -3;
            }
            long j10 = fVar.f6106f + this.f7145k;
            fVar.f6106f = j10;
            this.m = Math.max(this.m, j10);
            return n;
        }
        if (n == -5) {
            androidx.media3.common.b bVar2 = (androidx.media3.common.b) bVar.f49153c;
            bVar2.getClass();
            long j11 = bVar2.f21813s;
            if (j11 != Long.MAX_VALUE) {
                C5387m a2 = bVar2.a();
                a2.f58930r = j11 + this.f7145k;
                bVar.f49153c = new androidx.media3.common.b(a2);
            }
        }
        return n;
    }

    public abstract void z(long j10, long j11);
}
