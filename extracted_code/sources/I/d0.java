package I;

import q1.AbstractC4632d;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class d0 extends AbstractC4836q implements S0.C {

    /* renamed from: o, reason: collision with root package name */
    public b0 f6806o;

    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        float c2 = this.f6806o.c(o3.getLayoutDirection());
        float d7 = this.f6806o.d();
        float b7 = this.f6806o.b(o3.getLayoutDirection());
        float a2 = this.f6806o.a();
        float f6 = 0;
        if (!((Float.compare(a2, f6) >= 0) & (Float.compare(c2, f6) >= 0) & (Float.compare(d7, f6) >= 0) & (Float.compare(b7, f6) >= 0))) {
            J.a.a("Padding must be non-negative");
        }
        int F5 = o3.F(c2);
        int F8 = o3.F(b7) + F5;
        int F10 = o3.F(d7);
        int F11 = o3.F(a2) + F10;
        Q0.b0 L10 = l10.L(AbstractC4632d.i(-F8, -F11, j10));
        return o3.Q(AbstractC4632d.g(L10.f12597a + F8, j10), AbstractC4632d.f(L10.f12598b + F11, j10), kotlin.collections.t.f50853a, new Q(L10, F5, F10, 1));
    }
}
