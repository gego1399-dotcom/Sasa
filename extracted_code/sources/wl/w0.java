package wl;

import kotlin.jvm.internal.Intrinsics;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;

/* loaded from: classes4.dex */
public final class w0 extends o0 {

    /* renamed from: c, reason: collision with root package name */
    public static final w0 f57255c = new w0(x0.f57258a);

    @Override // wl.AbstractC5138a
    public final int d(Object obj) {
        short[] sArr = (short[]) obj;
        Intrinsics.d(sArr, "<this>");
        return sArr.length;
    }

    @Override // wl.AbstractC5170t, wl.AbstractC5138a
    public final void f(InterfaceC5072a interfaceC5072a, int i10, Object obj) {
        v0 builder = (v0) obj;
        Intrinsics.d(builder, "builder");
        short f6 = interfaceC5072a.f(this.f57235b, i10);
        builder.b(builder.d() + 1);
        short[] sArr = builder.f57252a;
        int i11 = builder.f57253b;
        builder.f57253b = i11 + 1;
        sArr[i11] = f6;
    }

    @Override // wl.AbstractC5138a
    public final Object g(Object obj) {
        short[] sArr = (short[]) obj;
        Intrinsics.d(sArr, "<this>");
        v0 v0Var = new v0();
        v0Var.f57252a = sArr;
        v0Var.f57253b = sArr.length;
        v0Var.b(10);
        return v0Var;
    }

    @Override // wl.o0
    public final Object j() {
        return new short[0];
    }

    @Override // wl.o0
    public final void k(InterfaceC5073b encoder, Object obj, int i10) {
        short[] content = (short[]) obj;
        Intrinsics.d(encoder, "encoder");
        Intrinsics.d(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            short s6 = content[i11];
            za.f fVar = (za.f) encoder;
            C5165n0 descriptor = this.f57235b;
            Intrinsics.d(descriptor, "descriptor");
            fVar.G(descriptor, i11);
            fVar.n(s6);
        }
    }
}
