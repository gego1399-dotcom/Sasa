package wl;

import kotlin.jvm.internal.Intrinsics;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;

/* renamed from: wl.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5156j extends o0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C5156j f57212c = new C5156j(C5158k.f57215a);

    @Override // wl.AbstractC5138a
    public final int d(Object obj) {
        byte[] bArr = (byte[]) obj;
        Intrinsics.d(bArr, "<this>");
        return bArr.length;
    }

    @Override // wl.AbstractC5170t, wl.AbstractC5138a
    public final void f(InterfaceC5072a interfaceC5072a, int i10, Object obj) {
        C5154i builder = (C5154i) obj;
        Intrinsics.d(builder, "builder");
        byte I10 = interfaceC5072a.I(this.f57235b, i10);
        builder.b(builder.d() + 1);
        byte[] bArr = builder.f57207a;
        int i11 = builder.f57208b;
        builder.f57208b = i11 + 1;
        bArr[i11] = I10;
    }

    @Override // wl.AbstractC5138a
    public final Object g(Object obj) {
        byte[] bArr = (byte[]) obj;
        Intrinsics.d(bArr, "<this>");
        C5154i c5154i = new C5154i();
        c5154i.f57207a = bArr;
        c5154i.f57208b = bArr.length;
        c5154i.b(10);
        return c5154i;
    }

    @Override // wl.o0
    public final Object j() {
        return new byte[0];
    }

    @Override // wl.o0
    public final void k(InterfaceC5073b encoder, Object obj, int i10) {
        byte[] content = (byte[]) obj;
        Intrinsics.d(encoder, "encoder");
        Intrinsics.d(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            byte b7 = content[i11];
            za.f fVar = (za.f) encoder;
            C5165n0 descriptor = this.f57235b;
            Intrinsics.d(descriptor, "descriptor");
            fVar.G(descriptor, i11);
            fVar.f(b7);
        }
    }
}
