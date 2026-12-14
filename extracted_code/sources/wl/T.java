package wl;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class T extends AbstractC5163m0 {

    /* renamed from: a, reason: collision with root package name */
    public long[] f57174a;

    /* renamed from: b, reason: collision with root package name */
    public int f57175b;

    @Override // wl.AbstractC5163m0
    public final Object a() {
        long[] copyOf = Arrays.copyOf(this.f57174a, this.f57175b);
        Intrinsics.c(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // wl.AbstractC5163m0
    public final void b(int i10) {
        long[] jArr = this.f57174a;
        if (jArr.length < i10) {
            int length = jArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            long[] copyOf = Arrays.copyOf(jArr, i10);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57174a = copyOf;
        }
    }

    @Override // wl.AbstractC5163m0
    public final int d() {
        return this.f57175b;
    }
}
