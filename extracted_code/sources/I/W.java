package I;

import q1.AbstractC4632d;
import q1.C4631c;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class W extends AbstractC4836q implements S0.C {

    /* renamed from: o, reason: collision with root package name */
    public V f6774o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f6775p;

    @Override // S0.C
    public final int C(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        return this.f6774o == V.f6771a ? l10.E(i10) : l10.I(i10);
    }

    @Override // S0.C
    public final int W(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        return l10.b(i10);
    }

    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        int E10 = this.f6774o == V.f6771a ? l10.E(C4631c.g(j10)) : l10.I(C4631c.g(j10));
        if (E10 < 0) {
            E10 = 0;
        }
        if (E10 < 0) {
            q1.m.a("width must be >= 0");
        }
        long h6 = AbstractC4632d.h(E10, E10, 0, Integer.MAX_VALUE);
        if (this.f6775p) {
            h6 = AbstractC4632d.e(j10, h6);
        }
        Q0.b0 L10 = l10.L(h6);
        return o3.Q(L10.f12597a, L10.f12598b, kotlin.collections.t.f50853a, new C0482z(L10, 1));
    }

    @Override // S0.C
    public final int e0(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        return l10.x(i10);
    }

    @Override // S0.C
    public final int r(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        return this.f6774o == V.f6771a ? l10.E(i10) : l10.I(i10);
    }
}
