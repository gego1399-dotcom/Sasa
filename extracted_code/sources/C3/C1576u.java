package c3;

import I2.v0;

/* renamed from: c3.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1576u implements InterfaceC1548A, InterfaceC1581z {

    /* renamed from: a, reason: collision with root package name */
    public final C1550C f23514a;

    /* renamed from: b, reason: collision with root package name */
    public final long f23515b;

    /* renamed from: c, reason: collision with root package name */
    public final g3.b f23516c;

    /* renamed from: d, reason: collision with root package name */
    public AbstractC1557a f23517d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC1548A f23518e;

    /* renamed from: f, reason: collision with root package name */
    public InterfaceC1581z f23519f;

    /* renamed from: g, reason: collision with root package name */
    public long f23520g = -9223372036854775807L;

    public C1576u(C1550C c1550c, g3.b bVar, long j10) {
        this.f23514a = c1550c;
        this.f23516c = bVar;
        this.f23515b = j10;
    }

    public final void a(C1550C c1550c) {
        long j10 = this.f23520g;
        if (j10 == -9223372036854775807L) {
            j10 = this.f23515b;
        }
        AbstractC1557a abstractC1557a = this.f23517d;
        abstractC1557a.getClass();
        InterfaceC1548A b7 = abstractC1557a.b(c1550c, this.f23516c, j10);
        this.f23518e = b7;
        if (this.f23519f != null) {
            b7.k(this, j10);
        }
    }

    @Override // c3.InterfaceC1548A
    public final long b(long j10, v0 v0Var) {
        InterfaceC1548A interfaceC1548A = this.f23518e;
        String str = C2.P.f2293a;
        return interfaceC1548A.b(j10, v0Var);
    }

    @Override // c3.g0
    public final boolean c(I2.W w6) {
        InterfaceC1548A interfaceC1548A = this.f23518e;
        return interfaceC1548A != null && interfaceC1548A.c(w6);
    }

    @Override // c3.g0
    public final long d() {
        InterfaceC1548A interfaceC1548A = this.f23518e;
        String str = C2.P.f2293a;
        return interfaceC1548A.d();
    }

    @Override // c3.InterfaceC1548A
    public final long f(long j10) {
        InterfaceC1548A interfaceC1548A = this.f23518e;
        String str = C2.P.f2293a;
        return interfaceC1548A.f(j10);
    }

    @Override // c3.InterfaceC1548A
    public final long h() {
        InterfaceC1548A interfaceC1548A = this.f23518e;
        String str = C2.P.f2293a;
        return interfaceC1548A.h();
    }

    @Override // c3.InterfaceC1548A
    public final long i(f3.t[] tVarArr, boolean[] zArr, e0[] e0VarArr, boolean[] zArr2, long j10) {
        long j11 = this.f23520g;
        long j12 = (j11 == -9223372036854775807L || j10 != this.f23515b) ? j10 : j11;
        this.f23520g = -9223372036854775807L;
        InterfaceC1548A interfaceC1548A = this.f23518e;
        String str = C2.P.f2293a;
        return interfaceC1548A.i(tVarArr, zArr, e0VarArr, zArr2, j12);
    }

    @Override // c3.g0
    public final boolean isLoading() {
        InterfaceC1548A interfaceC1548A = this.f23518e;
        return interfaceC1548A != null && interfaceC1548A.isLoading();
    }

    @Override // c3.f0
    public final void j(g0 g0Var) {
        InterfaceC1581z interfaceC1581z = this.f23519f;
        String str = C2.P.f2293a;
        interfaceC1581z.j(this);
    }

    @Override // c3.InterfaceC1548A
    public final void k(InterfaceC1581z interfaceC1581z, long j10) {
        this.f23519f = interfaceC1581z;
        InterfaceC1548A interfaceC1548A = this.f23518e;
        if (interfaceC1548A != null) {
            long j11 = this.f23520g;
            if (j11 == -9223372036854775807L) {
                j11 = this.f23515b;
            }
            interfaceC1548A.k(this, j11);
        }
    }

    @Override // c3.InterfaceC1548A
    public final void l() {
        InterfaceC1548A interfaceC1548A = this.f23518e;
        if (interfaceC1548A != null) {
            interfaceC1548A.l();
            return;
        }
        AbstractC1557a abstractC1557a = this.f23517d;
        if (abstractC1557a != null) {
            abstractC1557a.k();
        }
    }

    @Override // c3.InterfaceC1581z
    public final void o(InterfaceC1548A interfaceC1548A) {
        InterfaceC1581z interfaceC1581z = this.f23519f;
        String str = C2.P.f2293a;
        interfaceC1581z.o(this);
    }

    @Override // c3.InterfaceC1548A
    public final n0 r() {
        InterfaceC1548A interfaceC1548A = this.f23518e;
        String str = C2.P.f2293a;
        return interfaceC1548A.r();
    }

    @Override // c3.g0
    public final long s() {
        InterfaceC1548A interfaceC1548A = this.f23518e;
        String str = C2.P.f2293a;
        return interfaceC1548A.s();
    }

    @Override // c3.InterfaceC1548A
    public final void u(long j10, boolean z5) {
        InterfaceC1548A interfaceC1548A = this.f23518e;
        String str = C2.P.f2293a;
        interfaceC1548A.u(j10, z5);
    }

    @Override // c3.g0
    public final void v(long j10) {
        InterfaceC1548A interfaceC1548A = this.f23518e;
        String str = C2.P.f2293a;
        interfaceC1548A.v(j10);
    }
}
