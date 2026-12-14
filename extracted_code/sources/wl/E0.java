package wl;

import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;

/* loaded from: classes4.dex */
public final class E0 extends o0 {

    /* renamed from: c, reason: collision with root package name */
    public static final E0 f57144c = new E0(F0.f57145a);

    @Override // wl.AbstractC5138a
    public final int d(Object obj) {
        int[] collectionSize = ((kotlin.o) obj).f50911a;
        Intrinsics.d(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // wl.AbstractC5170t, wl.AbstractC5138a
    public final void f(InterfaceC5072a interfaceC5072a, int i10, Object obj) {
        D0 builder = (D0) obj;
        Intrinsics.d(builder, "builder");
        int m78constructorimpl = UInt.m78constructorimpl(interfaceC5072a.s(this.f57235b, i10).h());
        builder.b(builder.d() + 1);
        int[] iArr = builder.f57140a;
        int i11 = builder.f57141b;
        builder.f57141b = i11 + 1;
        iArr[i11] = m78constructorimpl;
    }

    @Override // wl.AbstractC5138a
    public final Object g(Object obj) {
        int[] toBuilder = ((kotlin.o) obj).f50911a;
        Intrinsics.d(toBuilder, "$this$toBuilder");
        D0 d02 = new D0();
        d02.f57140a = toBuilder;
        d02.f57141b = toBuilder.length;
        d02.b(10);
        return d02;
    }

    @Override // wl.o0
    public final Object j() {
        return new kotlin.o(new int[0]);
    }

    @Override // wl.o0
    public final void k(InterfaceC5073b encoder, Object obj, int i10) {
        int[] iArr = ((kotlin.o) obj).f50911a;
        Intrinsics.d(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            ((za.f) encoder).H(this.f57235b, i11).r(UInt.m78constructorimpl(iArr[i11]));
        }
    }
}
