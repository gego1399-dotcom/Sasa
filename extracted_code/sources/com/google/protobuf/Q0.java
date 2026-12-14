package com.google.protobuf;

/* loaded from: classes3.dex */
public abstract class Q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final B0 f33405a;

    static {
        f33405a = (N0.f33400e && N0.f33399d && !AbstractC2651e.a()) ? new O0(1) : new O0(0);
    }

    public static int a(int i10, int i11, byte[] bArr) {
        byte b7 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 == 0) {
            if (b7 > -12) {
                return -1;
            }
            return b7;
        }
        if (i12 == 1) {
            return d(b7, bArr[i10]);
        }
        if (i12 == 2) {
            return e(b7, bArr[i10], bArr[i10 + 1]);
        }
        throw new AssertionError();
    }

    public static String b(int i10, int i11, byte[] bArr) {
        return f33405a.I(i10, i11, bArr);
    }

    public static int c(String str) {
        int length = str.length();
        int i10 = 0;
        int i11 = 0;
        while (i11 < length && str.charAt(i11) < 128) {
            i11++;
        }
        int i12 = length;
        while (true) {
            if (i11 >= length) {
                break;
            }
            char charAt = str.charAt(i11);
            if (charAt < 2048) {
                i12 += (127 - charAt) >>> 31;
                i11++;
            } else {
                int length2 = str.length();
                while (i11 < length2) {
                    char charAt2 = str.charAt(i11);
                    if (charAt2 < 2048) {
                        i10 += (127 - charAt2) >>> 31;
                    } else {
                        i10 += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i11) < 65536) {
                                throw new P0(i11, length2);
                            }
                            i11++;
                        }
                    }
                    i11++;
                }
                i12 += i10;
            }
        }
        if (i12 >= length) {
            return i12;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i12 + 4294967296L));
    }

    public static int d(int i10, int i11) {
        if (i10 > -12 || i11 > -65) {
            return -1;
        }
        return i10 ^ (i11 << 8);
    }

    public static int e(int i10, int i11, int i12) {
        if (i10 > -12 || i11 > -65 || i12 > -65) {
            return -1;
        }
        return (i10 ^ (i11 << 8)) ^ (i12 << 16);
    }

    public static boolean f(int i10, int i11, byte[] bArr) {
        return f33405a.Z(i10, i11, bArr) == 0;
    }
}
