package com.huawei.hms.feature.dynamic.f;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f34027a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b, reason: collision with root package name */
    private static final char[] f34028b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static char[] a(byte[] bArr) {
        return a(bArr, false);
    }

    public static String b(byte[] bArr, boolean z5) {
        return new String(a(bArr, z5));
    }

    public static char[] a(byte[] bArr, boolean z5) {
        return a(bArr, z5 ? f34028b : f34027a);
    }

    private static char[] a(byte[] bArr, char[] cArr) {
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
}
