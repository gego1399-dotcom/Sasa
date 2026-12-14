package c3;

import I2.v0;
import java.util.ArrayList;
import java.util.List;

/* renamed from: c3.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1560d implements InterfaceC1548A, InterfaceC1581z {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1548A f23400a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC1581z f23401b;

    /* renamed from: c, reason: collision with root package name */
    public C1559c[] f23402c = new C1559c[0];

    /* renamed from: d, reason: collision with root package name */
    public long f23403d;

    /* renamed from: e, reason: collision with root package name */
    public long f23404e;

    /* renamed from: f, reason: collision with root package name */
    public long f23405f;

    /* renamed from: g, reason: collision with root package name */
    public long f23406g;

    /* renamed from: h, reason: collision with root package name */
    public C1563g f23407h;

    public C1560d(InterfaceC1548A interfaceC1548A, boolean z5, long j10, long j11) {
        this.f23400a = interfaceC1548A;
        this.f23403d = z5 ? j10 : -9223372036854775807L;
        this.f23404e = -9223372036854775807L;
        this.f23405f = j10;
        this.f23406g = j11;
    }

    public final boolean a() {
        return this.f23403d != -9223372036854775807L;
    }

    @Override // c3.InterfaceC1548A
    public final long b(long j10, v0 v0Var) {
        long j11 = this.f23405f;
        if (j10 == j11) {
            return j11;
        }
        long k10 = C2.P.k(v0Var.f7369a, 0L, j10 - j11);
        long j12 = v0Var.f7370b;
        long j13 = this.f23406g;
        long k11 = C2.P.k(j12, 0L, j13 == Long.MIN_VALUE ? Long.MAX_VALUE : j13 - j10);
        if (k10 != v0Var.f7369a || k11 != v0Var.f7370b) {
            v0Var = new v0(k10, k11);
        }
        return this.f23400a.b(j10, v0Var);
    }

    @Override // c3.g0
    public final boolean c(I2.W w6) {
        return this.f23400a.c(w6);
    }

    @Override // c3.g0
    public final long d() {
        long d7 = this.f23400a.d();
        if (d7 != Long.MIN_VALUE) {
            long j10 = this.f23406g;
            if (j10 == Long.MIN_VALUE || d7 < j10) {
                return d7;
            }
        }
        return Long.MIN_VALUE;
    }

    public final void e(long j10) {
        this.f23405f = 0L;
        this.f23406g = j10;
    }

    @Override // c3.InterfaceC1548A
    public final long f(long j10) {
        this.f23403d = -9223372036854775807L;
        for (C1559c c1559c : this.f23402c) {
            if (c1559c != null) {
                c1559c.f23398b = false;
            }
        }
        long f6 = this.f23400a.f(j10);
        long j11 = this.f23405f;
        long j12 = this.f23406g;
        long max = Math.max(f6, j11);
        return j12 != Long.MIN_VALUE ? Math.min(max, j12) : max;
    }

    @Override // c3.InterfaceC1548A
    public final List g(ArrayList arrayList) {
        return this.f23400a.g(arrayList);
    }

    @Override // c3.InterfaceC1548A
    public final long h() {
        if (a()) {
            long j10 = this.f23403d;
            this.f23403d = -9223372036854775807L;
            this.f23404e = j10;
            long h6 = h();
            return h6 != -9223372036854775807L ? h6 : j10;
        }
        long h10 = this.f23400a.h();
        if (h10 != -9223372036854775807L) {
            long j11 = this.f23405f;
            long j12 = this.f23406g;
            long max = Math.max(h10, j11);
            if (j12 != Long.MIN_VALUE) {
                max = Math.min(max, j12);
            }
            if (max != this.f23404e) {
                this.f23404e = max;
                return max;
            }
        }
        return -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    @Override // c3.InterfaceC1548A
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long i(f3.t[] r18, boolean[] r19, c3.e0[] r20, boolean[] r21, long r22) {
        /*
            r17 = this;
            r0 = r17
            r8 = r20
            int r1 = r8.length
            c3.c[] r1 = new c3.C1559c[r1]
            r0.f23402c = r1
            int r1 = r8.length
            c3.e0[] r4 = new c3.e0[r1]
            r1 = 0
        Ld:
            int r2 = r8.length
            if (r1 >= r2) goto L23
            c3.c[] r2 = r0.f23402c
            r3 = r8[r1]
            c3.c r3 = (c3.C1559c) r3
            r2[r1] = r3
            if (r3 == 0) goto L1d
            c3.e0 r10 = r3.f23397a
            goto L1e
        L1d:
            r10 = 0
        L1e:
            r4[r1] = r10
            int r1 = r1 + 1
            goto Ld
        L23:
            c3.A r1 = r0.f23400a
            r2 = r18
            r3 = r19
            r5 = r21
            r6 = r22
            long r11 = r1.i(r2, r3, r4, r5, r6)
            long r13 = r0.f23406g
            r3 = 0
            long r9 = java.lang.Math.max(r11, r6)
            r15 = -9223372036854775808
            int r5 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r5 == 0) goto L42
            long r9 = java.lang.Math.min(r9, r13)
        L42:
            boolean r5 = r0.a()
            if (r5 == 0) goto L6e
            int r5 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r5 >= 0) goto L4d
            goto L69
        L4d:
            r5 = 0
            int r5 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r5 == 0) goto L6e
            int r5 = r2.length
            r6 = 0
        L55:
            if (r6 >= r5) goto L6e
            r7 = r2[r6]
            if (r7 == 0) goto L6b
            androidx.media3.common.b r7 = r7.s()
            java.lang.String r11 = r7.n
            java.lang.String r7 = r7.f21807k
            boolean r7 = z2.E.a(r11, r7)
            if (r7 != 0) goto L6b
        L69:
            r5 = r9
            goto L73
        L6b:
            int r6 = r6 + 1
            goto L55
        L6e:
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L73:
            r0.f23403d = r5
            r1 = 0
        L76:
            int r2 = r8.length
            if (r1 >= r2) goto L9c
            r2 = r4[r1]
            if (r2 != 0) goto L82
            c3.c[] r2 = r0.f23402c
            r2[r1] = r3
            goto L93
        L82:
            c3.c[] r5 = r0.f23402c
            r6 = r5[r1]
            if (r6 == 0) goto L8c
            c3.e0 r6 = r6.f23397a
            if (r6 == r2) goto L93
        L8c:
            c3.c r6 = new c3.c
            r6.<init>(r0, r2)
            r5[r1] = r6
        L93:
            c3.c[] r2 = r0.f23402c
            r2 = r2[r1]
            r8[r1] = r2
            int r1 = r1 + 1
            goto L76
        L9c:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: c3.C1560d.i(f3.t[], boolean[], c3.e0[], boolean[], long):long");
    }

    @Override // c3.g0
    public final boolean isLoading() {
        return this.f23400a.isLoading();
    }

    @Override // c3.f0
    public final void j(g0 g0Var) {
        InterfaceC1581z interfaceC1581z = this.f23401b;
        interfaceC1581z.getClass();
        interfaceC1581z.j(this);
    }

    @Override // c3.InterfaceC1548A
    public final void k(InterfaceC1581z interfaceC1581z, long j10) {
        this.f23401b = interfaceC1581z;
        this.f23400a.k(this, j10);
    }

    @Override // c3.InterfaceC1548A
    public final void l() {
        C1563g c1563g = this.f23407h;
        if (c1563g != null) {
            throw c1563g;
        }
        this.f23400a.l();
    }

    @Override // c3.InterfaceC1581z
    public final void o(InterfaceC1548A interfaceC1548A) {
        if (this.f23407h != null) {
            return;
        }
        InterfaceC1581z interfaceC1581z = this.f23401b;
        interfaceC1581z.getClass();
        interfaceC1581z.o(this);
    }

    @Override // c3.InterfaceC1548A
    public final n0 r() {
        return this.f23400a.r();
    }

    @Override // c3.g0
    public final long s() {
        long s6 = this.f23400a.s();
        if (s6 != Long.MIN_VALUE) {
            long j10 = this.f23406g;
            if (j10 == Long.MIN_VALUE || s6 < j10) {
                return s6;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // c3.InterfaceC1548A
    public final void u(long j10, boolean z5) {
        this.f23400a.u(j10, z5);
    }

    @Override // c3.g0
    public final void v(long j10) {
        this.f23400a.v(j10);
    }
}
