package h0;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class z0 {
    public static final int a(int i10, int[] iArr) {
        return iArr[(i10 * 5) + 3];
    }

    public static final int b(ArrayList arrayList, int i10, int i11) {
        int e10 = e(arrayList, i10, i11);
        return e10 >= 0 ? e10 : -(e10 + 1);
    }

    public static final int c(int i10, int[] iArr) {
        int i11 = i10 * 5;
        return Integer.bitCount(iArr[i11 + 1] >> 28) + iArr[i11 + 4];
    }

    public static final void d(int i10, int i11, int[] iArr) {
        if (i11 >= 0) {
        }
        int i12 = (i10 * 5) + 1;
        iArr[i12] = i11 | (iArr[i12] & (-67108864));
    }

    public static final int e(ArrayList arrayList, int i10, int i11) {
        int size = arrayList.size() - 1;
        int i12 = 0;
        while (i12 <= size) {
            int i13 = (i12 + size) >>> 1;
            int i14 = ((C3472a) arrayList.get(i13)).f45780a;
            if (i14 < 0) {
                i14 += i11;
            }
            int e10 = Intrinsics.e(i14, i10);
            if (e10 < 0) {
                i12 = i13 + 1;
            } else {
                if (e10 <= 0) {
                    return i13;
                }
                size = i13 - 1;
            }
        }
        return -(i12 + 1);
    }

    public static final void f() {
        throw new ConcurrentModificationException();
    }
}
