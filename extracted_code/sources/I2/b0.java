package I2;

import android.util.Pair;
import c3.C1550C;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: c, reason: collision with root package name */
    public final J2.d f7158c;

    /* renamed from: d, reason: collision with root package name */
    public final C2.K f7159d;

    /* renamed from: e, reason: collision with root package name */
    public final B5.K f7160e;

    /* renamed from: f, reason: collision with root package name */
    public long f7161f;

    /* renamed from: g, reason: collision with root package name */
    public int f7162g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f7163h;

    /* renamed from: i, reason: collision with root package name */
    public Y f7164i;

    /* renamed from: j, reason: collision with root package name */
    public Y f7165j;

    /* renamed from: k, reason: collision with root package name */
    public Y f7166k;

    /* renamed from: l, reason: collision with root package name */
    public Y f7167l;
    public Y m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public Object f7168o;

    /* renamed from: p, reason: collision with root package name */
    public long f7169p;

    /* renamed from: a, reason: collision with root package name */
    public final z2.O f7156a = new z2.O();

    /* renamed from: b, reason: collision with root package name */
    public final z2.P f7157b = new z2.P();

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f7170q = new ArrayList();

    public b0(J2.d dVar, C2.K k10, B5.K k11, C0498p c0498p) {
        this.f7158c = dVar;
        this.f7159d = k10;
        this.f7160e = k11;
    }

    public static C1550C o(z2.Q q5, Object obj, long j10, long j11, z2.P p10, z2.O o3) {
        q5.g(obj, o3);
        q5.n(o3.f58785c, p10);
        q5.b(obj);
        int i10 = o3.f58789g.f58874a;
        if (i10 != 0) {
            if (i10 == 1) {
                o3.f(0);
            }
            o3.f58789g.getClass();
            o3.g(0);
        }
        q5.g(obj, o3);
        int c2 = o3.c(j10);
        return c2 == -1 ? new C1550C(obj, j11, o3.b(j10)) : new C1550C(obj, c2, o3.e(c2), j11, -1);
    }

    public final Y a() {
        Y y6 = this.f7164i;
        if (y6 == null) {
            return null;
        }
        if (y6 == this.f7165j) {
            this.f7165j = y6.m;
        }
        if (y6 == this.f7166k) {
            this.f7166k = y6.m;
        }
        y6.i();
        int i10 = this.n - 1;
        this.n = i10;
        if (i10 == 0) {
            this.f7167l = null;
            Y y10 = this.f7164i;
            this.f7168o = y10.f7112b;
            this.f7169p = y10.f7117g.f7125a.f23258d;
        }
        this.f7164i = this.f7164i.m;
        l();
        return this.f7164i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        Y y6 = this.f7164i;
        y6.getClass();
        this.f7168o = y6.f7112b;
        this.f7169p = y6.f7117g.f7125a.f23258d;
        while (y6 != null) {
            y6.i();
            y6 = y6.m;
        }
        this.f7164i = null;
        this.f7167l = null;
        this.f7165j = null;
        this.f7166k = null;
        this.n = 0;
        l();
    }

    public final Z c(z2.Q q5, Y y6, long j10) {
        long j11;
        z2.O o3;
        z2.Q q10;
        Object obj;
        long j12;
        long j13;
        long j14;
        long q11;
        Z z5 = y6.f7117g;
        long j15 = (y6.f7124p + z5.f7129e) - j10;
        if (!z5.f7132h) {
            C1550C c1550c = z5.f7125a;
            Object obj2 = c1550c.f23255a;
            int i10 = c1550c.f23259e;
            z2.O o10 = this.f7156a;
            q5.g(obj2, o10);
            boolean z6 = z5.f7131g;
            if (!c1550c.b()) {
                if (i10 != -1) {
                    o10.f(i10);
                }
                int e10 = o10.e(i10);
                o10.g(i10);
                if (e10 != o10.f58789g.a(i10).f58863a) {
                    return e(q5, c1550c.f23255a, c1550c.f23259e, e10, z5.f7129e, c1550c.f23258d, z6);
                }
                q5.g(obj2, o10);
                o10.d(i10);
                o10.f58789g.a(i10).getClass();
                return f(q5, c1550c.f23255a, 0L, z5.f7129e, c1550c.f23258d, false);
            }
            int i11 = c1550c.f23256b;
            int i12 = o10.f58789g.a(i11).f58863a;
            if (i12 == -1) {
                return null;
            }
            int a2 = o10.f58789g.a(i11).a(c1550c.f23257c);
            if (a2 < i12) {
                return e(q5, c1550c.f23255a, i11, a2, z5.f7127c, c1550c.f23258d, z6);
            }
            long j16 = z5.f7127c;
            if (j16 == -9223372036854775807L) {
                int i13 = o10.f58785c;
                long max = Math.max(0L, j15);
                j11 = 0;
                Pair j17 = q5.j(this.f7157b, o10, i13, -9223372036854775807L, max);
                o3 = o10;
                q10 = q5;
                if (j17 == null) {
                    return null;
                }
                j16 = ((Long) j17.second).longValue();
            } else {
                j11 = 0;
                o3 = o10;
                q10 = q5;
            }
            int i14 = c1550c.f23256b;
            q10.g(obj2, o3);
            o3.d(i14);
            o3.f58789g.a(i14).getClass();
            return f(q5, c1550c.f23255a, Math.max(j11, j16), z5.f7127c, c1550c.f23258d, z6);
        }
        Z z10 = y6.f7117g;
        C1550C c1550c2 = z10.f7125a;
        long j18 = z10.f7127c;
        int d7 = q5.d(q5.b(c1550c2.f23255a), this.f7156a, this.f7157b, this.f7162g, this.f7163h);
        if (d7 != -1) {
            z2.O o11 = this.f7156a;
            int i15 = q5.f(d7, o11, true).f58785c;
            Object obj3 = o11.f58784b;
            obj3.getClass();
            long j19 = c1550c2.f23258d;
            if (q5.m(i15, this.f7157b, 0L).n == d7) {
                Pair j20 = q5.j(this.f7157b, this.f7156a, i15, -9223372036854775807L, Math.max(0L, j15));
                if (j20 != null) {
                    Object obj4 = j20.first;
                    long longValue = ((Long) j20.second).longValue();
                    Y y10 = y6.m;
                    if (y10 == null || !y10.f7112b.equals(obj4)) {
                        q11 = q(obj4);
                        if (q11 == -1) {
                            q11 = this.f7161f;
                            this.f7161f = 1 + q11;
                        }
                    } else {
                        q11 = y10.f7117g.f7125a.f23258d;
                    }
                    obj = obj4;
                    j12 = longValue;
                    j14 = q11;
                    j13 = -9223372036854775807L;
                }
            } else {
                obj = obj3;
                j12 = 0;
                j13 = 0;
                j14 = j19;
            }
            C1550C o12 = o(q5, obj, j12, j14, this.f7157b, this.f7156a);
            if (j13 != -9223372036854775807L && j18 != -9223372036854775807L) {
                int i16 = q5.g(c1550c2.f23255a, o11).f58789g.f58874a;
                o11.f58789g.getClass();
                if (i16 > 0) {
                    o11.g(0);
                }
            }
            return d(q5, o12, j13, j12);
        }
        return null;
    }

    public final Z d(z2.Q q5, C1550C c1550c, long j10, long j11) {
        q5.g(c1550c.f23255a, this.f7156a);
        return c1550c.b() ? e(q5, c1550c.f23255a, c1550c.f23256b, c1550c.f23257c, j10, c1550c.f23258d, false) : f(q5, c1550c.f23255a, j11, j10, c1550c.f23258d, false);
    }

    public final Z e(z2.Q q5, Object obj, int i10, int i11, long j10, long j11, boolean z5) {
        C1550C c1550c = new C1550C(obj, i10, i11, j11, -1);
        z2.O o3 = this.f7156a;
        long a2 = q5.g(obj, o3).a(i10, i11);
        if (i11 == o3.e(i10)) {
            o3.f58789g.getClass();
        }
        o3.g(i10);
        long j12 = 0;
        if (a2 != -9223372036854775807L && 0 >= a2) {
            j12 = Math.max(0L, a2 - 1);
        }
        return new Z(c1550c, j12, j10, -9223372036854775807L, a2, z5, false, false, false, false);
    }

    public final Z f(z2.Q q5, Object obj, long j10, long j11, long j12, boolean z5) {
        long j13;
        z2.O o3 = this.f7156a;
        q5.g(obj, o3);
        int b7 = o3.b(j10);
        boolean z6 = false;
        if (b7 != -1) {
            o3.g(b7);
        } else if (o3.f58789g.f58874a > 0) {
            o3.g(0);
        }
        C1550C c1550c = new C1550C(obj, j12, b7);
        if (!c1550c.b() && b7 == -1) {
            z6 = true;
        }
        boolean j14 = j(q5, c1550c);
        boolean i10 = i(q5, c1550c, z6);
        if (b7 != -1) {
            o3.g(b7);
        }
        if (b7 != -1) {
            o3.f(b7);
        }
        if (b7 != -1) {
            o3.d(b7);
            j13 = 0;
        } else {
            j13 = -9223372036854775807L;
        }
        long j15 = (j13 == -9223372036854775807L || j13 == Long.MIN_VALUE) ? o3.f58786d : j13;
        return new Z(c1550c, (j15 == -9223372036854775807L || j10 < j15) ? j10 : Math.max(0L, j15 - 1), j11, j13, j15, z5, false, z6, j14, i10);
    }

    public final Y g() {
        return this.f7166k;
    }

    public final Z h(z2.Q q5, Z z5) {
        long j10;
        C1550C c1550c = z5.f7125a;
        boolean b7 = c1550c.b();
        int i10 = c1550c.f23259e;
        boolean z6 = !b7 && i10 == -1;
        int i11 = c1550c.f23256b;
        boolean j11 = j(q5, c1550c);
        boolean i12 = i(q5, c1550c, z6);
        Object obj = c1550c.f23255a;
        z2.O o3 = this.f7156a;
        q5.g(obj, o3);
        if (c1550c.b() || i10 == -1) {
            j10 = -9223372036854775807L;
        } else {
            o3.d(i10);
            j10 = 0;
        }
        long a2 = c1550c.b() ? o3.a(i11, c1550c.f23257c) : (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? o3.f58786d : j10;
        if (c1550c.b()) {
            o3.g(i11);
        } else if (i10 != -1) {
            o3.g(i10);
        }
        return new Z(c1550c, z5.f7126b, z5.f7127c, j10, a2, z5.f7130f, false, z6, j11, i12);
    }

    public final boolean i(z2.Q q5, C1550C c1550c, boolean z5) {
        int b7 = q5.b(c1550c.f23255a);
        if (!q5.m(q5.f(b7, this.f7156a, false).f58785c, this.f7157b, 0L).f58800i) {
            if (q5.d(b7, this.f7156a, this.f7157b, this.f7162g, this.f7163h) == -1 && z5) {
                return true;
            }
        }
        return false;
    }

    public final boolean j(z2.Q q5, C1550C c1550c) {
        boolean z5 = !c1550c.b() && c1550c.f23259e == -1;
        Object obj = c1550c.f23255a;
        if (z5) {
            if (q5.m(q5.g(obj, this.f7156a).f58785c, this.f7157b, 0L).f58804o == q5.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void k() {
        Y y6 = this.m;
        if (y6 == null || y6.h()) {
            this.m = null;
            for (int i10 = 0; i10 < this.f7170q.size(); i10++) {
                Y y10 = (Y) this.f7170q.get(i10);
                if (!y10.h()) {
                    this.m = y10;
                    return;
                }
            }
        }
    }

    public final void l() {
        hd.E z5 = hd.J.z();
        for (Y y6 = this.f7164i; y6 != null; y6 = y6.m) {
            z5.b(y6.f7117g.f7125a);
        }
        Y y10 = this.f7165j;
        this.f7159d.c(new a0(this, z5, y10 == null ? null : y10.f7117g.f7125a, 0));
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [c3.g0, java.lang.Object] */
    public final void m(long j10) {
        Y y6 = this.f7167l;
        if (y6 != null) {
            P4.y.x(y6.m == null);
            if (y6.f7115e) {
                y6.f7111a.v(j10 - y6.f7124p);
            }
        }
    }

    public final int n(Y y6) {
        y6.getClass();
        int i10 = 0;
        if (y6.equals(this.f7167l)) {
            return 0;
        }
        this.f7167l = y6;
        while (true) {
            y6 = y6.m;
            if (y6 == null) {
                break;
            }
            if (y6 == this.f7165j) {
                Y y10 = this.f7164i;
                this.f7165j = y10;
                this.f7166k = y10;
                i10 = 3;
            }
            if (y6 == this.f7166k) {
                this.f7166k = this.f7165j;
                i10 |= 2;
            }
            y6.i();
            this.n--;
        }
        Y y11 = this.f7167l;
        y11.getClass();
        if (y11.m != null) {
            y11.b();
            y11.m = null;
            y11.c();
        }
        l();
        return i10;
    }

    public final C1550C p(z2.Q q5, Object obj, long j10) {
        long q10;
        int b7;
        Object obj2 = obj;
        z2.O o3 = this.f7156a;
        int i10 = q5.g(obj2, o3).f58785c;
        Object obj3 = this.f7168o;
        if (obj3 == null || (b7 = q5.b(obj3)) == -1 || q5.f(b7, o3, false).f58785c != i10) {
            Y y6 = this.f7164i;
            while (true) {
                if (y6 == null) {
                    Y y10 = this.f7164i;
                    while (true) {
                        if (y10 != null) {
                            int b8 = q5.b(y10.f7112b);
                            if (b8 != -1 && q5.f(b8, o3, false).f58785c == i10) {
                                q10 = y10.f7117g.f7125a.f23258d;
                                break;
                            }
                            y10 = y10.m;
                        } else {
                            q10 = q(obj2);
                            if (q10 == -1) {
                                q10 = this.f7161f;
                                this.f7161f = 1 + q10;
                                if (this.f7164i == null) {
                                    this.f7168o = obj2;
                                    this.f7169p = q10;
                                }
                            }
                        }
                    }
                } else {
                    if (y6.f7112b.equals(obj2)) {
                        q10 = y6.f7117g.f7125a.f23258d;
                        break;
                    }
                    y6 = y6.m;
                }
            }
        } else {
            q10 = this.f7169p;
        }
        q5.g(obj2, o3);
        int i11 = o3.f58785c;
        z2.P p10 = this.f7157b;
        q5.n(i11, p10);
        boolean z5 = false;
        for (int b10 = q5.b(obj); b10 >= p10.n; b10--) {
            q5.f(b10, o3, true);
            boolean z6 = o3.f58789g.f58874a > 0;
            z5 |= z6;
            if (o3.c(o3.f58786d) != -1) {
                obj2 = o3.f58784b;
                obj2.getClass();
            }
            if (z5 && (!z6 || o3.f58786d != 0)) {
                break;
            }
        }
        return o(q5, obj2, j10, q10, this.f7157b, this.f7156a);
    }

    public final long q(Object obj) {
        for (int i10 = 0; i10 < this.f7170q.size(); i10++) {
            Y y6 = (Y) this.f7170q.get(i10);
            if (y6.f7112b.equals(obj)) {
                return y6.f7117g.f7125a.f23258d;
            }
        }
        return -1L;
    }

    public final int r(z2.Q q5) {
        z2.Q q10;
        Y y6;
        Y y10 = this.f7164i;
        if (y10 == null) {
            return 0;
        }
        int b7 = q5.b(y10.f7112b);
        while (true) {
            q10 = q5;
            b7 = q10.d(b7, this.f7156a, this.f7157b, this.f7162g, this.f7163h);
            while (true) {
                y10.getClass();
                y6 = y10.m;
                if (y6 == null || y10.f7117g.f7132h) {
                    break;
                }
                y10 = y6;
            }
            if (b7 == -1 || y6 == null || q10.b(y6.f7112b) != b7) {
                break;
            }
            y10 = y6;
            q5 = q10;
        }
        int n = n(y10);
        y10.f7117g = h(q10, y10.f7117g);
        return n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b4, code lost:
    
        return n(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a6 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int s(z2.Q r18, long r19, long r21, long r23) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            I2.Y r2 = r0.f7164i
            r3 = 0
        L7:
            r4 = 0
            if (r2 == 0) goto Lb5
            I2.Z r5 = r2.f7117g
            if (r3 != 0) goto L15
            I2.Z r3 = r0.h(r1, r5)
            r6 = r19
            goto L30
        L15:
            r6 = r19
            I2.Z r8 = r0.c(r1, r3, r6)
            if (r8 == 0) goto Lb0
            long r9 = r5.f7126b
            long r11 = r8.f7126b
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto Lb0
            c3.C r9 = r5.f7125a
            c3.C r10 = r8.f7125a
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto Lb0
            r3 = r8
        L30:
            long r8 = r3.f7129e
            long r10 = r5.f7127c
            long r12 = r5.f7129e
            I2.Z r10 = r3.a(r10)
            r2.f7117g = r10
            int r10 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r10 == 0) goto La7
            r2.k()
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r1 != 0) goto L52
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L55
        L52:
            long r10 = r2.f7124p
            long r8 = r8 + r10
        L55:
            I2.Y r1 = r0.f7165j
            r10 = 1
            r14 = -9223372036854775808
            if (r2 != r1) goto L6c
            I2.Z r1 = r2.f7117g
            boolean r1 = r1.f7131g
            if (r1 != 0) goto L6c
            int r1 = (r21 > r14 ? 1 : (r21 == r14 ? 0 : -1))
            if (r1 == 0) goto L6a
            int r1 = (r21 > r8 ? 1 : (r21 == r8 ? 0 : -1))
            if (r1 < 0) goto L6c
        L6a:
            r1 = r10
            goto L6d
        L6c:
            r1 = r4
        L6d:
            I2.Y r11 = r0.f7166k
            if (r2 != r11) goto L7b
            int r11 = (r23 > r14 ? 1 : (r23 == r14 ? 0 : -1))
            if (r11 == 0) goto L79
            int r8 = (r23 > r8 ? 1 : (r23 == r8 ? 0 : -1))
            if (r8 < 0) goto L7b
        L79:
            r8 = r10
            goto L7c
        L7b:
            r8 = r4
        L7c:
            int r2 = r0.n(r2)
            if (r2 == 0) goto L83
            return r2
        L83:
            int r2 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r2 != 0) goto L99
            long r11 = r5.f7128d
            int r5 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r5 != 0) goto L99
            long r11 = r3.f7128d
            int r3 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r3 == 0) goto L99
            int r3 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r3 == 0) goto L99
            r3 = r10
            goto L9a
        L99:
            r3 = r4
        L9a:
            if (r1 == 0) goto La1
            if (r2 != 0) goto La0
            if (r3 == 0) goto La1
        La0:
            r4 = r10
        La1:
            if (r8 == 0) goto La6
            r1 = r4 | 2
            return r1
        La6:
            return r4
        La7:
            I2.Y r3 = r2.m
            r16 = r3
            r3 = r2
            r2 = r16
            goto L7
        Lb0:
            int r1 = r0.n(r3)
            return r1
        Lb5:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.b0.s(z2.Q, long, long, long):int");
    }
}
