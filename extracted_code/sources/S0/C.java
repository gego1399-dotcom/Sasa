package S0;

import Q0.C0705k;
import Q0.C0715v;
import q1.AbstractC4632d;

/* loaded from: classes3.dex */
public interface C extends InterfaceC0879n {
    default int C(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        return c(new C0715v(cVar, cVar.getLayoutDirection()), new C0705k(l10, m0.f14861a, n0.f14864a, 2), AbstractC4632d.b(0, i10, 7)).getWidth();
    }

    default int W(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        return c(new C0715v(cVar, cVar.getLayoutDirection()), new C0705k(l10, m0.f14862b, n0.f14865b, 2), AbstractC4632d.b(i10, 0, 13)).getHeight();
    }

    Q0.N c(Q0.O o3, Q0.L l10, long j10);

    default int e0(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        return c(new C0715v(cVar, cVar.getLayoutDirection()), new C0705k(l10, m0.f14861a, n0.f14865b, 2), AbstractC4632d.b(i10, 0, 13)).getHeight();
    }

    default int r(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        return c(new C0715v(cVar, cVar.getLayoutDirection()), new C0705k(l10, m0.f14862b, n0.f14864a, 2), AbstractC4632d.b(0, i10, 7)).getWidth();
    }
}
