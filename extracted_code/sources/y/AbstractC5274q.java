package y;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: y.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC5274q {

    /* renamed from: a, reason: collision with root package name */
    public long[] f57941a;

    /* renamed from: b, reason: collision with root package name */
    public int f57942b;

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC5274q) {
            AbstractC5274q abstractC5274q = (AbstractC5274q) obj;
            int i10 = abstractC5274q.f57942b;
            int i11 = this.f57942b;
            if (i10 == i11) {
                long[] jArr = this.f57941a;
                long[] jArr2 = abstractC5274q.f57941a;
                Qj.g U12 = androidx.room.I.U1(0, i11);
                int i12 = U12.f12957a;
                int i13 = U12.f12958b;
                if (i12 > i13) {
                    return true;
                }
                while (jArr[i12] == jArr2[i12]) {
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
        long[] jArr = this.f57941a;
        int i10 = this.f57942b;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += Long.hashCode(jArr[i12]) * 31;
        }
        return i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        long[] jArr = this.f57941a;
        int i10 = this.f57942b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                sb2.append((CharSequence) "]");
                break;
            }
            long j10 = jArr[i11];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append(j10);
            i11++;
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }
}
