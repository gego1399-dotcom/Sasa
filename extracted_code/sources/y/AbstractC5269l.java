package y;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: y.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC5269l {

    /* renamed from: a, reason: collision with root package name */
    public int[] f57931a;

    /* renamed from: b, reason: collision with root package name */
    public int f57932b;

    public final int a(int i10) {
        if (i10 >= 0 && i10 < this.f57932b) {
            return this.f57931a[i10];
        }
        pj.c.h("Index must be between 0 and size");
        throw null;
    }

    public final int b() {
        int i10 = this.f57932b;
        if (i10 != 0) {
            return this.f57931a[i10 - 1];
        }
        pj.c.i("IntList is empty.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC5269l) {
            AbstractC5269l abstractC5269l = (AbstractC5269l) obj;
            int i10 = abstractC5269l.f57932b;
            int i11 = this.f57932b;
            if (i10 == i11) {
                int[] iArr = this.f57931a;
                int[] iArr2 = abstractC5269l.f57931a;
                Qj.g U12 = androidx.room.I.U1(0, i11);
                int i12 = U12.f12957a;
                int i13 = U12.f12958b;
                if (i12 > i13) {
                    return true;
                }
                while (iArr[i12] == iArr2[i12]) {
                    if (i12 == i13) {
                        return true;
                    }
                    i12++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f57931a;
        int i10 = this.f57932b;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += Integer.hashCode(iArr[i12]) * 31;
        }
        return i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        int[] iArr = this.f57931a;
        int i10 = this.f57932b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                sb2.append((CharSequence) "]");
                break;
            }
            int i12 = iArr[i11];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append(i12);
            i11++;
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }
}
