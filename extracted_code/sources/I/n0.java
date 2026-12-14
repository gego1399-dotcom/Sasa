package I;

import q1.AbstractC4632d;
import q1.C4631c;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class n0 extends AbstractC4836q implements S0.C {

    /* renamed from: o, reason: collision with root package name */
    public float f6849o;

    /* renamed from: p, reason: collision with root package name */
    public float f6850p;

    @Override // S0.C
    public final int C(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        int E10 = l10.E(i10);
        int F5 = !Float.isNaN(this.f6849o) ? cVar.F(this.f6849o) : 0;
        return E10 < F5 ? F5 : E10;
    }

    @Override // S0.C
    public final int W(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        int b7 = l10.b(i10);
        int F5 = !Float.isNaN(this.f6850p) ? cVar.F(this.f6850p) : 0;
        return b7 < F5 ? F5 : b7;
    }

    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        int j11;
        int i10;
        if (Float.isNaN(this.f6849o) || C4631c.j(j10) != 0) {
            j11 = C4631c.j(j10);
        } else {
            int F5 = o3.F(this.f6849o);
            j11 = C4631c.h(j10);
            if (F5 < 0) {
                F5 = 0;
            }
            if (F5 <= j11) {
                j11 = F5;
            }
        }
        int h6 = C4631c.h(j10);
        if (Float.isNaN(this.f6850p) || C4631c.i(j10) != 0) {
            i10 = C4631c.i(j10);
        } else {
            int F8 = o3.F(this.f6850p);
            i10 = C4631c.g(j10);
            int i11 = F8 >= 0 ? F8 : 0;
            if (i11 <= i10) {
                i10 = i11;
            }
        }
        Q0.b0 L10 = l10.L(AbstractC4632d.a(j11, h6, i10, C4631c.g(j10)));
        return o3.Q(L10.f12597a, L10.f12598b, kotlin.collections.t.f50853a, new C0482z(L10, 3));
    }

    @Override // S0.C
    public final int e0(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        int x10 = l10.x(i10);
        int F5 = !Float.isNaN(this.f6850p) ? cVar.F(this.f6850p) : 0;
        return x10 < F5 ? F5 : x10;
    }

    @Override // S0.C
    public final int r(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        int I10 = l10.I(i10);
        int F5 = !Float.isNaN(this.f6849o) ? cVar.F(this.f6849o) : 0;
        return I10 < F5 ? F5 : I10;
    }
}
