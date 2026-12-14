package wl;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class D0 extends AbstractC5163m0 {

    /* renamed from: a, reason: collision with root package name */
    public int[] f57140a;

    /* renamed from: b, reason: collision with root package name */
    public int f57141b;

    @Override // wl.AbstractC5163m0
    public final Object a() {
        int[] copyOf = Arrays.copyOf(this.f57140a, this.f57141b);
        Intrinsics.c(copyOf, "copyOf(...)");
        return new kotlin.o(copyOf);
    }

    @Override // wl.AbstractC5163m0
    public final void b(int i10) {
        int[] iArr = this.f57140a;
        if (iArr.length < i10) {
            int length = iArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            int[] copyOf = Arrays.copyOf(iArr, i10);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57140a = copyOf;
        }
    }

    @Override // wl.AbstractC5163m0
    public final int d() {
        return this.f57141b;
    }
}
