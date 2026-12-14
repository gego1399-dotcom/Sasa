package y;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: y.B, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5244B extends AbstractC5274q {
    public C5244B(int i10) {
        this.f57941a = i10 == 0 ? AbstractC5275s.f57944a : new long[i10];
    }

    public final void a(long j10) {
        int i10 = this.f57942b + 1;
        long[] jArr = this.f57941a;
        if (jArr.length < i10) {
            long[] copyOf = Arrays.copyOf(jArr, Math.max(i10, (jArr.length * 3) / 2));
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57941a = copyOf;
        }
        long[] jArr2 = this.f57941a;
        int i11 = this.f57942b;
        jArr2[i11] = j10;
        this.f57942b = i11 + 1;
    }
}
