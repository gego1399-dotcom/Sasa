package i0;

import h0.A0;
import h0.AbstractC3508t;
import h0.C3472a;
import h0.InterfaceC3476c;
import p0.C4558c;

/* renamed from: i0.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3635j extends J {

    /* renamed from: d, reason: collision with root package name */
    public static final C3635j f46549d = new C3635j(0, 2, 1);

    @Override // i0.J
    public final void c(Ac.h hVar, InterfaceC3476c interfaceC3476c, A0 a02, p0.i iVar, K k10) {
        int i10;
        C4558c c4558c = (C4558c) hVar.i(0);
        int c2 = a02.c((C3472a) hVar.i(1));
        if (a02.f45701t >= c2) {
            AbstractC3508t.c("Check failed");
        }
        Qb.a.x(a02, interfaceC3476c, c2);
        int i11 = a02.f45701t;
        int i12 = a02.f45702v;
        while (i12 >= 0 && !a02.x(i12)) {
            i12 = a02.D(i12, a02.f45685b);
        }
        int i13 = i12 + 1;
        int i14 = 0;
        while (i13 < i11) {
            if (a02.u(i11, i13)) {
                if (a02.x(i13)) {
                    i14 = 0;
                }
                i13++;
            } else {
                i14 += a02.x(i13) ? 1 : a02.f45685b[(a02.r(i13) * 5) + 1] & 67108863;
                i13 += a02.t(i13);
            }
        }
        while (true) {
            i10 = a02.f45701t;
            if (i10 >= c2) {
                break;
            }
            if (a02.u(c2, i10)) {
                int i15 = a02.f45701t;
                if (i15 < a02.u && (a02.f45685b[(a02.r(i15) * 5) + 1] & 1073741824) != 0) {
                    interfaceC3476c.m(a02.C(a02.f45701t));
                    i14 = 0;
                }
                a02.O();
            } else {
                i14 += a02.K();
            }
        }
        if (i10 != c2) {
            AbstractC3508t.c("Check failed");
        }
        c4558c.f53782a = i14;
    }
}
