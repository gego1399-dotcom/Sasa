package wf;

import j0.f;

/* renamed from: wf.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC5109a {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f57032a = "0123456789ABCDEF".toCharArray();

    public static byte[] a(String str) {
        char[] charArray = str.toCharArray();
        if ((charArray.length & 1) != 0) {
            throw new IllegalArgumentException("Odd number of characters.");
        }
        byte[] bArr = new byte[charArray.length >> 1];
        int i10 = 0;
        int i11 = 0;
        while (i10 < charArray.length) {
            int digit = Character.digit(charArray[i10], 16);
            if (digit == -1) {
                throw new IllegalArgumentException(f.f(i10, "Illegal hexadecimal character at index "));
            }
            int i12 = i10 + 1;
            int digit2 = Character.digit(charArray[i12], 16);
            if (digit2 == -1) {
                throw new IllegalArgumentException(f.f(i12, "Illegal hexadecimal character at index "));
            }
            i10 += 2;
            bArr[i11] = (byte) (((digit << 4) | digit2) & 255);
            i11++;
        }
        return bArr;
    }

    public static String b(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b7 : bArr) {
            char[] cArr = f57032a;
            sb2.append(cArr[(b7 >> 4) & 15]);
            sb2.append(cArr[b7 & 15]);
        }
        return sb2.toString();
    }
}
