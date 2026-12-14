package i0;

import h0.A0;
import h0.AbstractC3508t;
import h0.C3472a;
import h0.InterfaceC3476c;
import h0.t0;

/* renamed from: i0.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3630e extends J {

    /* renamed from: d, reason: collision with root package name */
    public static final C3630e f46544d = new C3630e(0, 2, 1);

    @Override // i0.J
    public final void c(Ac.h hVar, InterfaceC3476c interfaceC3476c, A0 a02, p0.i iVar, K k10) {
        C3472a c3472a = (C3472a) hVar.i(0);
        Object i10 = hVar.i(1);
        if (i10 instanceof t0) {
            t0 t0Var = (t0) i10;
            iVar.f53798e.b(t0Var);
            iVar.f53797d.a(t0Var);
        }
        if (a02.n != 0) {
            AbstractC3508t.c("Can only append a slot if not current inserting");
        }
        int i11 = a02.f45692i;
        int i12 = a02.f45693j;
        int c2 = a02.c(c3472a);
        int g8 = a02.g(a02.r(c2 + 1), a02.f45685b);
        a02.f45692i = g8;
        a02.f45693j = g8;
        a02.w(1, c2);
        if (i11 >= g8) {
            i11++;
            i12++;
        }
        a02.f45686c[g8] = i10;
        a02.f45692i = i11;
        a02.f45693j = i12;
    }
}
