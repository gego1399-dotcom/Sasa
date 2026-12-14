package lf;

/* renamed from: lf.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4156b {

    /* renamed from: a, reason: collision with root package name */
    public final C4155a f51437a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f51438b;

    public C4156b(C4155a c4155a, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f51437a = c4155a;
        int length = iArr.length;
        int i10 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f51438b = iArr;
            return;
        }
        while (i10 < length && iArr[i10] == 0) {
            i10++;
        }
        if (i10 == length) {
            this.f51438b = new int[]{0};
            return;
        }
        int i11 = length - i10;
        int[] iArr2 = new int[i11];
        this.f51438b = iArr2;
        System.arraycopy(iArr, i10, iArr2, 0, i11);
    }

    public final C4156b a(C4156b c4156b) {
        C4155a c4155a = c4156b.f51437a;
        C4155a c4155a2 = this.f51437a;
        if (!c4155a2.equals(c4155a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        int[] iArr = this.f51438b;
        if (iArr[0] == 0) {
            return c4156b;
        }
        int[] iArr2 = c4156b.f51438b;
        if (iArr2[0] == 0) {
            return this;
        }
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i10 = length; i10 < iArr.length; i10++) {
            iArr3[i10] = iArr2[i10 - length] ^ iArr[i10];
        }
        return new C4156b(c4155a2, iArr3);
    }

    public final int b() {
        return this.f51438b.length - 1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(b() * 8);
        for (int b7 = b(); b7 >= 0; b7--) {
            int[] iArr = this.f51438b;
            int i10 = iArr[(iArr.length - 1) - b7];
            if (i10 != 0) {
                if (i10 < 0) {
                    sb2.append(" - ");
                    i10 = -i10;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (b7 == 0 || i10 != 1) {
                    C4155a c4155a = this.f51437a;
                    if (i10 == 0) {
                        c4155a.getClass();
                        throw new IllegalArgumentException();
                    }
                    int i11 = c4155a.f51432b[i10];
                    if (i11 == 0) {
                        sb2.append('1');
                    } else if (i11 == 1) {
                        sb2.append('a');
                    } else {
                        sb2.append("a^");
                        sb2.append(i11);
                    }
                }
                if (b7 != 0) {
                    if (b7 == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(b7);
                    }
                }
            }
        }
        return sb2.toString();
    }
}
