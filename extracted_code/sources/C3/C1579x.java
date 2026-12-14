package c3;

import z2.C5398y;

/* renamed from: c3.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1579x extends p0 {

    /* renamed from: l, reason: collision with root package name */
    public final boolean f23525l;
    public final z2.P m;
    public final z2.O n;

    /* renamed from: o, reason: collision with root package name */
    public C1577v f23526o;

    /* renamed from: p, reason: collision with root package name */
    public C1576u f23527p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f23528q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f23529r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f23530s;

    public C1579x(AbstractC1557a abstractC1557a, boolean z5) {
        super(abstractC1557a);
        this.f23525l = z5 && abstractC1557a.j();
        this.m = new z2.P();
        this.n = new z2.O();
        z2.Q h6 = abstractC1557a.h();
        if (h6 == null) {
            this.f23526o = new C1577v(new C1578w(abstractC1557a.i()), z2.P.f58790q, C1577v.f23521e);
        } else {
            this.f23526o = new C1577v(h6, null, null);
            this.f23530s = true;
        }
    }

    @Override // c3.p0
    public final C1550C C(C1550C c1550c) {
        Object obj = c1550c.f23255a;
        Object obj2 = this.f23526o.f23523d;
        if (obj2 != null && obj2.equals(obj)) {
            obj = C1577v.f23521e;
        }
        return c1550c.a(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00cc  */
    @Override // c3.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D(z2.Q r12) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c3.C1579x.D(z2.Q):void");
    }

    @Override // c3.p0
    public final void F() {
        if (this.f23525l) {
            return;
        }
        this.f23528q = true;
        E();
    }

    @Override // c3.AbstractC1557a
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public final C1576u b(C1550C c1550c, g3.b bVar, long j10) {
        C1576u c1576u = new C1576u(c1550c, bVar, j10);
        P4.y.x(c1576u.f23517d == null);
        c1576u.f23517d = this.f23505k;
        if (!this.f23529r) {
            this.f23527p = c1576u;
            if (!this.f23528q) {
                this.f23528q = true;
                E();
            }
            return c1576u;
        }
        Object obj = c1550c.f23255a;
        if (this.f23526o.f23523d != null && obj.equals(C1577v.f23521e)) {
            obj = this.f23526o.f23523d;
        }
        c1576u.a(c1550c.a(obj));
        return c1576u;
    }

    public final boolean H(long j10) {
        C1576u c1576u = this.f23527p;
        int b7 = this.f23526o.b(c1576u.f23514a.f23255a);
        if (b7 == -1) {
            return false;
        }
        C1577v c1577v = this.f23526o;
        z2.O o3 = this.n;
        c1577v.f(b7, o3, false);
        long j11 = o3.f58786d;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        c1576u.f23520g = j10;
        return true;
    }

    @Override // c3.AbstractC1557a
    public final void q(InterfaceC1548A interfaceC1548A) {
        C1576u c1576u = (C1576u) interfaceC1548A;
        if (c1576u.f23518e != null) {
            AbstractC1557a abstractC1557a = c1576u.f23517d;
            abstractC1557a.getClass();
            abstractC1557a.q(c1576u.f23518e);
        }
        if (interfaceC1548A == this.f23527p) {
            this.f23527p = null;
        }
    }

    @Override // c3.AbstractC1568l, c3.AbstractC1557a
    public final void s() {
        this.f23529r = false;
        this.f23528q = false;
        super.s();
    }

    @Override // c3.p0, c3.AbstractC1557a
    public final void w(C5398y c5398y) {
        if (this.f23530s) {
            C1577v c1577v = this.f23526o;
            this.f23526o = new C1577v(m0.q(c1577v.f23506b, c5398y), c1577v.f23522c, c1577v.f23523d);
        } else {
            this.f23526o = new C1577v(new C1578w(c5398y), z2.P.f58790q, C1577v.f23521e);
        }
        this.f23505k.w(c5398y);
    }
}
