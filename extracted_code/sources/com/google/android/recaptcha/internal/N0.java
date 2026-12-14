package com.google.android.recaptcha.internal;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* loaded from: classes3.dex */
public abstract class N0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f31863a = 0;

    static {
        Charset charset = StandardCharsets.UTF_16;
    }

    public static int a(int i10, int i11) {
        if (i10 % 2 != 0) {
            return (i10 | i11) - (i10 & i11);
        }
        return ((~i10) & i11) | ((~i11) & i10);
    }

    public static final void b(int i10, int i11, int i12, int i13, int[] iArr) {
        int i14 = iArr[i10] + iArr[i11];
        iArr[i10] = i14;
        int a2 = a(iArr[i12], i14);
        iArr[i12] = (a2 << i13) | (a2 >>> (32 - i13));
    }

    public static final void c(int i10, int i11, int i12, int i13, int[] iArr) {
        b(i10, i11, i13, 16, iArr);
        b(i12, i13, i11, 12, iArr);
        b(i10, i11, i13, 8, iArr);
        b(i12, i13, i11, 7, iArr);
    }

    public static final int d(int i10, byte[] bArr) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }
}
