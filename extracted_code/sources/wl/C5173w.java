package wl;

import kotlin.jvm.internal.Intrinsics;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;

/* renamed from: wl.w, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5173w extends o0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C5173w f57254c = new C5173w(C5174x.f57256a);

    @Override // wl.AbstractC5138a
    public final int d(Object obj) {
        double[] dArr = (double[]) obj;
        Intrinsics.d(dArr, "<this>");
        return dArr.length;
    }

    @Override // wl.AbstractC5170t, wl.AbstractC5138a
    public final void f(InterfaceC5072a interfaceC5072a, int i10, Object obj) {
        C5172v builder = (C5172v) obj;
        Intrinsics.d(builder, "builder");
        double F5 = interfaceC5072a.F(this.f57235b, i10);
        builder.b(builder.d() + 1);
        double[] dArr = builder.f57250a;
        int i11 = builder.f57251b;
        builder.f57251b = i11 + 1;
        dArr[i11] = F5;
    }

    @Override // wl.AbstractC5138a
    public final Object g(Object obj) {
        double[] dArr = (double[]) obj;
        Intrinsics.d(dArr, "<this>");
        C5172v c5172v = new C5172v();
        c5172v.f57250a = dArr;
        c5172v.f57251b = dArr.length;
        c5172v.b(10);
        return c5172v;
    }

    @Override // wl.o0
    public final Object j() {
        return new double[0];
    }

    @Override // wl.o0
    public final void k(InterfaceC5073b encoder, Object obj, int i10) {
        double[] content = (double[]) obj;
        Intrinsics.d(encoder, "encoder");
        Intrinsics.d(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            ((za.f) encoder).F(this.f57235b, i11, content[i11]);
        }
    }
}
