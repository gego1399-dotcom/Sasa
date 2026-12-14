package wl;

import kotlin.jvm.internal.Intrinsics;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;

/* loaded from: classes4.dex */
public final class K0 extends o0 {

    /* renamed from: c, reason: collision with root package name */
    public static final K0 f57159c = new K0(L0.f57162a);

    @Override // wl.AbstractC5138a
    public final int d(Object obj) {
        short[] collectionSize = ((kotlin.t) obj).f50916a;
        Intrinsics.d(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // wl.AbstractC5170t, wl.AbstractC5138a
    public final void f(InterfaceC5072a interfaceC5072a, int i10, Object obj) {
        J0 builder = (J0) obj;
        Intrinsics.d(builder, "builder");
        short p10 = interfaceC5072a.s(this.f57235b, i10).p();
        builder.b(builder.d() + 1);
        short[] sArr = builder.f57156a;
        int i11 = builder.f57157b;
        builder.f57157b = i11 + 1;
        sArr[i11] = p10;
    }

    @Override // wl.AbstractC5138a
    public final Object g(Object obj) {
        short[] toBuilder = ((kotlin.t) obj).f50916a;
        Intrinsics.d(toBuilder, "$this$toBuilder");
        J0 j02 = new J0();
        j02.f57156a = toBuilder;
        j02.f57157b = toBuilder.length;
        j02.b(10);
        return j02;
    }

    @Override // wl.o0
    public final Object j() {
        return new kotlin.t(new short[0]);
    }

    @Override // wl.o0
    public final void k(InterfaceC5073b encoder, Object obj, int i10) {
        short[] sArr = ((kotlin.t) obj).f50916a;
        Intrinsics.d(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            ((za.f) encoder).H(this.f57235b, i11).n(sArr[i11]);
        }
    }
}
