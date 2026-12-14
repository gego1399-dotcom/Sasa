package Bd;

/* loaded from: classes3.dex */
public final class g extends f {

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f1954f = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

    /* renamed from: c, reason: collision with root package name */
    public int f1955c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1956d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f1957e;

    public g(byte[] bArr) {
        this.f1953b = bArr;
        this.f1957e = f1954f;
        this.f1955c = 0;
        this.f1956d = 0;
    }

    public final boolean A(int i10, byte[] bArr) {
        int i11 = this.f1955c;
        if (i11 == 6) {
            return false;
        }
        byte[] bArr2 = (byte[]) this.f1953b;
        int i12 = this.f1956d;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i10) {
            int[] iArr = this.f1957e;
            if (i11 == 0) {
                while (true) {
                    int i15 = i13 + 4;
                    if (i15 > i10 || (i12 = (iArr[bArr[i13] & 255] << 18) | (iArr[bArr[i13 + 1] & 255] << 12) | (iArr[bArr[i13 + 2] & 255] << 6) | iArr[bArr[i13 + 3] & 255]) < 0) {
                        break;
                    }
                    bArr2[i14 + 2] = (byte) i12;
                    bArr2[i14 + 1] = (byte) (i12 >> 8);
                    bArr2[i14] = (byte) (i12 >> 16);
                    i14 += 3;
                    i13 = i15;
                }
                if (i13 >= i10) {
                    break;
                }
            }
            int i16 = i13 + 1;
            int i17 = iArr[bArr[i13] & 255];
            if (i11 != 0) {
                if (i11 == 1) {
                    if (i17 < 0) {
                        if (i17 != -1) {
                            this.f1955c = 6;
                            return false;
                        }
                    }
                    i12 = (i12 << 6) | i17;
                } else if (i11 == 2) {
                    if (i17 < 0) {
                        if (i17 == -2) {
                            bArr2[i14] = (byte) (i12 >> 4);
                            i14++;
                            i11 = 4;
                        } else if (i17 != -1) {
                            this.f1955c = 6;
                            return false;
                        }
                    }
                    i12 = (i12 << 6) | i17;
                } else if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 == 5 && i17 != -1) {
                            this.f1955c = 6;
                            return false;
                        }
                    } else if (i17 != -2) {
                        if (i17 != -1) {
                            this.f1955c = 6;
                            return false;
                        }
                    }
                } else if (i17 >= 0) {
                    int i18 = (i12 << 6) | i17;
                    bArr2[i14 + 2] = (byte) i18;
                    bArr2[i14 + 1] = (byte) (i18 >> 8);
                    bArr2[i14] = (byte) (i18 >> 16);
                    i14 += 3;
                    i12 = i18;
                    i11 = 0;
                } else if (i17 == -2) {
                    bArr2[i14 + 1] = (byte) (i12 >> 2);
                    bArr2[i14] = (byte) (i12 >> 10);
                    i14 += 2;
                    i11 = 5;
                } else if (i17 != -1) {
                    this.f1955c = 6;
                    return false;
                }
                i11++;
            } else if (i17 >= 0) {
                i11++;
                i12 = i17;
            } else if (i17 != -1) {
                this.f1955c = 6;
                return false;
            }
            i13 = i16;
        }
        if (i11 == 1) {
            this.f1955c = 6;
            return false;
        }
        if (i11 == 2) {
            bArr2[i14] = (byte) (i12 >> 4);
            i14++;
        } else if (i11 == 3) {
            int i19 = i14 + 1;
            bArr2[i14] = (byte) (i12 >> 10);
            i14 += 2;
            bArr2[i19] = (byte) (i12 >> 2);
        } else if (i11 == 4) {
            this.f1955c = 6;
            return false;
        }
        this.f1955c = i11;
        this.f1952a = i14;
        return true;
    }
}
