package Ak;

/* loaded from: classes4.dex */
public abstract class G {

    /* renamed from: a, reason: collision with root package name */
    public static final E f865a = new E(0);

    /* renamed from: b, reason: collision with root package name */
    public static final F f866b = new F(0);

    public static int a(int i10, int i11) {
        if (i10 > -12 || i11 > -65) {
            return -1;
        }
        return i10 ^ (i11 << 8);
    }

    public static int b(int i10, int i11, byte[] bArr) {
        byte b7 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 == 0) {
            if (b7 > -12) {
                return -1;
            }
            return b7;
        }
        if (i12 == 1) {
            return a(b7, bArr[i10]);
        }
        if (i12 != 2) {
            throw new AssertionError();
        }
        byte b8 = bArr[i10];
        byte b10 = bArr[i10 + 1];
        if (b7 > -12 || b8 > -65 || b10 > -65) {
            return -1;
        }
        return (b10 << 16) ^ ((b8 << 8) ^ b7);
    }

    public static int c(int i10, int i11, byte[] bArr) {
        while (i10 < i11 && bArr[i10] >= 0) {
            i10++;
        }
        if (i10 >= i11) {
            return 0;
        }
        while (i10 < i11) {
            int i12 = i10 + 1;
            byte b7 = bArr[i10];
            if (b7 >= 0) {
                i10 = i12;
            } else if (b7 < -32) {
                if (i12 >= i11) {
                    return b7;
                }
                if (b7 < -62) {
                    return -1;
                }
                i10 += 2;
                if (bArr[i12] > -65) {
                    return -1;
                }
            } else if (b7 < -16) {
                if (i12 >= i11 - 1) {
                    return b(i12, i11, bArr);
                }
                int i13 = i10 + 2;
                byte b8 = bArr[i12];
                if (b8 > -65) {
                    return -1;
                }
                if (b7 == -32 && b8 < -96) {
                    return -1;
                }
                if (b7 == -19 && b8 >= -96) {
                    return -1;
                }
                i10 += 3;
                if (bArr[i13] > -65) {
                    return -1;
                }
            } else {
                if (i12 >= i11 - 2) {
                    return b(i12, i11, bArr);
                }
                int i14 = i10 + 2;
                byte b10 = bArr[i12];
                if (b10 > -65) {
                    return -1;
                }
                if ((((b10 + 112) + (b7 << 28)) >> 30) != 0) {
                    return -1;
                }
                int i15 = i10 + 3;
                if (bArr[i14] > -65) {
                    return -1;
                }
                i10 += 4;
                if (bArr[i15] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }
}
