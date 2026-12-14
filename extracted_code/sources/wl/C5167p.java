package wl;

import kotlin.jvm.internal.Intrinsics;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;

/* renamed from: wl.p, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5167p extends o0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C5167p f57236c = new C5167p(C5168q.f57239a);

    @Override // wl.AbstractC5138a
    public final int d(Object obj) {
        char[] cArr = (char[]) obj;
        Intrinsics.d(cArr, "<this>");
        return cArr.length;
    }

    @Override // wl.AbstractC5170t, wl.AbstractC5138a
    public final void f(InterfaceC5072a interfaceC5072a, int i10, Object obj) {
        C5166o builder = (C5166o) obj;
        Intrinsics.d(builder, "builder");
        char y6 = interfaceC5072a.y(this.f57235b, i10);
        builder.b(builder.d() + 1);
        char[] cArr = builder.f57233a;
        int i11 = builder.f57234b;
        builder.f57234b = i11 + 1;
        cArr[i11] = y6;
    }

    @Override // wl.AbstractC5138a
    public final Object g(Object obj) {
        char[] cArr = (char[]) obj;
        Intrinsics.d(cArr, "<this>");
        C5166o c5166o = new C5166o();
        c5166o.f57233a = cArr;
        c5166o.f57234b = cArr.length;
        c5166o.b(10);
        return c5166o;
    }

    @Override // wl.o0
    public final Object j() {
        return new char[0];
    }

    @Override // wl.o0
    public final void k(InterfaceC5073b encoder, Object obj, int i10) {
        char[] content = (char[]) obj;
        Intrinsics.d(encoder, "encoder");
        Intrinsics.d(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            char c2 = content[i11];
            za.f fVar = (za.f) encoder;
            C5165n0 descriptor = this.f57235b;
            Intrinsics.d(descriptor, "descriptor");
            fVar.G(descriptor, i11);
            fVar.q(c2);
        }
    }
}
