package com.google.protobuf;

import com.google.android.gms.internal.identity.C2111q;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class F0 {

    /* renamed from: f, reason: collision with root package name */
    public static final F0 f33373f = new F0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f33374a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f33375b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f33376c;

    /* renamed from: d, reason: collision with root package name */
    public int f33377d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f33378e;

    public F0() {
        this(0, new int[8], new Object[8], true);
    }

    public static F0 e(F0 f02, F0 f03) {
        int i10 = f02.f33374a + f03.f33374a;
        int[] copyOf = Arrays.copyOf(f02.f33375b, i10);
        System.arraycopy(f03.f33375b, 0, copyOf, f02.f33374a, f03.f33374a);
        Object[] copyOf2 = Arrays.copyOf(f02.f33376c, i10);
        System.arraycopy(f03.f33376c, 0, copyOf2, f02.f33374a, f03.f33374a);
        return new F0(i10, copyOf, copyOf2, true);
    }

    public final void a() {
        if (!this.f33378e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void b(int i10) {
        int[] iArr = this.f33375b;
        if (i10 > iArr.length) {
            int i11 = this.f33374a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f33375b = Arrays.copyOf(iArr, i10);
            this.f33376c = Arrays.copyOf(this.f33376c, i10);
        }
    }

    public final int c() {
        int G02;
        int i10 = this.f33377d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f33374a; i12++) {
            int i13 = this.f33375b[i12];
            int T7 = B0.T(i13);
            int U10 = B0.U(i13);
            if (U10 == 0) {
                G02 = AbstractC2680t.G0(T7, ((Long) this.f33376c[i12]).longValue());
            } else if (U10 == 1) {
                ((Long) this.f33376c[i12]).getClass();
                G02 = AbstractC2680t.k0(T7);
            } else if (U10 == 2) {
                G02 = AbstractC2680t.e0(T7, (AbstractC2663k) this.f33376c[i12]);
            } else if (U10 == 3) {
                i11 = ((F0) this.f33376c[i12]).c() + (AbstractC2680t.D0(T7) * 2) + i11;
            } else {
                if (U10 != 5) {
                    throw new IllegalStateException(W.c());
                }
                ((Integer) this.f33376c[i12]).getClass();
                G02 = AbstractC2680t.j0(T7);
            }
            i11 = G02 + i11;
        }
        this.f33377d = i11;
        return i11;
    }

    public final boolean d(int i10, AbstractC2671o abstractC2671o) {
        int z5;
        a();
        int T7 = B0.T(i10);
        int U10 = B0.U(i10);
        if (U10 == 0) {
            f(i10, Long.valueOf(abstractC2671o.r()));
            return true;
        }
        if (U10 == 1) {
            f(i10, Long.valueOf(abstractC2671o.o()));
            return true;
        }
        if (U10 == 2) {
            f(i10, abstractC2671o.k());
            return true;
        }
        if (U10 != 3) {
            if (U10 == 4) {
                return false;
            }
            if (U10 != 5) {
                throw W.c();
            }
            f(i10, Integer.valueOf(abstractC2671o.n()));
            return true;
        }
        F0 f02 = new F0();
        do {
            z5 = abstractC2671o.z();
            if (z5 == 0) {
                break;
            }
        } while (f02.d(z5, abstractC2671o));
        abstractC2671o.a(B0.W(T7, 4));
        f(i10, f02);
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof F0)) {
            return false;
        }
        F0 f02 = (F0) obj;
        int i10 = this.f33374a;
        if (i10 == f02.f33374a) {
            int[] iArr = this.f33375b;
            int[] iArr2 = f02.f33375b;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    Object[] objArr = this.f33376c;
                    Object[] objArr2 = f02.f33376c;
                    int i12 = this.f33374a;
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

    public final void f(int i10, Object obj) {
        a();
        b(this.f33374a + 1);
        int[] iArr = this.f33375b;
        int i11 = this.f33374a;
        iArr[i11] = i10;
        this.f33376c[i11] = obj;
        this.f33374a = i11 + 1;
    }

    public final void g(C2111q c2111q) {
        if (this.f33374a == 0) {
            return;
        }
        c2111q.getClass();
        for (int i10 = 0; i10 < this.f33374a; i10++) {
            int i11 = this.f33375b[i10];
            Object obj = this.f33376c[i10];
            int T7 = B0.T(i11);
            int U10 = B0.U(i11);
            if (U10 == 0) {
                c2111q.R(T7, ((Long) obj).longValue());
            } else if (U10 == 1) {
                c2111q.J(T7, ((Long) obj).longValue());
            } else if (U10 == 2) {
                c2111q.A(T7, (AbstractC2663k) obj);
            } else if (U10 == 3) {
                c2111q.e0(T7);
                ((F0) obj).g(c2111q);
                c2111q.E(T7);
            } else {
                if (U10 != 5) {
                    throw new RuntimeException(W.c());
                }
                c2111q.H(T7, ((Integer) obj).intValue());
            }
        }
    }

    public final int hashCode() {
        int i10 = this.f33374a;
        int i11 = (527 + i10) * 31;
        int[] iArr = this.f33375b;
        int i12 = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i10; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = (i11 + i13) * 31;
        Object[] objArr = this.f33376c;
        int i16 = this.f33374a;
        for (int i17 = 0; i17 < i16; i17++) {
            i12 = (i12 * 31) + objArr[i17].hashCode();
        }
        return i15 + i12;
    }

    public F0(int i10, int[] iArr, Object[] objArr, boolean z5) {
        this.f33377d = -1;
        this.f33374a = i10;
        this.f33375b = iArr;
        this.f33376c = objArr;
        this.f33378e = z5;
    }
}
