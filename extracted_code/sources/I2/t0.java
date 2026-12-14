package I2;

import e3.C3178e;

/* loaded from: classes.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0483a f7354a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7355b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0483a f7356c;

    /* renamed from: d, reason: collision with root package name */
    public int f7357d = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7358e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7359f = false;

    public t0(AbstractC0483a abstractC0483a, AbstractC0483a abstractC0483a2, int i10) {
        this.f7354a = abstractC0483a;
        this.f7355b = i10;
        this.f7356c = abstractC0483a2;
    }

    public static void b(AbstractC0483a abstractC0483a) {
        int i10 = abstractC0483a.f7142h;
        if (i10 == 2) {
            P4.y.x(i10 == 2);
            abstractC0483a.f7142h = 1;
            abstractC0483a.v();
        }
    }

    public static boolean h(AbstractC0483a abstractC0483a) {
        return abstractC0483a.f7142h != 0;
    }

    public static void l(AbstractC0483a abstractC0483a, long j10) {
        abstractC0483a.n = true;
        if (abstractC0483a instanceof C3178e) {
            C3178e c3178e = (C3178e) abstractC0483a;
            P4.y.x(c3178e.n);
            c3178e.f43928K = j10;
        }
    }

    public final void a(AbstractC0483a abstractC0483a, C0491i c0491i) {
        P4.y.x(this.f7354a == abstractC0483a || this.f7356c == abstractC0483a);
        if (h(abstractC0483a)) {
            if (abstractC0483a == ((AbstractC0483a) c0491i.f7248e)) {
                c0491i.f7249f = null;
                c0491i.f7248e = null;
                c0491i.f7244a = true;
            }
            b(abstractC0483a);
            P4.y.x(abstractC0483a.f7142h == 1);
            abstractC0483a.f7137c.D();
            abstractC0483a.f7142h = 0;
            abstractC0483a.f7143i = null;
            abstractC0483a.f7144j = null;
            abstractC0483a.n = false;
            abstractC0483a.p();
            abstractC0483a.f7149q = null;
        }
    }

    public final int c() {
        boolean h6 = h(this.f7354a);
        AbstractC0483a abstractC0483a = this.f7356c;
        return (h6 ? 1 : 0) + ((abstractC0483a == null || !h(abstractC0483a)) ? 0 : 1);
    }

    public final AbstractC0483a d(Y y6) {
        c3.e0 e0Var;
        if (y6 != null && (e0Var = y6.f7113c[this.f7355b]) != null) {
            AbstractC0483a abstractC0483a = this.f7354a;
            if (abstractC0483a.f7143i == e0Var) {
                return abstractC0483a;
            }
            AbstractC0483a abstractC0483a2 = this.f7356c;
            if (abstractC0483a2 != null && abstractC0483a2.f7143i == e0Var) {
                return abstractC0483a2;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        if (r9.m >= r1.e()) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e(I2.Y r8, I2.AbstractC0483a r9) {
        /*
            r7 = this;
            r0 = 1
            if (r9 != 0) goto L4
            goto L49
        L4:
            c3.e0[] r1 = r8.f7113c
            int r2 = r7.f7355b
            r1 = r1[r2]
            c3.e0 r3 = r9.f7143i
            if (r3 == 0) goto L49
            if (r3 != r1) goto L3a
            if (r1 == 0) goto L49
            boolean r1 = r9.l()
            if (r1 != 0) goto L49
            I2.Y r1 = r8.m
            I2.Z r3 = r8.f7117g
            boolean r3 = r3.f7131g
            if (r3 == 0) goto L3a
            if (r1 == 0) goto L3a
            boolean r3 = r1.f7115e
            if (r3 == 0) goto L3a
            boolean r3 = r9 instanceof e3.C3178e
            if (r3 != 0) goto L39
            boolean r3 = r9 instanceof U2.b
            if (r3 != 0) goto L39
            long r3 = r9.m
            long r5 = r1.e()
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 < 0) goto L3a
            goto L49
        L39:
            return r0
        L3a:
            I2.Y r8 = r8.m
            if (r8 == 0) goto L47
            c3.e0[] r8 = r8.f7113c
            r8 = r8[r2]
            c3.e0 r9 = r9.f7143i
            if (r8 != r9) goto L47
            goto L49
        L47:
            r8 = 0
            return r8
        L49:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.t0.e(I2.Y, I2.a):boolean");
    }

    public final boolean f() {
        int i10 = this.f7357d;
        return i10 == 2 || i10 == 4 || i10 == 3;
    }

    public final boolean g() {
        int i10 = this.f7357d;
        if (i10 == 0 || i10 == 2 || i10 == 4) {
            return h(this.f7354a);
        }
        AbstractC0483a abstractC0483a = this.f7356c;
        abstractC0483a.getClass();
        return abstractC0483a.f7142h != 0;
    }

    public final void i(boolean z5) {
        if (z5) {
            if (this.f7358e) {
                AbstractC0483a abstractC0483a = this.f7354a;
                P4.y.x(abstractC0483a.f7142h == 0);
                abstractC0483a.f7137c.D();
                abstractC0483a.t();
                this.f7358e = false;
                return;
            }
            return;
        }
        if (this.f7359f) {
            AbstractC0483a abstractC0483a2 = this.f7356c;
            abstractC0483a2.getClass();
            P4.y.x(abstractC0483a2.f7142h == 0);
            abstractC0483a2.f7137c.D();
            abstractC0483a2.t();
            this.f7359f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int j(AbstractC0483a abstractC0483a, Y y6, f3.x xVar, C0491i c0491i) {
        AbstractC0483a abstractC0483a2;
        int i10;
        if (abstractC0483a == null || abstractC0483a.f7142h == 0 || (abstractC0483a == (abstractC0483a2 = this.f7354a) && ((i10 = this.f7357d) == 2 || i10 == 4))) {
            return 1;
        }
        if (abstractC0483a == this.f7356c && this.f7357d == 3) {
            return 1;
        }
        c3.e0 e0Var = abstractC0483a.f7143i;
        c3.e0[] e0VarArr = y6.f7113c;
        int i11 = this.f7355b;
        Object[] objArr = e0Var != e0VarArr[i11];
        boolean b7 = xVar.b(i11);
        if (!b7 || objArr != false) {
            if (!abstractC0483a.n) {
                f3.t tVar = xVar.f44537c[i11];
                int length = tVar != null ? tVar.length() : 0;
                androidx.media3.common.b[] bVarArr = new androidx.media3.common.b[length];
                for (int i12 = 0; i12 < length; i12++) {
                    tVar.getClass();
                    bVarArr[i12] = tVar.e(i12);
                }
                c3.e0 e0Var2 = y6.f7113c[i11];
                e0Var2.getClass();
                abstractC0483a.A(bVarArr, e0Var2, y6.e(), y6.f7124p, y6.f7117g.f7125a);
                return 3;
            }
            if (!abstractC0483a.m()) {
                return 0;
            }
            a(abstractC0483a, c0491i);
            if (!b7 || f()) {
                i(abstractC0483a == abstractC0483a2);
                return 1;
            }
        }
        return 1;
    }

    public final void k() {
        if (!h(this.f7354a)) {
            i(true);
        }
        AbstractC0483a abstractC0483a = this.f7356c;
        if (abstractC0483a == null || abstractC0483a.f7142h != 0) {
            return;
        }
        i(false);
    }

    public final void m() {
        int i10;
        AbstractC0483a abstractC0483a = this.f7354a;
        int i11 = abstractC0483a.f7142h;
        if (i11 == 1 && this.f7357d != 4) {
            P4.y.x(i11 == 1);
            abstractC0483a.f7142h = 2;
            abstractC0483a.u();
            return;
        }
        AbstractC0483a abstractC0483a2 = this.f7356c;
        if (abstractC0483a2 == null || (i10 = abstractC0483a2.f7142h) != 1 || this.f7357d == 3) {
            return;
        }
        P4.y.x(i10 == 1);
        abstractC0483a2.f7142h = 2;
        abstractC0483a2.u();
    }
}
