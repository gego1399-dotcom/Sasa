package ld;

import java.util.Arrays;

/* renamed from: ld.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4154c {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f51386a;

    static {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i10 = 0; i10 < 10; i10++) {
            bArr[i10 + 48] = (byte) i10;
        }
        for (int i11 = 0; i11 < 26; i11++) {
            byte b7 = (byte) (i11 + 10);
            bArr[i11 + 65] = b7;
            bArr[i11 + 97] = b7;
        }
        f51386a = bArr;
    }
}
