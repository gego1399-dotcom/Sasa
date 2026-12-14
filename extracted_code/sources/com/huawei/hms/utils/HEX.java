package com.huawei.hms.utils;

/* loaded from: classes4.dex */
public final class HEX {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f35063a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b, reason: collision with root package name */
    private static final char[] f35064b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private HEX() {
    }

    private static char[] a(byte[] bArr, char[] cArr) {
        if (bArr == null) {
            return new char[0];
        }
        char[] cArr2 = new char[bArr.length << 1];
        int i10 = 0;
        for (byte b7 : bArr) {
            int i11 = i10 + 1;
            cArr2[i10] = cArr[(b7 & 240) >>> 4];
            i10 += 2;
            cArr2[i11] = cArr[b7 & 15];
        }
        return cArr2;
    }

    public static char[] encodeHex(byte[] bArr) {
        return encodeHex(bArr, false);
    }

    public static String encodeHexString(byte[] bArr, boolean z5) {
        return new String(encodeHex(bArr, z5));
    }

    public static char[] encodeHex(byte[] bArr, boolean z5) {
        return a(bArr, z5 ? f35064b : f35063a);
    }
}
