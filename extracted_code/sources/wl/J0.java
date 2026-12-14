package wl;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class J0 extends AbstractC5163m0 {

    /* renamed from: a, reason: collision with root package name */
    public short[] f57156a;

    /* renamed from: b, reason: collision with root package name */
    public int f57157b;

    @Override // wl.AbstractC5163m0
    public final Object a() {
        short[] copyOf = Arrays.copyOf(this.f57156a, this.f57157b);
        Intrinsics.c(copyOf, "copyOf(...)");
        return new kotlin.t(copyOf);
    }

    @Override // wl.AbstractC5163m0
    public final void b(int i10) {
        short[] sArr = this.f57156a;
        if (sArr.length < i10) {
            int length = sArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            short[] copyOf = Arrays.copyOf(sArr, i10);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57156a = copyOf;
        }
    }

    @Override // wl.AbstractC5163m0
    public final int d() {
        return this.f57157b;
    }
}
