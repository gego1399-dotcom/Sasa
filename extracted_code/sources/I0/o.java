package i0;

import h0.A0;
import h0.C3497m0;
import h0.InterfaceC3476c;
import java.util.ArrayList;
import y.C5252J;

/* loaded from: classes3.dex */
public final class o extends J {

    /* renamed from: d, reason: collision with root package name */
    public static final o f46554d = new o(0, 1, 1);

    @Override // i0.J
    public final void c(Ac.h hVar, InterfaceC3476c interfaceC3476c, A0 a02, p0.i iVar, K k10) {
        j0.e eVar;
        C3497m0 c3497m0 = (C3497m0) hVar.i(0);
        C5252J c5252j = iVar.f53802i;
        if (c5252j == null || ((p0.d) c5252j.g(c3497m0)) == null) {
            return;
        }
        ArrayList arrayList = iVar.f53803j;
        if (arrayList != null && (eVar = (j0.e) arrayList.remove(arrayList.size() - 1)) != null) {
            iVar.f53798e = eVar;
        }
        c5252j.k(c3497m0);
    }
}
