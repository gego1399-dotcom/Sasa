package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class i0 {

    /* renamed from: f, reason: collision with root package name */
    public static final i0 f32934f = new i0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f32935a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f32936b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f32937c;

    /* renamed from: d, reason: collision with root package name */
    public int f32938d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f32939e;

    public i0(int i10, int[] iArr, Object[] objArr, boolean z5) {
        this.f32935a = i10;
        this.f32936b = iArr;
        this.f32937c = objArr;
        this.f32939e = z5;
    }

    public static i0 b() {
        return new i0(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int e12;
        int g12;
        int a12;
        int i10 = this.f32938d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f32935a; i12++) {
            int i13 = this.f32936b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f32937c[i12]).getClass();
                    a12 = C2618m.a1(i14);
                } else if (i15 == 2) {
                    a12 = C2618m.X0(i14, (AbstractC2615j) this.f32937c[i12]);
                } else if (i15 == 3) {
                    e12 = C2618m.e1(i14) * 2;
                    g12 = ((i0) this.f32937c[i12]).a();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(F.b());
                    }
                    ((Integer) this.f32937c[i12]).getClass();
                    a12 = C2618m.Z0(i14);
                }
                i11 = a12 + i11;
            } else {
                long longValue = ((Long) this.f32937c[i12]).longValue();
                e12 = C2618m.e1(i14);
                g12 = C2618m.g1(longValue);
            }
            i11 = g12 + e12 + i11;
        }
        this.f32938d = i11;
        return i11;
    }

    public final void c(int i10, Object obj) {
        if (!this.f32939e) {
            throw new UnsupportedOperationException();
        }
        int i11 = this.f32935a;
        int[] iArr = this.f32936b;
        if (i11 == iArr.length) {
            int i12 = i11 + (i11 < 4 ? 8 : i11 >> 1);
            this.f32936b = Arrays.copyOf(iArr, i12);
            this.f32937c = Arrays.copyOf(this.f32937c, i12);
        }
        int[] iArr2 = this.f32936b;
        int i13 = this.f32935a;
        iArr2[i13] = i10;
        this.f32937c[i13] = obj;
        this.f32935a = i13 + 1;
    }

    public final void d(C2620o c2620o) {
        if (this.f32935a == 0) {
            return;
        }
        c2620o.getClass();
        C2618m c2618m = (C2618m) c2620o.f32962a;
        for (int i10 = 0; i10 < this.f32935a; i10++) {
            int i11 = this.f32936b[i10];
            Object obj = this.f32937c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                c2618m.q1(i12, ((Long) obj).longValue());
            } else if (i13 == 1) {
                c2618m.l1(i12, ((Long) obj).longValue());
            } else if (i13 == 2) {
                c2620o.a(i12, (AbstractC2615j) obj);
            } else if (i13 == 3) {
                c2618m.o1(i12, 3);
                ((i0) obj).d(c2620o);
                c2618m.o1(i12, 4);
            } else {
                if (i13 != 5) {
                    throw new RuntimeException(F.b());
                }
                c2618m.j1(i12, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        int i10 = this.f32935a;
        if (i10 == i0Var.f32935a) {
            int[] iArr = this.f32936b;
            int[] iArr2 = i0Var.f32936b;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    Object[] objArr = this.f32937c;
                    Object[] objArr2 = i0Var.f32937c;
                    int i12 = this.f32935a;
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
        int i10 = this.f32935a;
        int i11 = (527 + i10) * 31;
        int[] iArr = this.f32936b;
        int i12 = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i10; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = (i11 + i13) * 31;
        Object[] objArr = this.f32937c;
        int i16 = this.f32935a;
        for (int i17 = 0; i17 < i16; i17++) {
            i12 = (i12 * 31) + objArr[i17].hashCode();
        }
        return i15 + i12;
    }
}
