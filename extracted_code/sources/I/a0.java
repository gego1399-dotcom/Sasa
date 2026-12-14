package I;

import q1.AbstractC4632d;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class a0 extends AbstractC4836q implements S0.C {

    /* renamed from: o, reason: collision with root package name */
    public float f6786o;

    /* renamed from: p, reason: collision with root package name */
    public float f6787p;

    /* renamed from: q, reason: collision with root package name */
    public float f6788q;

    /* renamed from: r, reason: collision with root package name */
    public float f6789r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f6790s;

    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        int F5 = o3.F(this.f6788q) + o3.F(this.f6786o);
        int F8 = o3.F(this.f6789r) + o3.F(this.f6787p);
        Q0.b0 L10 = l10.L(AbstractC4632d.i(-F5, -F8, j10));
        return o3.Q(AbstractC4632d.g(L10.f12597a + F5, j10), AbstractC4632d.f(L10.f12598b + F8, j10), kotlin.collections.t.f50853a, new B.M(14, this, L10));
    }
}
