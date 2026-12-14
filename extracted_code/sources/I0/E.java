package i0;

import h0.A0;
import h0.AbstractC3508t;
import h0.C3497m0;
import h0.InterfaceC3476c;
import h0.t0;

/* loaded from: classes3.dex */
public final class E extends J {

    /* renamed from: d, reason: collision with root package name */
    public static final E f46514d = new E(1, 0, 2);

    @Override // i0.J
    public final void c(Ac.h hVar, InterfaceC3476c interfaceC3476c, A0 a02, p0.i iVar, K k10) {
        int h6 = hVar.h(0);
        int i10 = a02.f45702v;
        int M8 = a02.M(a02.r(i10), a02.f45685b);
        int g8 = a02.g(a02.r(i10 + 1), a02.f45685b);
        for (int max = Math.max(M8, g8 - h6); max < g8; max++) {
            Object obj = a02.f45686c[a02.h(max)];
            if (obj instanceof t0) {
                iVar.e((t0) obj);
            } else if (obj instanceof C3497m0) {
                ((C3497m0) obj).d();
            }
        }
        if (h6 <= 0) {
            AbstractC3508t.c("Check failed");
        }
        int i11 = a02.f45702v;
        int M10 = a02.M(a02.r(i11), a02.f45685b);
        int g9 = a02.g(a02.r(i11 + 1), a02.f45685b) - h6;
        if (g9 < M10) {
            AbstractC3508t.c("Check failed");
        }
        a02.I(g9, h6, i11);
        int i12 = a02.f45692i;
        if (i12 >= M10) {
            a02.f45692i = i12 - h6;
        }
    }
}
