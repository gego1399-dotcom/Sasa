package wl;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class L extends AbstractC5163m0 {

    /* renamed from: a, reason: collision with root package name */
    public int[] f57160a;

    /* renamed from: b, reason: collision with root package name */
    public int f57161b;

    @Override // wl.AbstractC5163m0
    public final Object a() {
        int[] copyOf = Arrays.copyOf(this.f57160a, this.f57161b);
        Intrinsics.c(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // wl.AbstractC5163m0
    public final void b(int i10) {
        int[] iArr = this.f57160a;
        if (iArr.length < i10) {
            int length = iArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            int[] copyOf = Arrays.copyOf(iArr, i10);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57160a = copyOf;
        }
    }

    @Override // wl.AbstractC5163m0
    public final int d() {
        return this.f57161b;
    }
}
