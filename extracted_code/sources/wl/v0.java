package wl;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class v0 extends AbstractC5163m0 {

    /* renamed from: a, reason: collision with root package name */
    public short[] f57252a;

    /* renamed from: b, reason: collision with root package name */
    public int f57253b;

    @Override // wl.AbstractC5163m0
    public final Object a() {
        short[] copyOf = Arrays.copyOf(this.f57252a, this.f57253b);
        Intrinsics.c(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // wl.AbstractC5163m0
    public final void b(int i10) {
        short[] sArr = this.f57252a;
        if (sArr.length < i10) {
            int length = sArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            short[] copyOf = Arrays.copyOf(sArr, i10);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57252a = copyOf;
        }
    }

    @Override // wl.AbstractC5163m0
    public final int d() {
        return this.f57253b;
    }
}
