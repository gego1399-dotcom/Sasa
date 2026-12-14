package Wl;

import A.B;
import Vl.AbstractC1011b;
import Vl.C1019j;
import Vl.C1022m;
import Vl.F;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f18098a;

    /* renamed from: b, reason: collision with root package name */
    public static final long[] f18099b;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(kotlin.text.a.f50919a);
        Intrinsics.c(bytes, "getBytes(...)");
        f18098a = bytes;
        f18099b = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    public static final long a(C1019j c1019j, C1022m bytes, long j10, long j11, int i10) {
        F f6;
        byte[] bArr;
        long j12 = j10;
        long j13 = j11;
        Intrinsics.d(bytes, "bytes");
        long j14 = i10;
        AbstractC1011b.e(bytes.c(), 0, j14);
        if (i10 <= 0) {
            throw new IllegalArgumentException("byteCount == 0");
        }
        long j15 = 0;
        if (j12 < 0) {
            throw new IllegalArgumentException(B.k(j12, "fromIndex < 0: ").toString());
        }
        if (j12 > j13) {
            StringBuilder n = j0.f.n("fromIndex > toIndex: ", j12, " > ");
            n.append(j13);
            throw new IllegalArgumentException(n.toString().toString());
        }
        long j16 = c1019j.f17162b;
        if (j13 > j16) {
            j13 = j16;
        }
        if (j12 == j13 || (f6 = c1019j.f17161a) == null) {
            return -1L;
        }
        if (j16 - j12 >= j12) {
            while (true) {
                long j17 = (f6.f17118c - f6.f17117b) + j15;
                if (j17 > j12) {
                    break;
                }
                f6 = f6.f17121f;
                Intrinsics.checkNotNull(f6);
                j15 = j17;
            }
            byte[] g8 = bytes.g();
            byte b7 = g8[0];
            long min = Math.min(j13, (c1019j.f17162b - j14) + 1);
            while (j15 < min) {
                byte[] bArr2 = f6.f17116a;
                int min2 = (int) Math.min(f6.f17118c, (f6.f17117b + min) - j15);
                for (int i11 = (int) ((f6.f17117b + j12) - j15); i11 < min2; i11++) {
                    if (bArr2[i11] == b7 && b(f6, i11 + 1, g8, 1, i10)) {
                        return (i11 - f6.f17117b) + j15;
                    }
                }
                j15 += f6.f17118c - f6.f17117b;
                f6 = f6.f17121f;
                Intrinsics.checkNotNull(f6);
                j12 = j15;
            }
            return -1L;
        }
        while (j16 > j12) {
            f6 = f6.f17122g;
            Intrinsics.checkNotNull(f6);
            j16 -= f6.f17118c - f6.f17117b;
        }
        byte[] g9 = bytes.g();
        byte b8 = g9[0];
        byte[] bArr3 = g9;
        long min3 = Math.min(j13, (c1019j.f17162b - j14) + 1);
        while (j16 < min3) {
            byte[] bArr4 = f6.f17116a;
            int min4 = (int) Math.min(f6.f17118c, (f6.f17117b + min3) - j16);
            int i12 = (int) ((f6.f17117b + j12) - j16);
            while (i12 < min4) {
                if (bArr4[i12] == b8) {
                    bArr = bArr3;
                    if (b(f6, i12 + 1, bArr, 1, i10)) {
                        return (i12 - f6.f17117b) + j16;
                    }
                } else {
                    bArr = bArr3;
                }
                i12++;
                bArr3 = bArr;
            }
            j16 += f6.f17118c - f6.f17117b;
            f6 = f6.f17121f;
            Intrinsics.checkNotNull(f6);
            j12 = j16;
        }
        return -1L;
    }

    public static final boolean b(F f6, int i10, byte[] bArr, int i11, int i12) {
        int i13 = f6.f17118c;
        byte[] bArr2 = f6.f17116a;
        while (i11 < i12) {
            if (i10 == i13) {
                f6 = f6.f17121f;
                Intrinsics.checkNotNull(f6);
                byte[] bArr3 = f6.f17116a;
                bArr2 = bArr3;
                i10 = f6.f17117b;
                i13 = f6.f17118c;
            }
            if (bArr2[i10] != bArr[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public static final String c(C1019j c1019j, long j10) {
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (c1019j.e(j11) == 13) {
                String l10 = c1019j.l(j11, kotlin.text.a.f50919a);
                c1019j.skip(2L);
                return l10;
            }
        }
        String l11 = c1019j.l(j10, kotlin.text.a.f50919a);
        c1019j.skip(1L);
        return l11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x005c, code lost:
    
        if (r18 == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005e, code lost:
    
        return -2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int d(Vl.C1019j r16, Vl.z r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 173
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Wl.a.d(Vl.j, Vl.z, boolean):int");
    }
}
