package i0;

import h0.A0;
import h0.C3497m0;
import h0.InterfaceC3476c;
import h0.t0;
import java.util.Set;
import y.C5252J;
import y.S;

/* loaded from: classes3.dex */
public final class x extends J {

    /* renamed from: d, reason: collision with root package name */
    public static final x f46567d = new x(0, 1, 1);

    @Override // i0.J
    public final void c(Ac.h hVar, InterfaceC3476c interfaceC3476c, A0 a02, p0.i iVar, K k10) {
        C3497m0 c3497m0 = (C3497m0) hVar.i(0);
        Set set = iVar.f53794a;
        if (set == null) {
            return;
        }
        p0.d dVar = new p0.d(set);
        C5252J c5252j = iVar.f53802i;
        if (c5252j == null) {
            long[] jArr = S.f57898a;
            c5252j = new C5252J();
            iVar.f53802i = c5252j;
        }
        c5252j.m(c3497m0, dVar);
        iVar.f53798e.b(new t0(dVar, null));
    }
}
