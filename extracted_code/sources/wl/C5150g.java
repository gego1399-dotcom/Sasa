package wl;

import kotlin.jvm.internal.Intrinsics;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;

/* renamed from: wl.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5150g extends o0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C5150g f57203c = new C5150g(C5152h.f57205a);

    @Override // wl.AbstractC5138a
    public final int d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        Intrinsics.d(zArr, "<this>");
        return zArr.length;
    }

    @Override // wl.AbstractC5170t, wl.AbstractC5138a
    public final void f(InterfaceC5072a interfaceC5072a, int i10, Object obj) {
        C5148f builder = (C5148f) obj;
        Intrinsics.d(builder, "builder");
        boolean C9 = interfaceC5072a.C(this.f57235b, i10);
        builder.b(builder.d() + 1);
        boolean[] zArr = builder.f57199a;
        int i11 = builder.f57200b;
        builder.f57200b = i11 + 1;
        zArr[i11] = C9;
    }

    @Override // wl.AbstractC5138a
    public final Object g(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        Intrinsics.d(zArr, "<this>");
        C5148f c5148f = new C5148f();
        c5148f.f57199a = zArr;
        c5148f.f57200b = zArr.length;
        c5148f.b(10);
        return c5148f;
    }

    @Override // wl.o0
    public final Object j() {
        return new boolean[0];
    }

    @Override // wl.o0
    public final void k(InterfaceC5073b encoder, Object obj, int i10) {
        boolean[] content = (boolean[]) obj;
        Intrinsics.d(encoder, "encoder");
        Intrinsics.d(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            ((za.f) encoder).E(this.f57235b, i11, content[i11]);
        }
    }
}
