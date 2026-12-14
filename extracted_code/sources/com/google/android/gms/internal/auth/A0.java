package com.google.android.gms.internal.auth;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class A0 {

    /* renamed from: e, reason: collision with root package name */
    public static final A0 f29334e = new A0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f29335a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f29336b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f29337c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f29338d;

    public A0(int i10, int[] iArr, Object[] objArr, boolean z5) {
        this.f29335a = i10;
        this.f29336b = iArr;
        this.f29337c = objArr;
        this.f29338d = z5;
    }

    public static A0 a() {
        return new A0(0, new int[8], new Object[8], true);
    }

    public final void b(int i10, Object obj) {
        if (!this.f29338d) {
            throw new UnsupportedOperationException();
        }
        c(this.f29335a + 1);
        int[] iArr = this.f29336b;
        int i11 = this.f29335a;
        iArr[i11] = i10;
        this.f29337c[i11] = obj;
        this.f29335a = i11 + 1;
    }

    public final void c(int i10) {
        int[] iArr = this.f29336b;
        if (i10 > iArr.length) {
            int i11 = this.f29335a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f29336b = Arrays.copyOf(iArr, i10);
            this.f29337c = Arrays.copyOf(this.f29337c, i10);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof A0)) {
            return false;
        }
        A0 a02 = (A0) obj;
        int i10 = this.f29335a;
        if (i10 == a02.f29335a) {
            int[] iArr = this.f29336b;
            int[] iArr2 = a02.f29336b;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    Object[] objArr = this.f29337c;
                    Object[] objArr2 = a02.f29337c;
                    int i12 = this.f29335a;
                    for (int i13 = 0; i13 < i12; i13++) {
                        if (objArr[i13].equals(objArr2[i13])) {
                        }
                    }
                    return true;
                }
                if (iArr[i11] != iArr2[i11]) {
                    break;
                }
                i11++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f29335a;
        int i11 = i10 + 527;
        int[] iArr = this.f29336b;
        int i12 = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i10; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = (i11 * 31) + i13;
        Object[] objArr = this.f29337c;
        int i16 = this.f29335a;
        for (int i17 = 0; i17 < i16; i17++) {
            i12 = (i12 * 31) + objArr[i17].hashCode();
        }
        return (i15 * 31) + i12;
    }
}
