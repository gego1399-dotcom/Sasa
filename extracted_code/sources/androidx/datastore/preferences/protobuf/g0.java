package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: f, reason: collision with root package name */
    public static final g0 f21274f = new g0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f21275a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f21276b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f21277c;

    /* renamed from: d, reason: collision with root package name */
    public int f21278d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f21279e;

    public g0(int i10, int[] iArr, Object[] objArr, boolean z5) {
        this.f21275a = i10;
        this.f21276b = iArr;
        this.f21277c = objArr;
        this.f21279e = z5;
    }

    public final void a(int i10) {
        int[] iArr = this.f21276b;
        if (i10 > iArr.length) {
            int i11 = this.f21275a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f21276b = Arrays.copyOf(iArr, i10);
            this.f21277c = Arrays.copyOf(this.f21277c, i10);
        }
    }

    public final int b() {
        int e12;
        int g12;
        int e13;
        int i10 = this.f21278d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f21275a; i12++) {
            int i13 = this.f21276b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f21277c[i12]).getClass();
                    e13 = C1279m.e1(i14) + 8;
                } else if (i15 == 2) {
                    e13 = C1279m.c1(i14, (C1273g) this.f21277c[i12]);
                } else if (i15 == 3) {
                    e12 = C1279m.e1(i14) * 2;
                    g12 = ((g0) this.f21277c[i12]).b();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(C.b());
                    }
                    ((Integer) this.f21277c[i12]).getClass();
                    e13 = C1279m.e1(i14) + 4;
                }
                i11 = e13 + i11;
            } else {
                long longValue = ((Long) this.f21277c[i12]).longValue();
                e12 = C1279m.e1(i14);
                g12 = C1279m.g1(longValue);
            }
            i11 = g12 + e12 + i11;
        }
        this.f21278d = i11;
        return i11;
    }

    public final void c(int i10, Object obj) {
        if (!this.f21279e) {
            throw new UnsupportedOperationException();
        }
        a(this.f21275a + 1);
        int[] iArr = this.f21276b;
        int i11 = this.f21275a;
        iArr[i11] = i10;
        this.f21277c[i11] = obj;
        this.f21275a = i11 + 1;
    }

    public final void d(J j10) {
        if (this.f21275a == 0) {
            return;
        }
        j10.getClass();
        C1279m c1279m = (C1279m) j10.f21218a;
        for (int i10 = 0; i10 < this.f21275a; i10++) {
            int i11 = this.f21276b[i10];
            Object obj = this.f21277c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                c1279m.A1(i12, ((Long) obj).longValue());
            } else if (i13 == 1) {
                c1279m.q1(i12, ((Long) obj).longValue());
            } else if (i13 == 2) {
                c1279m.m1(i12, (C1273g) obj);
            } else if (i13 == 3) {
                c1279m.x1(i12, 3);
                ((g0) obj).d(j10);
                c1279m.x1(i12, 4);
            } else {
                if (i13 != 5) {
                    throw new RuntimeException(C.b());
                }
                c1279m.o1(i12, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        int i10 = this.f21275a;
        if (i10 == g0Var.f21275a) {
            int[] iArr = this.f21276b;
            int[] iArr2 = g0Var.f21276b;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    Object[] objArr = this.f21277c;
                    Object[] objArr2 = g0Var.f21277c;
                    int i12 = this.f21275a;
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
        int i10 = this.f21275a;
        int i11 = (527 + i10) * 31;
        int[] iArr = this.f21276b;
        int i12 = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i10; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = (i11 + i13) * 31;
        Object[] objArr = this.f21277c;
        int i16 = this.f21275a;
        for (int i17 = 0; i17 < i16; i17++) {
            i12 = (i12 * 31) + objArr[i17].hashCode();
        }
        return i15 + i12;
    }
}
