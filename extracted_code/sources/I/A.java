package I;

import q1.AbstractC4632d;
import q1.C4631c;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class A extends AbstractC4836q implements S0.C {

    /* renamed from: o, reason: collision with root package name */
    public EnumC0480x f6710o;

    /* renamed from: p, reason: collision with root package name */
    public float f6711p;

    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        int j11;
        int h6;
        int g8;
        int i10;
        if (!C4631c.d(j10) || this.f6710o == EnumC0480x.f6905a) {
            j11 = C4631c.j(j10);
            h6 = C4631c.h(j10);
        } else {
            int round = Math.round(C4631c.h(j10) * this.f6711p);
            int j12 = C4631c.j(j10);
            j11 = C4631c.h(j10);
            if (round < j12) {
                round = j12;
            }
            if (round <= j11) {
                j11 = round;
            }
            h6 = j11;
        }
        if (!C4631c.c(j10) || this.f6710o == EnumC0480x.f6906b) {
            int i11 = C4631c.i(j10);
            g8 = C4631c.g(j10);
            i10 = i11;
        } else {
            int round2 = Math.round(C4631c.g(j10) * this.f6711p);
            int i12 = C4631c.i(j10);
            i10 = C4631c.g(j10);
            if (round2 < i12) {
                round2 = i12;
            }
            if (round2 <= i10) {
                i10 = round2;
            }
            g8 = i10;
        }
        Q0.b0 L10 = l10.L(AbstractC4632d.a(j11, h6, i10, g8));
        return o3.Q(L10.f12597a, L10.f12598b, kotlin.collections.t.f50853a, new C0482z(L10, 0));
    }
}
