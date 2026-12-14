package wl;

import kotlin.jvm.internal.Intrinsics;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;

/* loaded from: classes4.dex */
public final class U extends o0 {

    /* renamed from: c, reason: collision with root package name */
    public static final U f57176c = new U(V.f57177a);

    @Override // wl.AbstractC5138a
    public final int d(Object obj) {
        long[] jArr = (long[]) obj;
        Intrinsics.d(jArr, "<this>");
        return jArr.length;
    }

    @Override // wl.AbstractC5170t, wl.AbstractC5138a
    public final void f(InterfaceC5072a interfaceC5072a, int i10, Object obj) {
        T builder = (T) obj;
        Intrinsics.d(builder, "builder");
        long e10 = interfaceC5072a.e(this.f57235b, i10);
        builder.b(builder.d() + 1);
        long[] jArr = builder.f57174a;
        int i11 = builder.f57175b;
        builder.f57175b = i11 + 1;
        jArr[i11] = e10;
    }

    @Override // wl.AbstractC5138a
    public final Object g(Object obj) {
        long[] jArr = (long[]) obj;
        Intrinsics.d(jArr, "<this>");
        T t9 = new T();
        t9.f57174a = jArr;
        t9.f57175b = jArr.length;
        t9.b(10);
        return t9;
    }

    @Override // wl.o0
    public final Object j() {
        return new long[0];
    }

    @Override // wl.o0
    public final void k(InterfaceC5073b encoder, Object obj, int i10) {
        long[] content = (long[]) obj;
        Intrinsics.d(encoder, "encoder");
        Intrinsics.d(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            ((za.f) encoder).J(this.f57235b, i11, content[i11]);
        }
    }
}
