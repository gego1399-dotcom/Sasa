package kf;

import java.util.Arrays;

/* renamed from: kf.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4039b implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final int f50655a;

    /* renamed from: b, reason: collision with root package name */
    public final int f50656b;

    /* renamed from: c, reason: collision with root package name */
    public final int f50657c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f50658d;

    public C4039b(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f50655a = i10;
        this.f50656b = i11;
        int i12 = (i10 + 31) / 32;
        this.f50657c = i12;
        this.f50658d = new int[i12 * i11];
    }

    public final boolean a(int i10, int i11) {
        return ((this.f50658d[(i10 / 32) + (i11 * this.f50657c)] >>> (i10 & 31)) & 1) != 0;
    }

    public final void b(int i10, int i11) {
        int i12 = (i10 / 32) + (i11 * this.f50657c);
        int[] iArr = this.f50658d;
        iArr[i12] = (1 << (i10 & 31)) | iArr[i12];
    }

    public final void c(int i10, int i11, int i12, int i13) {
        if (i11 < 0 || i10 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i13 <= 0 || i12 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i14 = i12 + i10;
        int i15 = i13 + i11;
        if (i15 > this.f50656b || i14 > this.f50655a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i11 < i15) {
            int i16 = this.f50657c * i11;
            for (int i17 = i10; i17 < i14; i17++) {
                int i18 = (i17 / 32) + i16;
                int[] iArr = this.f50658d;
                iArr[i18] = iArr[i18] | (1 << (i17 & 31));
            }
            i11++;
        }
    }

    public final Object clone() {
        return new C4039b(this.f50655a, this.f50656b, this.f50657c, (int[]) this.f50658d.clone());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4039b)) {
            return false;
        }
        C4039b c4039b = (C4039b) obj;
        return this.f50655a == c4039b.f50655a && this.f50656b == c4039b.f50656b && this.f50657c == c4039b.f50657c && Arrays.equals(this.f50658d, c4039b.f50658d);
    }

    public final int hashCode() {
        int i10 = this.f50655a;
        return Arrays.hashCode(this.f50658d) + (((((((i10 * 31) + i10) * 31) + this.f50656b) * 31) + this.f50657c) * 31);
    }

    public final String toString() {
        int i10 = this.f50655a;
        int i11 = this.f50656b;
        StringBuilder sb2 = new StringBuilder((i10 + 1) * i11);
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < i10; i13++) {
                sb2.append(a(i13, i12) ? "X " : "  ");
            }
            sb2.append("\n");
        }
        return sb2.toString();
    }

    public C4039b(int i10, int i11, int i12, int[] iArr) {
        this.f50655a = i10;
        this.f50656b = i11;
        this.f50657c = i12;
        this.f50658d = iArr;
    }
}
