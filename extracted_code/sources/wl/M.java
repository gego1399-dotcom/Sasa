package wl;

import kotlin.jvm.internal.Intrinsics;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;

/* loaded from: classes4.dex */
public final class M extends o0 {

    /* renamed from: c, reason: collision with root package name */
    public static final M f57164c = new M(N.f57167a);

    @Override // wl.AbstractC5138a
    public final int d(Object obj) {
        int[] iArr = (int[]) obj;
        Intrinsics.d(iArr, "<this>");
        return iArr.length;
    }

    @Override // wl.AbstractC5170t, wl.AbstractC5138a
    public final void f(InterfaceC5072a interfaceC5072a, int i10, Object obj) {
        L builder = (L) obj;
        Intrinsics.d(builder, "builder");
        int i11 = interfaceC5072a.i(this.f57235b, i10);
        builder.b(builder.d() + 1);
        int[] iArr = builder.f57160a;
        int i12 = builder.f57161b;
        builder.f57161b = i12 + 1;
        iArr[i12] = i11;
    }

    @Override // wl.AbstractC5138a
    public final Object g(Object obj) {
        int[] iArr = (int[]) obj;
        Intrinsics.d(iArr, "<this>");
        L l10 = new L();
        l10.f57160a = iArr;
        l10.f57161b = iArr.length;
        l10.b(10);
        return l10;
    }

    @Override // wl.o0
    public final Object j() {
        return new int[0];
    }

    @Override // wl.o0
    public final void k(InterfaceC5073b encoder, Object obj, int i10) {
        int[] content = (int[]) obj;
        Intrinsics.d(encoder, "encoder");
        Intrinsics.d(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            ((za.f) encoder).I(i11, content[i11], this.f57235b);
        }
    }
}
