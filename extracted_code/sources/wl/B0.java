package wl;

import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;

/* loaded from: classes4.dex */
public final class B0 extends o0 {

    /* renamed from: c, reason: collision with root package name */
    public static final B0 f57134c = new B0(C0.f57137a);

    @Override // wl.AbstractC5138a
    public final int d(Object obj) {
        byte[] collectionSize = ((kotlin.n) obj).f50910a;
        Intrinsics.d(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // wl.AbstractC5170t, wl.AbstractC5138a
    public final void f(InterfaceC5072a interfaceC5072a, int i10, Object obj) {
        A0 builder = (A0) obj;
        Intrinsics.d(builder, "builder");
        byte m77constructorimpl = UByte.m77constructorimpl(interfaceC5072a.s(this.f57235b, i10).H());
        builder.b(builder.d() + 1);
        byte[] bArr = builder.f57128a;
        int i11 = builder.f57129b;
        builder.f57129b = i11 + 1;
        bArr[i11] = m77constructorimpl;
    }

    @Override // wl.AbstractC5138a
    public final Object g(Object obj) {
        byte[] toBuilder = ((kotlin.n) obj).f50910a;
        Intrinsics.d(toBuilder, "$this$toBuilder");
        A0 a02 = new A0();
        a02.f57128a = toBuilder;
        a02.f57129b = toBuilder.length;
        a02.b(10);
        return a02;
    }

    @Override // wl.o0
    public final Object j() {
        return new kotlin.n(new byte[0]);
    }

    @Override // wl.o0
    public final void k(InterfaceC5073b encoder, Object obj, int i10) {
        byte[] bArr = ((kotlin.n) obj).f50910a;
        Intrinsics.d(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            ((za.f) encoder).H(this.f57235b, i11).f(UByte.m77constructorimpl(bArr[i11]));
        }
    }
}
