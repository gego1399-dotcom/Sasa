package y;

import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class y extends AbstractC5269l {
    public y(int i10) {
        this.f57931a = i10 == 0 ? AbstractC5273p.f57940a : new int[i10];
    }

    public final void c(int i10) {
        d(this.f57932b + 1);
        int[] iArr = this.f57931a;
        int i11 = this.f57932b;
        iArr[i11] = i10;
        this.f57932b = i11 + 1;
    }

    public final void d(int i10) {
        int[] iArr = this.f57931a;
        if (iArr.length < i10) {
            int[] copyOf = Arrays.copyOf(iArr, Math.max(i10, (iArr.length * 3) / 2));
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57931a = copyOf;
        }
    }

    public final void e(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f57932b)) {
            pj.c.h("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.f57931a;
        int i12 = iArr[i10];
        if (i10 != i11 - 1) {
            ArraysKt.v(i10, i10 + 1, iArr, iArr, i11);
        }
        this.f57932b--;
    }

    public final void f(int i10, int i11) {
        if (i10 < 0 || i10 >= this.f57932b) {
            pj.c.h("Index must be between 0 and size");
            throw null;
        }
        int[] iArr = this.f57931a;
        int i12 = iArr[i10];
        iArr[i10] = i11;
    }

    public /* synthetic */ y() {
        this(16);
    }
}
