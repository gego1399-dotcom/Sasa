package id;

import Rd.A0;

/* renamed from: id.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3754b {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f47126a = "0123456789abcdef".toCharArray();

    public final boolean equals(Object obj) {
        boolean z5;
        if (obj instanceof AbstractC3754b) {
            byte[] bArr = ((C3753a) this).f47125b;
            int length = bArr.length * 8;
            byte[] bArr2 = ((C3753a) ((AbstractC3754b) obj)).f47125b;
            if (length == bArr2.length * 8) {
                if (bArr.length != bArr2.length) {
                    z5 = false;
                } else {
                    z5 = true;
                    for (int i10 = 0; i10 < bArr.length; i10++) {
                        z5 &= bArr[i10] == bArr2[i10];
                    }
                }
                if (z5) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        byte[] bArr = ((C3753a) this).f47125b;
        if (bArr.length * 8 >= 32) {
            boolean z5 = bArr.length >= 4;
            int length = bArr.length;
            if (z5) {
                return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
            }
            throw new IllegalStateException(A0.C("HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", Integer.valueOf(length)));
        }
        int i10 = bArr[0] & 255;
        for (int i11 = 1; i11 < bArr.length; i11++) {
            i10 |= (bArr[i11] & 255) << (i11 * 8);
        }
        return i10;
    }

    public final String toString() {
        byte[] bArr = ((C3753a) this).f47125b;
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b7 : bArr) {
            char[] cArr = f47126a;
            sb2.append(cArr[(b7 >> 4) & 15]);
            sb2.append(cArr[b7 & 15]);
        }
        return sb2.toString();
    }
}
