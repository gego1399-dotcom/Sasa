package I2;

import android.util.Pair;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class r0 extends z2.Q {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f7337k = 0;

    /* renamed from: b, reason: collision with root package name */
    public final int f7338b;

    /* renamed from: c, reason: collision with root package name */
    public final c3.h0 f7339c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7340d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7341e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f7342f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f7343g;

    /* renamed from: h, reason: collision with root package name */
    public final z2.Q[] f7344h;

    /* renamed from: i, reason: collision with root package name */
    public final Object[] f7345i;

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f7346j;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public r0(java.util.ArrayList r7, c3.h0 r8) {
        /*
            r6 = this;
            int r0 = r7.size()
            z2.Q[] r0 = new z2.Q[r0]
            java.util.Iterator r1 = r7.iterator()
            r2 = 0
            r3 = r2
        Lc:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L22
            java.lang.Object r4 = r1.next()
            I2.c0 r4 = (I2.c0) r4
            int r5 = r3 + 1
            z2.Q r4 = r4.a()
            r0[r3] = r4
            r3 = r5
            goto Lc
        L22:
            int r1 = r7.size()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.util.Iterator r7 = r7.iterator()
        L2c:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L42
            java.lang.Object r3 = r7.next()
            I2.c0 r3 = (I2.c0) r3
            int r4 = r2 + 1
            java.lang.Object r3 = r3.getUid()
            r1[r2] = r3
            r2 = r4
            goto L2c
        L42:
            r6.<init>(r0, r1, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.r0.<init>(java.util.ArrayList, c3.h0):void");
    }

    @Override // z2.Q
    public final int a(boolean z5) {
        if (this.f7338b != 0) {
            int i10 = 0;
            if (z5) {
                int[] iArr = this.f7339c.f23453b;
                i10 = iArr.length > 0 ? iArr[0] : -1;
            }
            do {
                z2.Q[] qArr = this.f7344h;
                if (!qArr[i10].p()) {
                    return qArr[i10].a(z5) + this.f7343g[i10];
                }
                i10 = q(i10, z5);
            } while (i10 != -1);
        }
        return -1;
    }

    @Override // z2.Q
    public final int b(Object obj) {
        int b7;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.f7346j.get(obj2);
            int intValue = num == null ? -1 : num.intValue();
            if (intValue != -1 && (b7 = this.f7344h[intValue].b(obj3)) != -1) {
                return this.f7342f[intValue] + b7;
            }
        }
        return -1;
    }

    @Override // z2.Q
    public final int c(boolean z5) {
        int i10;
        int i11 = this.f7338b;
        if (i11 != 0) {
            if (z5) {
                int[] iArr = this.f7339c.f23453b;
                i10 = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                i10 = i11 - 1;
            }
            do {
                z2.Q[] qArr = this.f7344h;
                if (!qArr[i10].p()) {
                    return qArr[i10].c(z5) + this.f7343g[i10];
                }
                i10 = r(i10, z5);
            } while (i10 != -1);
        }
        return -1;
    }

    @Override // z2.Q
    public final int e(int i10, int i11, boolean z5) {
        int[] iArr = this.f7343g;
        int e10 = C2.P.e(iArr, i10 + 1, false, false);
        int i12 = iArr[e10];
        z2.Q[] qArr = this.f7344h;
        int e11 = qArr[e10].e(i10 - i12, i11 != 2 ? i11 : 0, z5);
        if (e11 != -1) {
            return i12 + e11;
        }
        int q5 = q(e10, z5);
        while (q5 != -1 && qArr[q5].p()) {
            q5 = q(q5, z5);
        }
        if (q5 != -1) {
            return qArr[q5].a(z5) + iArr[q5];
        }
        if (i11 == 2) {
            return a(z5);
        }
        return -1;
    }

    @Override // z2.Q
    public final z2.O f(int i10, z2.O o3, boolean z5) {
        int[] iArr = this.f7342f;
        int e10 = C2.P.e(iArr, i10 + 1, false, false);
        int i11 = this.f7343g[e10];
        this.f7344h[e10].f(i10 - iArr[e10], o3, z5);
        o3.f58785c += i11;
        if (z5) {
            Object obj = this.f7345i[e10];
            Object obj2 = o3.f58784b;
            obj2.getClass();
            o3.f58784b = Pair.create(obj, obj2);
        }
        return o3;
    }

    @Override // z2.Q
    public final z2.O g(Object obj, z2.O o3) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.f7346j.get(obj2);
        int intValue = num == null ? -1 : num.intValue();
        int i10 = this.f7343g[intValue];
        this.f7344h[intValue].g(obj3, o3);
        o3.f58785c += i10;
        o3.f58784b = obj;
        return o3;
    }

    @Override // z2.Q
    public final int h() {
        return this.f7341e;
    }

    @Override // z2.Q
    public final int k(int i10, int i11, boolean z5) {
        int[] iArr = this.f7343g;
        int e10 = C2.P.e(iArr, i10 + 1, false, false);
        int i12 = iArr[e10];
        z2.Q[] qArr = this.f7344h;
        int k10 = qArr[e10].k(i10 - i12, i11 != 2 ? i11 : 0, z5);
        if (k10 != -1) {
            return i12 + k10;
        }
        int r5 = r(e10, z5);
        while (r5 != -1 && qArr[r5].p()) {
            r5 = r(r5, z5);
        }
        if (r5 != -1) {
            return qArr[r5].c(z5) + iArr[r5];
        }
        if (i11 == 2) {
            return c(z5);
        }
        return -1;
    }

    @Override // z2.Q
    public final Object l(int i10) {
        int[] iArr = this.f7342f;
        int e10 = C2.P.e(iArr, i10 + 1, false, false);
        return Pair.create(this.f7345i[e10], this.f7344h[e10].l(i10 - iArr[e10]));
    }

    @Override // z2.Q
    public final z2.P m(int i10, z2.P p10, long j10) {
        int[] iArr = this.f7343g;
        int e10 = C2.P.e(iArr, i10 + 1, false, false);
        int i11 = iArr[e10];
        int i12 = this.f7342f[e10];
        this.f7344h[e10].m(i10 - i11, p10, j10);
        Object obj = this.f7345i[e10];
        if (!z2.P.f58790q.equals(p10.f58792a)) {
            obj = Pair.create(obj, p10.f58792a);
        }
        p10.f58792a = obj;
        p10.n += i12;
        p10.f58804o += i12;
        return p10;
    }

    @Override // z2.Q
    public final int o() {
        return this.f7340d;
    }

    public final int q(int i10, boolean z5) {
        if (!z5) {
            if (i10 < this.f7338b - 1) {
                return i10 + 1;
            }
            return -1;
        }
        c3.h0 h0Var = this.f7339c;
        int i11 = h0Var.f23454c[i10] + 1;
        int[] iArr = h0Var.f23453b;
        if (i11 < iArr.length) {
            return iArr[i11];
        }
        return -1;
    }

    public final int r(int i10, boolean z5) {
        if (!z5) {
            if (i10 > 0) {
                return i10 - 1;
            }
            return -1;
        }
        c3.h0 h0Var = this.f7339c;
        int i11 = h0Var.f23454c[i10] - 1;
        if (i11 >= 0) {
            return h0Var.f23453b[i11];
        }
        return -1;
    }

    public r0(z2.Q[] qArr, Object[] objArr, c3.h0 h0Var) {
        this.f7339c = h0Var;
        this.f7338b = h0Var.f23453b.length;
        int length = qArr.length;
        this.f7344h = qArr;
        this.f7342f = new int[length];
        this.f7343g = new int[length];
        this.f7345i = objArr;
        this.f7346j = new HashMap();
        int length2 = qArr.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i10 < length2) {
            z2.Q q5 = qArr[i10];
            this.f7344h[i13] = q5;
            this.f7343g[i13] = i11;
            this.f7342f[i13] = i12;
            i11 += q5.o();
            i12 += this.f7344h[i13].h();
            this.f7346j.put(objArr[i13], Integer.valueOf(i13));
            i10++;
            i13++;
        }
        this.f7340d = i11;
        this.f7341e = i12;
    }
}
