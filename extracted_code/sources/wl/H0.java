package wl;

import kotlin.jvm.internal.Intrinsics;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;

/* loaded from: classes4.dex */
public final class H0 extends o0 {

    /* renamed from: c, reason: collision with root package name */
    public static final H0 f57150c = new H0(I0.f57153a);

    @Override // wl.AbstractC5138a
    public final int d(Object obj) {
        long[] collectionSize = ((kotlin.q) obj).f50913a;
        Intrinsics.d(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // wl.AbstractC5170t, wl.AbstractC5138a
    public final void f(InterfaceC5072a interfaceC5072a, int i10, Object obj) {
        G0 builder = (G0) obj;
        Intrinsics.d(builder, "builder");
        long j10 = interfaceC5072a.s(this.f57235b, i10).j();
        builder.b(builder.d() + 1);
        long[] jArr = builder.f57147a;
        int i11 = builder.f57148b;
        builder.f57148b = i11 + 1;
        jArr[i11] = j10;
    }

    @Override // wl.AbstractC5138a
    public final Object g(Object obj) {
        long[] toBuilder = ((kotlin.q) obj).f50913a;
        Intrinsics.d(toBuilder, "$this$toBuilder");
        G0 g02 = new G0();
        g02.f57147a = toBuilder;
        g02.f57148b = toBuilder.length;
        g02.b(10);
        return g02;
    }

    @Override // wl.o0
    public final Object j() {
        return new kotlin.q(new long[0]);
    }

    @Override // wl.o0
    public final void k(InterfaceC5073b encoder, Object obj, int i10) {
        long[] jArr = ((kotlin.q) obj).f50913a;
        Intrinsics.d(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            ((za.f) encoder).H(this.f57235b, i11).j(jArr[i11]);
        }
    }
}
