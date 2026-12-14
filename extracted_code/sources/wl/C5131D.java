package wl;

import kotlin.jvm.internal.Intrinsics;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;

/* renamed from: wl.D, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5131D extends o0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C5131D f57139c = new C5131D(C5132E.f57142a);

    @Override // wl.AbstractC5138a
    public final int d(Object obj) {
        float[] fArr = (float[]) obj;
        Intrinsics.d(fArr, "<this>");
        return fArr.length;
    }

    @Override // wl.AbstractC5170t, wl.AbstractC5138a
    public final void f(InterfaceC5072a interfaceC5072a, int i10, Object obj) {
        C5130C builder = (C5130C) obj;
        Intrinsics.d(builder, "builder");
        float m = interfaceC5072a.m(this.f57235b, i10);
        builder.b(builder.d() + 1);
        float[] fArr = builder.f57135a;
        int i11 = builder.f57136b;
        builder.f57136b = i11 + 1;
        fArr[i11] = m;
    }

    @Override // wl.AbstractC5138a
    public final Object g(Object obj) {
        float[] fArr = (float[]) obj;
        Intrinsics.d(fArr, "<this>");
        C5130C c5130c = new C5130C();
        c5130c.f57135a = fArr;
        c5130c.f57136b = fArr.length;
        c5130c.b(10);
        return c5130c;
    }

    @Override // wl.o0
    public final Object j() {
        return new float[0];
    }

    @Override // wl.o0
    public final void k(InterfaceC5073b encoder, Object obj, int i10) {
        float[] content = (float[]) obj;
        Intrinsics.d(encoder, "encoder");
        Intrinsics.d(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            float f6 = content[i11];
            za.f fVar = (za.f) encoder;
            C5165n0 descriptor = this.f57235b;
            Intrinsics.d(descriptor, "descriptor");
            fVar.G(descriptor, i11);
            fVar.p(f6);
        }
    }
}
