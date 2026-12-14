package I2;

import C2.AbstractC0209b;
import android.util.Pair;
import c3.C1550C;
import c3.C1560d;
import c3.C1573q;
import c3.C1576u;

/* loaded from: classes.dex */
public final class Y {

    /* renamed from: a, reason: collision with root package name */
    public final Object f7111a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7112b;

    /* renamed from: c, reason: collision with root package name */
    public final c3.e0[] f7113c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7114d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7115e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7116f;

    /* renamed from: g, reason: collision with root package name */
    public Z f7117g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f7118h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f7119i;

    /* renamed from: j, reason: collision with root package name */
    public final AbstractC0483a[] f7120j;

    /* renamed from: k, reason: collision with root package name */
    public final f3.v f7121k;

    /* renamed from: l, reason: collision with root package name */
    public final l0 f7122l;
    public Y m;
    public c3.n0 n;

    /* renamed from: o, reason: collision with root package name */
    public f3.x f7123o;

    /* renamed from: p, reason: collision with root package name */
    public long f7124p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [c3.d] */
    public Y(AbstractC0483a[] abstractC0483aArr, long j10, f3.v vVar, Bd.o oVar, l0 l0Var, Z z5, f3.x xVar) {
        this.f7120j = abstractC0483aArr;
        this.f7124p = j10;
        this.f7121k = vVar;
        this.f7122l = l0Var;
        C1550C c1550c = z5.f7125a;
        this.f7112b = c1550c.f23255a;
        this.f7117g = z5;
        this.n = c3.n0.f23488d;
        this.f7123o = xVar;
        this.f7113c = new c3.e0[abstractC0483aArr.length];
        this.f7119i = new boolean[abstractC0483aArr.length];
        long j11 = z5.f7126b;
        long j12 = z5.f7128d;
        boolean z6 = z5.f7130f;
        l0Var.getClass();
        Object obj = c1550c.f23255a;
        int i10 = r0.f7337k;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        C1550C a2 = c1550c.a(pair.second);
        k0 k0Var = (k0) l0Var.f7271d.get(obj2);
        k0Var.getClass();
        l0Var.f7274g.add(k0Var);
        j0 j0Var = (j0) l0Var.f7273f.get(k0Var);
        if (j0Var != null) {
            j0Var.f7252a.f(j0Var.f7253b);
        }
        k0Var.f7264c.add(a2);
        C1576u b7 = k0Var.f7262a.b(a2, oVar, j11);
        l0Var.f7270c.put(b7, k0Var);
        l0Var.c();
        this.f7111a = j12 != -9223372036854775807L ? new C1560d(b7, !z6, 0L, j12) : b7;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [c3.A, java.lang.Object] */
    public final long a(f3.x xVar, long j10, boolean z5, boolean[] zArr) {
        AbstractC0483a[] abstractC0483aArr;
        c3.e0[] e0VarArr;
        int i10 = 0;
        while (true) {
            boolean z6 = true;
            if (i10 >= xVar.f44535a) {
                break;
            }
            if (z5 || !xVar.a(this.f7123o, i10)) {
                z6 = false;
            }
            this.f7119i[i10] = z6;
            i10++;
        }
        int i11 = 0;
        while (true) {
            abstractC0483aArr = this.f7120j;
            int length = abstractC0483aArr.length;
            e0VarArr = this.f7113c;
            if (i11 >= length) {
                break;
            }
            if (abstractC0483aArr[i11].f7136b == -2) {
                e0VarArr[i11] = null;
            }
            i11++;
        }
        b();
        this.f7123o = xVar;
        c();
        long i12 = this.f7111a.i(xVar.f44537c, this.f7119i, this.f7113c, zArr, j10);
        for (int i13 = 0; i13 < abstractC0483aArr.length; i13++) {
            if (abstractC0483aArr[i13].f7136b == -2 && this.f7123o.b(i13)) {
                e0VarArr[i13] = new C1573q();
            }
        }
        this.f7116f = false;
        for (int i14 = 0; i14 < e0VarArr.length; i14++) {
            if (e0VarArr[i14] != null) {
                P4.y.x(xVar.b(i14));
                if (abstractC0483aArr[i14].f7136b != -2) {
                    this.f7116f = true;
                }
            } else {
                P4.y.x(xVar.f44537c[i14] == null);
            }
        }
        return i12;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i10 = 0;
        while (true) {
            f3.x xVar = this.f7123o;
            if (i10 >= xVar.f44535a) {
                return;
            }
            boolean b7 = xVar.b(i10);
            f3.t tVar = this.f7123o.f44537c[i10];
            if (b7 && tVar != null) {
                tVar.g();
            }
            i10++;
        }
    }

    public final void c() {
        if (this.m != null) {
            return;
        }
        int i10 = 0;
        while (true) {
            f3.x xVar = this.f7123o;
            if (i10 >= xVar.f44535a) {
                return;
            }
            boolean b7 = xVar.b(i10);
            f3.t tVar = this.f7123o.f44537c[i10];
            if (b7 && tVar != null) {
                tVar.p();
            }
            i10++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [c3.g0, java.lang.Object] */
    public final long d() {
        if (!this.f7115e) {
            return this.f7117g.f7126b;
        }
        long s6 = this.f7116f ? this.f7111a.s() : Long.MIN_VALUE;
        return s6 == Long.MIN_VALUE ? this.f7117g.f7129e : s6;
    }

    public final long e() {
        return this.f7117g.f7126b + this.f7124p;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [c3.A, java.lang.Object] */
    public final void f(float f6, z2.Q q5, boolean z5) {
        this.f7115e = true;
        this.n = this.f7111a.r();
        f3.x j10 = j(f6, q5, z5);
        Z z6 = this.f7117g;
        long j11 = z6.f7126b;
        long j12 = z6.f7129e;
        if (j12 != -9223372036854775807L && j11 >= j12) {
            j11 = Math.max(0L, j12 - 1);
        }
        long a2 = a(j10, j11, false, new boolean[this.f7120j.length]);
        long j13 = this.f7124p;
        Z z10 = this.f7117g;
        this.f7124p = (z10.f7126b - a2) + j13;
        this.f7117g = z10.b(a2);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [c3.g0, java.lang.Object] */
    public final boolean g() {
        if (this.f7115e) {
            return !this.f7116f || this.f7111a.s() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean h() {
        if (this.f7115e) {
            return g() || d() - this.f7117g.f7126b >= -9223372036854775807L;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [c3.A, java.lang.Object] */
    public final void i() {
        b();
        ?? r02 = this.f7111a;
        try {
            boolean z5 = r02 instanceof C1560d;
            l0 l0Var = this.f7122l;
            if (z5) {
                l0Var.f(((C1560d) r02).f23400a);
            } else {
                l0Var.f(r02);
            }
        } catch (RuntimeException e10) {
            AbstractC0209b.d("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    public final f3.x j(float f6, z2.Q q5, boolean z5) {
        c3.n0 n0Var = this.n;
        C1550C c1550c = this.f7117g.f7125a;
        f3.v vVar = this.f7121k;
        AbstractC0483a[] abstractC0483aArr = this.f7120j;
        f3.x b7 = vVar.b(abstractC0483aArr, n0Var, c1550c, q5);
        f3.t[] tVarArr = b7.f44537c;
        for (int i10 = 0; i10 < b7.f44535a; i10++) {
            if (b7.b(i10)) {
                if (tVarArr[i10] == null && abstractC0483aArr[i10].f7136b != -2) {
                    r5 = false;
                }
                P4.y.x(r5);
            } else {
                P4.y.x(tVarArr[i10] == null);
            }
        }
        for (f3.t tVar : tVarArr) {
            if (tVar != null) {
                tVar.i(f6);
                tVar.o(z5);
            }
        }
        return b7;
    }

    public final void k() {
        Object obj = this.f7111a;
        if (obj instanceof C1560d) {
            long j10 = this.f7117g.f7128d;
            if (j10 == -9223372036854775807L) {
                j10 = Long.MIN_VALUE;
            }
            ((C1560d) obj).e(j10);
        }
    }
}
