package Vl;

import java.security.MessageDigest;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class H extends C1022m {

    /* renamed from: e, reason: collision with root package name */
    public final transient byte[][] f17126e;

    /* renamed from: f, reason: collision with root package name */
    public final transient int[] f17127f;

    public H(byte[][] bArr, int[] iArr) {
        super(C1022m.f17163d.f17164a);
        this.f17126e = bArr;
        this.f17127f = iArr;
    }

    private final Object writeReplace() {
        return w();
    }

    @Override // Vl.C1022m
    public final C1022m b(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f17126e;
        int length = bArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int[] iArr = this.f17127f;
            int i12 = iArr[length + i10];
            int i13 = iArr[i10];
            messageDigest.update(bArr[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] digest = messageDigest.digest();
        Intrinsics.checkNotNull(digest);
        return new C1022m(digest);
    }

    @Override // Vl.C1022m
    public final int c() {
        return this.f17127f[this.f17126e.length - 1];
    }

    @Override // Vl.C1022m
    public final String d() {
        return w().d();
    }

    @Override // Vl.C1022m
    public final int e(int i10, byte[] other) {
        Intrinsics.d(other, "other");
        return w().e(i10, other);
    }

    @Override // Vl.C1022m
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1022m) {
            C1022m c1022m = (C1022m) obj;
            if (c1022m.c() == c() && k(0, c1022m, c())) {
                return true;
            }
        }
        return false;
    }

    @Override // Vl.C1022m
    public final byte[] g() {
        return r();
    }

    @Override // Vl.C1022m
    public final byte h(int i10) {
        byte[][] bArr = this.f17126e;
        int length = bArr.length - 1;
        int[] iArr = this.f17127f;
        AbstractC1011b.e(iArr[length], i10, 1L);
        int b7 = Wl.b.b(this, i10);
        return bArr[b7][(i10 - (b7 == 0 ? 0 : iArr[b7 - 1])) + iArr[bArr.length + b7]];
    }

    @Override // Vl.C1022m
    public final int hashCode() {
        int i10 = this.f17165b;
        if (i10 != 0) {
            return i10;
        }
        byte[][] bArr = this.f17126e;
        int length = bArr.length;
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        while (i11 < length) {
            int[] iArr = this.f17127f;
            int i14 = iArr[length + i11];
            int i15 = iArr[i11];
            byte[] bArr2 = bArr[i11];
            int i16 = (i15 - i13) + i14;
            while (i14 < i16) {
                i12 = (i12 * 31) + bArr2[i14];
                i14++;
            }
            i11++;
            i13 = i15;
        }
        this.f17165b = i12;
        return i12;
    }

    @Override // Vl.C1022m
    public final int i(byte[] other) {
        Intrinsics.d(other, "other");
        return w().i(other);
    }

    @Override // Vl.C1022m
    public final boolean k(int i10, C1022m other, int i11) {
        Intrinsics.d(other, "other");
        if (i10 >= 0 && i10 <= c() - i11) {
            int i12 = i11 + i10;
            int b7 = Wl.b.b(this, i10);
            int i13 = 0;
            while (i10 < i12) {
                int[] iArr = this.f17127f;
                int i14 = b7 == 0 ? 0 : iArr[b7 - 1];
                int i15 = iArr[b7] - i14;
                byte[][] bArr = this.f17126e;
                int i16 = iArr[bArr.length + b7];
                int min = Math.min(i12, i15 + i14) - i10;
                if (other.l(bArr[b7], i13, (i10 - i14) + i16, min)) {
                    i13 += min;
                    i10 += min;
                    b7++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // Vl.C1022m
    public final boolean l(byte[] other, int i10, int i11, int i12) {
        Intrinsics.d(other, "other");
        if (i10 < 0 || i10 > c() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int b7 = Wl.b.b(this, i10);
        while (i10 < i13) {
            int[] iArr = this.f17127f;
            int i14 = b7 == 0 ? 0 : iArr[b7 - 1];
            int i15 = iArr[b7] - i14;
            byte[][] bArr = this.f17126e;
            int i16 = iArr[bArr.length + b7];
            int min = Math.min(i13, i15 + i14) - i10;
            if (!AbstractC1011b.a((i10 - i14) + i16, i11, min, bArr[b7], other)) {
                return false;
            }
            i11 += min;
            i10 += min;
            b7++;
        }
        return true;
    }

    @Override // Vl.C1022m
    public final C1022m m(int i10, int i11) {
        if (i11 == -1234567890) {
            i11 = c();
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(Rh.C.j(i10, "beginIndex=", " < 0").toString());
        }
        if (i11 > c()) {
            StringBuilder l10 = j0.f.l(i11, "endIndex=", " > length(");
            l10.append(c());
            l10.append(')');
            throw new IllegalArgumentException(l10.toString().toString());
        }
        int i12 = i11 - i10;
        if (i12 < 0) {
            throw new IllegalArgumentException(j0.f.g(i11, "endIndex=", i10, " < beginIndex=").toString());
        }
        if (i10 == 0 && i11 == c()) {
            return this;
        }
        if (i10 == i11) {
            return C1022m.f17163d;
        }
        int b7 = Wl.b.b(this, i10);
        int b8 = Wl.b.b(this, i11 - 1);
        byte[][] bArr = this.f17126e;
        byte[][] bArr2 = (byte[][]) ArraysKt.A(b7, b8 + 1, bArr);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.f17127f;
        if (b7 <= b8) {
            int i13 = b7;
            int i14 = 0;
            while (true) {
                iArr[i14] = Math.min(iArr2[i13] - i10, i12);
                int i15 = i14 + 1;
                iArr[i14 + bArr2.length] = iArr2[bArr.length + i13];
                if (i13 == b8) {
                    break;
                }
                i13++;
                i14 = i15;
            }
        }
        int i16 = b7 != 0 ? iArr2[b7 - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i10 - i16) + iArr[length];
        return new H(bArr2, iArr);
    }

    @Override // Vl.C1022m
    public final C1022m p() {
        return w().p();
    }

    @Override // Vl.C1022m
    public final byte[] r() {
        byte[] bArr = new byte[c()];
        byte[][] bArr2 = this.f17126e;
        int length = bArr2.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int[] iArr = this.f17127f;
            int i13 = iArr[length + i10];
            int i14 = iArr[i10];
            int i15 = i14 - i11;
            ArraysKt.t(i12, i13, i13 + i15, bArr2[i10], bArr);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // Vl.C1022m
    public final void t(C1019j c1019j, int i10) {
        int b7 = Wl.b.b(this, 0);
        int i11 = 0;
        while (i11 < i10) {
            int[] iArr = this.f17127f;
            int i12 = b7 == 0 ? 0 : iArr[b7 - 1];
            int i13 = iArr[b7] - i12;
            byte[][] bArr = this.f17126e;
            int i14 = iArr[bArr.length + b7];
            int min = Math.min(i10, i13 + i12) - i11;
            int i15 = (i11 - i12) + i14;
            F f6 = new F(bArr[b7], i15, i15 + min, true, false);
            F f10 = c1019j.f17161a;
            if (f10 == null) {
                f6.f17122g = f6;
                f6.f17121f = f6;
                c1019j.f17161a = f6;
            } else {
                Intrinsics.checkNotNull(f10);
                F f11 = f10.f17122g;
                Intrinsics.checkNotNull(f11);
                f11.b(f6);
            }
            i11 += min;
            b7++;
        }
        c1019j.f17162b += i10;
    }

    @Override // Vl.C1022m
    public final String toString() {
        return w().toString();
    }

    public final C1022m w() {
        return new C1022m(r());
    }
}
