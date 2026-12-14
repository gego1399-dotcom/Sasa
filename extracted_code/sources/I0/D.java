package i0;

import h0.A0;
import h0.C3497m0;
import h0.InterfaceC3476c;
import java.util.ArrayList;
import y.C5252J;

/* loaded from: classes3.dex */
public final class D extends J {

    /* renamed from: d, reason: collision with root package name */
    public static final D f46513d = new D(0, 1, 1);

    @Override // i0.J
    public final void c(Ac.h hVar, InterfaceC3476c interfaceC3476c, A0 a02, p0.i iVar, K k10) {
        C3497m0 c3497m0 = (C3497m0) hVar.i(0);
        C5252J c5252j = iVar.f53802i;
        p0.d dVar = c5252j != null ? (p0.d) c5252j.g(c3497m0) : null;
        if (dVar != null) {
            ArrayList arrayList = iVar.f53803j;
            if (arrayList == null) {
                arrayList = new ArrayList();
                iVar.f53803j = arrayList;
            }
            arrayList.add(iVar.f53798e);
            iVar.f53798e = dVar.f53784b;
        }
    }
}
