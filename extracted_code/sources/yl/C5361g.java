package yl;

/* renamed from: yl.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5361g {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f58609a = new char[117];

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f58610b = new byte[126];

    static {
        for (int i10 = 0; i10 < 32; i10++) {
        }
        a(8, 'b');
        a(9, 't');
        a(10, 'n');
        a(12, 'f');
        a(13, 'r');
        a(47, '/');
        a(34, '\"');
        a(92, '\\');
        byte[] bArr = f58610b;
        for (int i11 = 0; i11 < 33; i11++) {
            bArr[i11] = Byte.MAX_VALUE;
        }
        bArr[9] = 3;
        bArr[10] = 3;
        bArr[13] = 3;
        bArr[32] = 3;
        bArr[44] = 4;
        bArr[58] = 5;
        bArr[123] = 6;
        bArr[125] = 7;
        bArr[91] = 8;
        bArr[93] = 9;
        bArr[34] = 1;
        bArr[92] = 2;
    }

    public static void a(int i10, char c2) {
        if (c2 != 'u') {
            f58609a[c2] = (char) i10;
        }
    }
}
