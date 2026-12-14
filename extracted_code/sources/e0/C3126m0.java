package e0;

import S0.AbstractC0882q;
import S0.InterfaceC0878m;
import t0.AbstractC4836q;

/* renamed from: e0.m0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3126m0 extends AbstractC4836q implements InterfaceC0878m, S0.C {
    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        float f6 = ((q1.i) AbstractC0882q.e(this, AbstractC3108g0.f43597a)).f54249a;
        float f10 = 0;
        if (f6 < f10) {
            f6 = f10;
        }
        Q0.b0 L10 = l10.L(j10);
        boolean z5 = this.n && !Float.isNaN(f6) && Float.compare(f6, f10) > 0;
        int F5 = Float.isNaN(f6) ? 0 : o3.F(f6);
        int max = z5 ? Math.max(L10.f12597a, F5) : L10.f12597a;
        int max2 = z5 ? Math.max(L10.f12598b, F5) : L10.f12598b;
        return o3.Q(max, max2, kotlin.collections.t.f50853a, new C3123l0(max, L10, max2));
    }
}
