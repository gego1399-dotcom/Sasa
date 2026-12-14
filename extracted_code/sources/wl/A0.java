package wl;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class A0 extends AbstractC5163m0 {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f57128a;

    /* renamed from: b, reason: collision with root package name */
    public int f57129b;

    @Override // wl.AbstractC5163m0
    public final Object a() {
        byte[] copyOf = Arrays.copyOf(this.f57128a, this.f57129b);
        Intrinsics.c(copyOf, "copyOf(...)");
        return new kotlin.n(copyOf);
    }

    @Override // wl.AbstractC5163m0
    public final void b(int i10) {
        byte[] bArr = this.f57128a;
        if (bArr.length < i10) {
            int length = bArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            byte[] copyOf = Arrays.copyOf(bArr, i10);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57128a = copyOf;
        }
    }

    @Override // wl.AbstractC5163m0
    public final int d() {
        return this.f57129b;
    }
}
