package com.google.android.gms.internal.measurement;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class Z0 {

    /* renamed from: f, reason: collision with root package name */
    public static final Z0 f30108f = new Z0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f30109a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f30110b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f30111c;

    /* renamed from: d, reason: collision with root package name */
    public int f30112d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f30113e;

    public Z0(int i10, int[] iArr, Object[] objArr, boolean z5) {
        this.f30109a = i10;
        this.f30110b = iArr;
        this.f30111c = objArr;
        this.f30113e = z5;
    }

    public static Z0 a() {
        return new Z0(0, new int[8], new Object[8], true);
    }

    public final void b(V2 v22) {
        if (this.f30109a != 0) {
            for (int i10 = 0; i10 < this.f30109a; i10++) {
                int i11 = this.f30110b[i10];
                Object obj = this.f30111c[i10];
                int i12 = i11 & 7;
                int i13 = i11 >>> 3;
                if (i12 == 0) {
                    v22.r(i13, ((Long) obj).longValue());
                } else if (i12 == 1) {
                    v22.y(i13, ((Long) obj).longValue());
                } else if (i12 == 2) {
                    v22.C(i13, (V) obj);
                } else if (i12 == 3) {
                    v22.I(i13);
                    ((Z0) obj).b(v22);
                    v22.J(i13);
                } else {
                    if (i12 != 5) {
                        throw new RuntimeException(new C2354y0());
                    }
                    v22.z(i13, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int c() {
        int n02;
        int o02;
        int n03;
        int i10 = this.f30112d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f30109a; i12++) {
            int i13 = this.f30110b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f30111c[i12]).getClass();
                    n03 = AbstractC2135c0.n0(i14 << 3) + 8;
                } else if (i15 == 2) {
                    int i16 = i14 << 3;
                    V v10 = (V) this.f30111c[i12];
                    int n04 = AbstractC2135c0.n0(i16);
                    int n = v10.n();
                    i11 = AbstractC1704b.s(n, n, n04, i11);
                } else if (i15 == 3) {
                    int n05 = AbstractC2135c0.n0(i14 << 3);
                    n02 = n05 + n05;
                    o02 = ((Z0) this.f30111c[i12]).c();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(new C2354y0());
                    }
                    ((Integer) this.f30111c[i12]).getClass();
                    n03 = AbstractC2135c0.n0(i14 << 3) + 4;
                }
                i11 = n03 + i11;
            } else {
                int i17 = i14 << 3;
                long longValue = ((Long) this.f30111c[i12]).longValue();
                n02 = AbstractC2135c0.n0(i17);
                o02 = AbstractC2135c0.o0(longValue);
            }
            i11 = o02 + n02 + i11;
        }
        this.f30112d = i11;
        return i11;
    }

    public final void d(int i10, Object obj) {
        if (!this.f30113e) {
            throw new UnsupportedOperationException();
        }
        e(this.f30109a + 1);
        int[] iArr = this.f30110b;
        int i11 = this.f30109a;
        iArr[i11] = i10;
        this.f30111c[i11] = obj;
        this.f30109a = i11 + 1;
    }

    public final void e(int i10) {
        int[] iArr = this.f30110b;
        if (i10 > iArr.length) {
            int i11 = this.f30109a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f30110b = Arrays.copyOf(iArr, i10);
            this.f30111c = Arrays.copyOf(this.f30111c, i10);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Z0)) {
            return false;
        }
        Z0 z02 = (Z0) obj;
        int i10 = this.f30109a;
        if (i10 == z02.f30109a) {
            int[] iArr = this.f30110b;
            int[] iArr2 = z02.f30110b;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    Object[] objArr = this.f30111c;
                    Object[] objArr2 = z02.f30111c;
                    int i12 = this.f30109a;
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
        int i10 = this.f30109a;
        int i11 = i10 + 527;
        int[] iArr = this.f30110b;
        int i12 = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i10; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = ((i11 * 31) + i13) * 31;
        Object[] objArr = this.f30111c;
        int i16 = this.f30109a;
        for (int i17 = 0; i17 < i16; i17++) {
            i12 = (i12 * 31) + objArr[i17].hashCode();
        }
        return i15 + i12;
    }
}
