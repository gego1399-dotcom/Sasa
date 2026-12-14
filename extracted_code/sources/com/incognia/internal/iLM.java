package com.incognia.internal;

/* loaded from: classes.dex */
public abstract class iLM {
    public static final void b(int[] iArr, byte[] bArr) {
        int i10 = 0;
        int i11 = 0;
        int i12 = 16;
        while (true) {
            int i13 = i12 - 1;
            if (i12 <= 0) {
                return;
            }
            int i14 = i11 + 3;
            int i15 = ((bArr[i11 + 1] & 255) << 16) | (bArr[i11] << 24) | ((bArr[i11 + 2] & 255) << 8);
            i11 += 4;
            iArr[i10] = i15 | (bArr[i14] & 255);
            i10++;
            i12 = i13;
        }
    }
}
