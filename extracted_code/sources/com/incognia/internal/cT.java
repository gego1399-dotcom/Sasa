package com.incognia.internal;

import java.io.UnsupportedEncodingException;

/* loaded from: classes.dex */
public abstract class cT {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ boolean f37044b = true;

    public static byte[] W(int i10, byte[] bArr) {
        int i11;
        int length = bArr.length;
        int i12 = 0;
        boolean z5 = (i10 & 1) == 0;
        boolean z6 = (i10 & 2) == 0;
        byte[] bArr2 = (i10 & 8) == 0 ? gjm.f37286b : gjm.f37285W;
        int i13 = z6 ? 19 : -1;
        int i14 = (length / 3) * 4;
        if (!z5) {
            int i15 = length % 3;
            if (i15 == 1) {
                i14 += 2;
            } else if (i15 == 2) {
                i14 += 3;
            }
        } else if (length % 3 > 0) {
            i14 += 4;
        }
        if (z6 && length > 0) {
            i14 += ((length - 1) / 57) + 1;
        }
        byte[] bArr3 = new byte[i14];
        int i16 = i13;
        int i17 = 0;
        while (true) {
            int i18 = i12 + 3;
            if (i18 > length) {
                break;
            }
            int i19 = (bArr[i12 + 2] & 255) | ((bArr[i12] & 255) << 16) | ((bArr[i12 + 1] & 255) << 8);
            bArr3[i17] = bArr2[(i19 >> 18) & 63];
            bArr3[i17 + 1] = bArr2[(i19 >> 12) & 63];
            bArr3[i17 + 2] = bArr2[(i19 >> 6) & 63];
            bArr3[i17 + 3] = bArr2[i19 & 63];
            int i20 = i17 + 4;
            i16--;
            if (i16 == 0) {
                i17 += 5;
                bArr3[i20] = 10;
                i16 = 19;
            } else {
                i17 = i20;
            }
            i12 = i18;
        }
        if (i12 == length - 1) {
            int i21 = i12 + 1;
            int i22 = (bArr[i12] & 255) << 4;
            bArr3[i17] = bArr2[(i22 >> 6) & 63];
            int i23 = i17 + 2;
            bArr3[i17 + 1] = bArr2[i22 & 63];
            if (z5) {
                int i24 = i17 + 3;
                bArr3[i23] = 61;
                i17 += 4;
                bArr3[i24] = 61;
            } else {
                i17 = i23;
            }
            if (z6) {
                bArr3[i17] = 10;
                i17++;
            }
            i12 = i21;
        } else if (i12 == length - 2) {
            int i25 = i12 + 1;
            int i26 = (bArr[i12] & 255) << 10;
            i12 += 2;
            int i27 = ((bArr[i25] & 255) << 2) | i26;
            bArr3[i17] = bArr2[(i27 >> 12) & 63];
            bArr3[i17 + 1] = bArr2[(i27 >> 6) & 63];
            int i28 = i17 + 3;
            bArr3[i17 + 2] = bArr2[i27 & 63];
            if (z5) {
                i17 += 4;
                bArr3[i28] = 61;
            } else {
                i17 = i28;
            }
            if (z6) {
                i11 = i17 + 1;
                bArr3[i17] = 10;
                i17 = i11;
            }
        } else if (z6 && i17 > 0 && i16 != 19) {
            i11 = i17 + 1;
            bArr3[i17] = 10;
            i17 = i11;
        }
        if (!gjm.f37287f9 && i12 != length) {
            throw new AssertionError();
        }
        if (f37044b || i17 == i14) {
            return bArr3;
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00db, code lost:
    
        if (r6 != 4) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] b(int r14, byte[] r15) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.cT.b(int, byte[]):byte[]");
    }

    public static String f9(int i10, byte[] bArr) {
        try {
            return new String(W(i10, bArr), "US-ASCII");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }
}
