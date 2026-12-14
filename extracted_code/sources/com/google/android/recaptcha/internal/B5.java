package com.google.android.recaptcha.internal;

import java.nio.charset.StandardCharsets;

/* loaded from: classes3.dex */
public final class B5 extends M6 {

    /* renamed from: d, reason: collision with root package name */
    public static final B5 f31553d = new B5();

    public static long H(long j10, long j11) {
        long j12 = (j11 ^ j10) * (-4132994306676758123L);
        long j13 = (j10 ^ (j12 ^ (j12 >>> 47))) * (-4132994306676758123L);
        return (j13 ^ (j13 >>> 47)) * (-4132994306676758123L);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.recaptcha.internal.I5, java.lang.Enum] */
    public static void I(byte[] bArr, int i10, long j10, long j11, long[] jArr) {
        ?? r02 = L5.f31828a;
        long a2 = r02.a(i10, bArr) + j10;
        long a10 = r02.a(i10 + 8, bArr);
        long a11 = r02.a(i10 + 16, bArr);
        long a12 = r02.a(i10 + 24, bArr);
        long j12 = a10 + a2 + a11;
        long rotateRight = Long.rotateRight(j12, 23) + Long.rotateRight(j11 + a2 + a12, 51);
        jArr[0] = j12 + a12;
        jArr[1] = rotateRight + a2;
    }

    @Override // com.google.android.recaptcha.internal.M6
    public final E5 c(String str) {
        byte[] bytes = str.toString().getBytes(StandardCharsets.UTF_8);
        return l(bytes.length, bytes);
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [com.google.android.recaptcha.internal.I5, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.google.android.recaptcha.internal.I5, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.google.android.recaptcha.internal.I5, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v29, types: [com.google.android.recaptcha.internal.I5, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v18, types: [com.google.android.recaptcha.internal.I5, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.google.android.recaptcha.internal.I5, java.lang.Enum] */
    @Override // com.google.android.recaptcha.internal.M6
    public final D5 l(int i10, byte[] bArr) {
        long j10;
        long j11;
        long j12;
        long j13;
        long rotateRight;
        long[] jArr;
        long H4;
        int i11;
        long j14;
        byte[] bArr2 = bArr;
        M6.x(0, i10, bArr2.length);
        if (i10 <= 32) {
            long j15 = -4132994306676758123L;
            long j16 = (i10 * (-4132994306676758123L)) ^ (-1397348546323613475L);
            int i12 = 0;
            while (true) {
                if (i12 >= (i10 & (-8))) {
                    break;
                }
                long a2 = L5.f31828a.a(i12, bArr2) * (-4132994306676758123L);
                j16 = (j16 ^ ((a2 ^ (a2 >>> 47)) * (-4132994306676758123L))) * (-4132994306676758123L);
                i12 += 8;
            }
            int i13 = i10 & 7;
            if (i13 != 0) {
                Enum r15 = L5.f31828a;
                int i14 = 0;
                long j17 = 0;
                while (i14 < Math.min(i13, 8)) {
                    j17 |= (bArr2[r7 + i14] & 255) << (i14 * 8);
                    i14++;
                    j15 = j15;
                }
                j14 = j15;
                j16 = (j16 ^ j17) * j14;
            } else {
                j14 = -4132994306676758123L;
            }
            long j18 = (j16 ^ (j16 >>> 47)) * j14;
            H4 = j18 ^ (j18 >>> 47);
            i11 = 8;
            j10 = -6505348102511208375L;
            j11 = 0;
        } else {
            if (i10 <= 64) {
                ?? r32 = L5.f31828a;
                long a10 = r32.a(24, bArr2);
                int i15 = i10 - 16;
                j11 = 0;
                long a11 = ((i10 + r32.a(i15, bArr2)) * (-6505348102511208375L)) + r32.a(0, bArr2);
                j10 = -6505348102511208375L;
                long rotateRight2 = Long.rotateRight(a11 + a10, 52);
                long rotateRight3 = Long.rotateRight(a11, 37);
                long a12 = r32.a(8, bArr2) + a11;
                long rotateRight4 = Long.rotateRight(a12, 7) + rotateRight3;
                long a13 = r32.a(16, bArr2) + a12;
                long j19 = a10 + a13;
                long rotateRight5 = Long.rotateRight(a13, 31) + rotateRight2;
                long a14 = r32.a(i10 - 32, bArr2) + r32.a(16, bArr2);
                long a15 = r32.a(i10 - 8, bArr2);
                long rotateRight6 = Long.rotateRight(a14 + a15, 52);
                long rotateRight7 = Long.rotateRight(a14, 37);
                long a16 = r32.a(i10 - 24, bArr2) + a14;
                long rotateRight8 = Long.rotateRight(a16, 7) + rotateRight7;
                long a17 = r32.a(i15, bArr2) + a16;
                long j20 = rotateRight5 + rotateRight4;
                long rotateRight9 = ((Long.rotateRight(a17, 31) + rotateRight6 + rotateRight8 + j19) * (-4288712594273399085L)) + ((a17 + a15 + j20) * (-6505348102511208375L));
                long j21 = ((rotateRight9 ^ (rotateRight9 >>> 47)) * (-6505348102511208375L)) + j20;
                H4 = (j21 ^ (j21 >>> 47)) * (-4288712594273399085L);
            } else {
                j10 = -6505348102511208375L;
                j11 = 0;
                ?? r33 = L5.f31828a;
                long a18 = r33.a(0, bArr2);
                long a19 = r33.a(i10 - 16, bArr2) ^ (-8261664234251669945L);
                long a20 = r33.a(i10 - 56, bArr2) ^ (-6505348102511208375L);
                long j22 = i10;
                long[] jArr2 = new long[2];
                long[] jArr3 = new long[2];
                I(bArr2, i10 - 64, j22, a19, jArr2);
                bArr2 = bArr;
                I(bArr2, i10 - 32, j22 * (-8261664234251669945L), -6505348102511208375L, jArr3);
                long j23 = jArr2[1];
                long j24 = ((j23 ^ (j23 >>> 47)) * (-8261664234251669945L)) + a20;
                long rotateRight10 = Long.rotateRight(a18 + j24, 39) * (-8261664234251669945L);
                long rotateRight11 = Long.rotateRight(a19, 33) * (-8261664234251669945L);
                int i16 = (i10 - 1) & (-64);
                char c2 = 0;
                int i17 = 0;
                while (true) {
                    long j25 = rotateRight10 + rotateRight11 + jArr2[c2];
                    ?? r13 = L5.f31828a;
                    long rotateRight12 = Long.rotateRight(r13.a(i17 + 16, bArr2) + j25, 37) * (-8261664234251669945L);
                    long rotateRight13 = Long.rotateRight(r13.a(i17 + 48, bArr2) + rotateRight11 + jArr2[1], 42) * (-8261664234251669945L);
                    j12 = jArr3[1] ^ rotateRight12;
                    c2 = 0;
                    j13 = rotateRight13 ^ jArr2[0];
                    rotateRight = Long.rotateRight(j24 ^ jArr3[0], 33);
                    I(bArr2, i17, jArr2[1] * (-8261664234251669945L), jArr3[0] + j12, jArr2);
                    bArr2 = bArr;
                    jArr = jArr3;
                    I(bArr2, i17 + 32, rotateRight + jArr3[1], j13, jArr);
                    i17 += 64;
                    i16 -= 64;
                    if (i16 == 0) {
                        break;
                    }
                    jArr3 = jArr;
                    j24 = j12;
                    rotateRight11 = j13;
                    rotateRight10 = rotateRight;
                }
                H4 = H(((j13 ^ (j13 >>> 47)) * (-8261664234251669945L)) + H(jArr2[0], jArr[0]) + j12, H(jArr2[1], jArr[1]) + rotateRight);
            }
            i11 = 8;
        }
        long H10 = H(H4 + (i10 >= 9 ? L5.f31828a.a(i10 - 8, bArr2) : j10), i10 >= i11 ? L5.f31828a.a(0, bArr2) : j10);
        if (H10 != j11) {
            if (H10 == 1) {
                H10 = 1;
            }
            char[] cArr = E5.f31639a;
            return new D5(H10);
        }
        H10 -= 2;
        char[] cArr2 = E5.f31639a;
        return new D5(H10);
    }

    public final String toString() {
        return "Hashing.fingerprint2011()";
    }
}
