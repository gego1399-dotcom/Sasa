package I;

import q1.C4631c;
import y.C5268k;

/* loaded from: classes3.dex */
public final class J {
    public final void a(Q0.L l10, Q0.L l11, long j10) {
        long c2 = AbstractC0461d.c(j10, X.f6776a);
        if (l10 != null) {
            int E10 = l10.E(C4631c.g(c2));
            new C5268k(C5268k.a(E10, l10.x(E10)));
        }
        if (l11 != null) {
            int E11 = l11.E(C4631c.g(c2));
            new C5268k(C5268k.a(E11, l11.x(E11)));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        H h6 = H.f6731a;
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + A.B.e(0, H.f6731a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "FlowLayoutOverflowState(type=" + H.f6731a + ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)";
    }
}
