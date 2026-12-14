package i0;

import h0.A0;
import h0.InterfaceC3476c;
import java.util.List;
import p0.C4558c;

/* renamed from: i0.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3632g extends J {

    /* renamed from: d, reason: collision with root package name */
    public static final C3632g f46546d = new C3632g(0, 2, 1);

    @Override // i0.J
    public final void c(Ac.h hVar, InterfaceC3476c interfaceC3476c, A0 a02, p0.i iVar, K k10) {
        int i10 = ((C4558c) hVar.i(0)).f53782a;
        List list = (List) hVar.i(1);
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            int i12 = i10 + i11;
            interfaceC3476c.k(i12, obj);
            interfaceC3476c.f(i12, obj);
        }
    }
}
