package kf;

import java.util.Arrays;

/* renamed from: kf.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4038a implements Cloneable {

    /* renamed from: b, reason: collision with root package name */
    public int f50654b = 0;

    /* renamed from: a, reason: collision with root package name */
    public int[] f50653a = new int[1];

    public final void a(boolean z5) {
        c(this.f50654b + 1);
        if (z5) {
            int[] iArr = this.f50653a;
            int i10 = this.f50654b;
            int i11 = i10 / 32;
            iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
        }
        this.f50654b++;
    }

    public final void b(int i10, int i11) {
        if (i11 < 0 || i11 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        c(this.f50654b + i11);
        while (i11 > 0) {
            boolean z5 = true;
            if (((i10 >> (i11 - 1)) & 1) != 1) {
                z5 = false;
            }
            a(z5);
            i11--;
        }
    }

    public final void c(int i10) {
        int[] iArr = this.f50653a;
        if (i10 > (iArr.length << 5)) {
            int[] iArr2 = new int[(i10 + 31) / 32];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f50653a = iArr2;
        }
    }

    public final Object clone() {
        int[] iArr = (int[]) this.f50653a.clone();
        int i10 = this.f50654b;
        C4038a c4038a = new C4038a();
        c4038a.f50653a = iArr;
        c4038a.f50654b = i10;
        return c4038a;
    }

    public final boolean d(int i10) {
        return ((1 << (i10 & 31)) & this.f50653a[i10 / 32]) != 0;
    }

    public final int e() {
        return (this.f50654b + 7) / 8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4038a)) {
            return false;
        }
        C4038a c4038a = (C4038a) obj;
        return this.f50654b == c4038a.f50654b && Arrays.equals(this.f50653a, c4038a.f50653a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f50653a) + (this.f50654b * 31);
    }

    public final String toString() {
        int i10 = this.f50654b;
        StringBuilder sb2 = new StringBuilder((i10 / 8) + i10 + 1);
        for (int i11 = 0; i11 < this.f50654b; i11++) {
            if ((i11 & 7) == 0) {
                sb2.append(' ');
            }
            sb2.append(d(i11) ? 'X' : '.');
        }
        return sb2.toString();
    }
}
