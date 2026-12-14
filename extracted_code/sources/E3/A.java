package E3;

import C2.P;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public final x f3767a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3768b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f3769c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f3770d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3771e;

    /* renamed from: f, reason: collision with root package name */
    public final long[] f3772f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f3773g;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f3774h;

    /* renamed from: i, reason: collision with root package name */
    public final long f3775i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f3776j;

    public A(x xVar, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, int[] iArr3, boolean z5, long j10, int i11) {
        P4.y.k(iArr.length == jArr2.length);
        P4.y.k(jArr.length == jArr2.length);
        P4.y.k(iArr2.length == jArr2.length);
        this.f3767a = xVar;
        this.f3769c = jArr;
        this.f3770d = iArr;
        this.f3771e = i10;
        this.f3772f = jArr2;
        this.f3773g = iArr2;
        this.f3774h = iArr3;
        this.f3776j = z5;
        this.f3775i = j10;
        this.f3768b = i11;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int a(long j10) {
        boolean z5 = this.f3776j;
        int i10 = 0;
        long[] jArr = this.f3772f;
        if (z5) {
            return P.f(jArr, j10, false);
        }
        int[] iArr = this.f3774h;
        int length = iArr.length - 1;
        int i11 = -1;
        while (i10 <= length) {
            int i12 = ((length - i10) / 2) + i10;
            if (jArr[iArr[i12]] <= j10) {
                i10 = i12 + 1;
                i11 = i12;
            } else {
                length = i12 - 1;
            }
        }
        if (i11 == -1) {
            return -1;
        }
        long j11 = jArr[iArr[i11]];
        if (j11 == j10) {
            while (i11 > 0 && jArr[iArr[i11 - 1]] == j11) {
                i11--;
            }
        }
        return iArr[i11];
    }

    public final int b(long j10) {
        boolean z5 = this.f3776j;
        long[] jArr = this.f3772f;
        if (z5) {
            return P.b(jArr, j10, true);
        }
        int[] iArr = this.f3774h;
        int length = iArr.length - 1;
        int i10 = 0;
        int i11 = -1;
        while (i10 <= length) {
            int i12 = ((length - i10) / 2) + i10;
            if (jArr[iArr[i12]] >= j10) {
                length = i12 - 1;
                i11 = i12;
            } else {
                i10 = i12 + 1;
            }
        }
        if (i11 == -1) {
            return -1;
        }
        long j11 = jArr[iArr[i11]];
        if (j11 == j10) {
            while (i11 < iArr.length - 1) {
                int i13 = i11 + 1;
                if (jArr[iArr[i13]] != j11) {
                    break;
                }
                i11 = i13;
            }
        }
        return iArr[i11];
    }
}
