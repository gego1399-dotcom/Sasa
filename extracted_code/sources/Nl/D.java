package Nl;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public int f10866a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f10867b = new int[10];

    public final int a() {
        if ((this.f10866a & 128) != 0) {
            return this.f10867b[7];
        }
        return 65535;
    }

    public final void b(D other) {
        Intrinsics.d(other, "other");
        for (int i10 = 0; i10 < 10; i10++) {
            if (((1 << i10) & other.f10866a) != 0) {
                c(i10, other.f10867b[i10]);
            }
        }
    }

    public final void c(int i10, int i11) {
        if (i10 >= 0) {
            int[] iArr = this.f10867b;
            if (i10 >= iArr.length) {
                return;
            }
            this.f10866a = (1 << i10) | this.f10866a;
            iArr[i10] = i11;
        }
    }
}
