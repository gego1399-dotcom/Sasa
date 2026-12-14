package c3;

import z2.C5398y;

/* loaded from: classes.dex */
public abstract class p0 extends AbstractC1568l {

    /* renamed from: k, reason: collision with root package name */
    public final AbstractC1557a f23505k;

    public p0(AbstractC1557a abstractC1557a) {
        this.f23505k = abstractC1557a;
    }

    @Override // c3.AbstractC1568l
    public final void A(Object obj, AbstractC1557a abstractC1557a, z2.Q q5) {
        D(q5);
    }

    public C1550C C(C1550C c1550c) {
        return c1550c;
    }

    public abstract void D(z2.Q q5);

    public final void E() {
        B(null, this.f23505k);
    }

    public void F() {
        E();
    }

    @Override // c3.AbstractC1557a
    public final z2.Q h() {
        return this.f23505k.h();
    }

    @Override // c3.AbstractC1557a
    public final C5398y i() {
        return this.f23505k.i();
    }

    @Override // c3.AbstractC1557a
    public final boolean j() {
        return this.f23505k.j();
    }

    @Override // c3.AbstractC1557a
    public final void m(F2.F f6) {
        this.f23479j = f6;
        this.f23478i = C2.P.q(null);
        F();
    }

    @Override // c3.AbstractC1557a
    public void w(C5398y c5398y) {
        this.f23505k.w(c5398y);
    }

    @Override // c3.AbstractC1568l
    public final C1550C x(Object obj, C1550C c1550c) {
        return C(c1550c);
    }

    @Override // c3.AbstractC1568l
    public final long y(long j10, Object obj) {
        return j10;
    }

    @Override // c3.AbstractC1568l
    public final int z(int i10, Object obj) {
        return i10;
    }
}
