package c3;

import I2.v0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class l0 implements InterfaceC1548A, InterfaceC1581z {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1548A f23480a;

    /* renamed from: b, reason: collision with root package name */
    public final long f23481b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC1581z f23482c;

    public l0(InterfaceC1548A interfaceC1548A, long j10) {
        this.f23480a = interfaceC1548A;
        this.f23481b = j10;
    }

    @Override // c3.InterfaceC1548A
    public final long b(long j10, v0 v0Var) {
        long j11 = this.f23481b;
        return this.f23480a.b(j10 - j11, v0Var) + j11;
    }

    @Override // c3.g0
    public final boolean c(I2.W w6) {
        I2.V v10 = new I2.V();
        long j10 = w6.f7108a;
        v10.f7106b = w6.f7109b;
        v10.f7107c = w6.f7110c;
        v10.f7105a = j10 - this.f23481b;
        return this.f23480a.c(new I2.W(v10));
    }

    @Override // c3.g0
    public final long d() {
        long d7 = this.f23480a.d();
        if (d7 == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return d7 + this.f23481b;
    }

    @Override // c3.InterfaceC1548A
    public final long f(long j10) {
        long j11 = this.f23481b;
        return this.f23480a.f(j10 - j11) + j11;
    }

    @Override // c3.InterfaceC1548A
    public final List g(ArrayList arrayList) {
        return this.f23480a.g(arrayList);
    }

    @Override // c3.InterfaceC1548A
    public final long h() {
        long h6 = this.f23480a.h();
        if (h6 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return h6 + this.f23481b;
    }

    @Override // c3.InterfaceC1548A
    public final long i(f3.t[] tVarArr, boolean[] zArr, e0[] e0VarArr, boolean[] zArr2, long j10) {
        e0[] e0VarArr2 = new e0[e0VarArr.length];
        int i10 = 0;
        while (true) {
            e0 e0Var = null;
            if (i10 >= e0VarArr.length) {
                break;
            }
            k0 k0Var = (k0) e0VarArr[i10];
            if (k0Var != null) {
                e0Var = k0Var.f23475a;
            }
            e0VarArr2[i10] = e0Var;
            i10++;
        }
        InterfaceC1548A interfaceC1548A = this.f23480a;
        long j11 = this.f23481b;
        long i11 = interfaceC1548A.i(tVarArr, zArr, e0VarArr2, zArr2, j10 - j11);
        for (int i12 = 0; i12 < e0VarArr.length; i12++) {
            e0 e0Var2 = e0VarArr2[i12];
            if (e0Var2 == null) {
                e0VarArr[i12] = null;
            } else {
                e0 e0Var3 = e0VarArr[i12];
                if (e0Var3 == null || ((k0) e0Var3).f23475a != e0Var2) {
                    e0VarArr[i12] = new k0(e0Var2, j11);
                }
            }
        }
        return i11 + j11;
    }

    @Override // c3.g0
    public final boolean isLoading() {
        return this.f23480a.isLoading();
    }

    @Override // c3.f0
    public final void j(g0 g0Var) {
        InterfaceC1581z interfaceC1581z = this.f23482c;
        interfaceC1581z.getClass();
        interfaceC1581z.j(this);
    }

    @Override // c3.InterfaceC1548A
    public final void k(InterfaceC1581z interfaceC1581z, long j10) {
        this.f23482c = interfaceC1581z;
        this.f23480a.k(this, j10 - this.f23481b);
    }

    @Override // c3.InterfaceC1548A
    public final void l() {
        this.f23480a.l();
    }

    @Override // c3.InterfaceC1581z
    public final void o(InterfaceC1548A interfaceC1548A) {
        InterfaceC1581z interfaceC1581z = this.f23482c;
        interfaceC1581z.getClass();
        interfaceC1581z.o(this);
    }

    @Override // c3.InterfaceC1548A
    public final n0 r() {
        return this.f23480a.r();
    }

    @Override // c3.g0
    public final long s() {
        long s6 = this.f23480a.s();
        if (s6 == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return s6 + this.f23481b;
    }

    @Override // c3.InterfaceC1548A
    public final void u(long j10, boolean z5) {
        this.f23480a.u(j10 - this.f23481b, z5);
    }

    @Override // c3.g0
    public final void v(long j10) {
        this.f23480a.v(j10 - this.f23481b);
    }
}
