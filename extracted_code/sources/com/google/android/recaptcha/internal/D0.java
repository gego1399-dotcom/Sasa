package com.google.android.recaptcha.internal;

import Ak.C0111h;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class D0 {

    /* renamed from: f, reason: collision with root package name */
    public static final D0 f31578f = new D0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f31579a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f31580b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f31581c;

    /* renamed from: d, reason: collision with root package name */
    public int f31582d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f31583e;

    public D0(int i10, int[] iArr, Object[] objArr, boolean z5) {
        this.f31579a = i10;
        this.f31580b = iArr;
        this.f31581c = objArr;
        this.f31583e = z5;
    }

    public static D0 a() {
        return new D0(0, new int[8], new Object[8], true);
    }

    public final void b(C2446i0 c2446i0) {
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        if (this.f31579a != 0) {
            for (int i10 = 0; i10 < this.f31579a; i10++) {
                int i11 = this.f31580b[i10];
                Object obj = this.f31581c[i10];
                int i12 = i11 >>> 3;
                int i13 = i11 & 7;
                if (i13 == 0) {
                    c0111h.S(i12, ((Long) obj).longValue());
                } else if (i13 == 1) {
                    c0111h.T(i12, ((Long) obj).longValue());
                } else if (i13 == 2) {
                    c0111h.V(i12, (E) obj);
                } else if (i13 == 3) {
                    c0111h.O(i12, 3);
                    ((D0) obj).b(c2446i0);
                    c0111h.O(i12, 4);
                } else {
                    if (i13 != 5) {
                        throw new RuntimeException(new C2383b0());
                    }
                    c0111h.R(i12, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int c() {
        int c0;
        int d02;
        int c02;
        int i10 = this.f31582d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f31579a; i12++) {
            int i13 = this.f31580b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f31581c[i12]).getClass();
                    c02 = C0111h.c0(i14 << 3) + 8;
                } else if (i15 == 2) {
                    int i16 = i14 << 3;
                    E e10 = (E) this.f31581c[i12];
                    int c03 = C0111h.c0(i16);
                    int s6 = e10.s();
                    i11 = AbstractC1704b.v(s6, s6, c03, i11);
                } else if (i15 == 3) {
                    int c04 = C0111h.c0(i14 << 3);
                    c0 = c04 + c04;
                    d02 = ((D0) this.f31581c[i12]).c();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(new C2383b0());
                    }
                    ((Integer) this.f31581c[i12]).getClass();
                    c02 = C0111h.c0(i14 << 3) + 4;
                }
                i11 = c02 + i11;
            } else {
                int i17 = i14 << 3;
                long longValue = ((Long) this.f31581c[i12]).longValue();
                c0 = C0111h.c0(i17);
                d02 = C0111h.d0(longValue);
            }
            i11 = d02 + c0 + i11;
        }
        this.f31582d = i11;
        return i11;
    }

    public final void d(int i10, Object obj) {
        if (!this.f31583e) {
            throw new UnsupportedOperationException();
        }
        e(this.f31579a + 1);
        int[] iArr = this.f31580b;
        int i11 = this.f31579a;
        iArr[i11] = i10;
        this.f31581c[i11] = obj;
        this.f31579a = i11 + 1;
    }

    public final void e(int i10) {
        int[] iArr = this.f31580b;
        if (i10 > iArr.length) {
            int i11 = this.f31579a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f31580b = Arrays.copyOf(iArr, i10);
            this.f31581c = Arrays.copyOf(this.f31581c, i10);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof D0)) {
            return false;
        }
        D0 d02 = (D0) obj;
        int i10 = this.f31579a;
        if (i10 == d02.f31579a) {
            int[] iArr = this.f31580b;
            int[] iArr2 = d02.f31580b;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    Object[] objArr = this.f31581c;
                    Object[] objArr2 = d02.f31581c;
                    int i12 = this.f31579a;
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
        int i10 = this.f31579a;
        int i11 = i10 + 527;
        int[] iArr = this.f31580b;
        int i12 = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i10; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = ((i11 * 31) + i13) * 31;
        Object[] objArr = this.f31581c;
        int i16 = this.f31579a;
        for (int i17 = 0; i17 < i16; i17++) {
            i12 = (i12 * 31) + objArr[i17].hashCode();
        }
        return i15 + i12;
    }
}
