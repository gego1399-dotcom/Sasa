package D;

import F.C0343l;
import F.EnumC0338i0;
import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.AbstractC0882q;
import S0.InterfaceC0878m;
import S0.InterfaceC0879n;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class y0 extends AbstractC0881p implements InterfaceC0878m, S0.o0 {

    /* renamed from: A, reason: collision with root package name */
    public C0240m f3035A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f3036B;

    /* renamed from: q, reason: collision with root package name */
    public F.z0 f3037q;

    /* renamed from: r, reason: collision with root package name */
    public EnumC0338i0 f3038r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f3039s;

    /* renamed from: t, reason: collision with root package name */
    public C0343l f3040t;
    public G.j u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f3041v;

    /* renamed from: w, reason: collision with root package name */
    public C0240m f3042w;

    /* renamed from: x, reason: collision with root package name */
    public F.y0 f3043x;

    /* renamed from: y, reason: collision with root package name */
    public InterfaceC0879n f3044y;

    /* renamed from: z, reason: collision with root package name */
    public C0241n f3045z;

    @Override // t0.AbstractC4836q
    public final void C0() {
        this.f3036B = O0();
        N0();
        if (this.f3043x == null) {
            F.z0 z0Var = this.f3037q;
            F.y0 y0Var = new F.y0(this.f3041v ? this.f3035A : this.f3042w, this.f3040t, this.f3038r, z0Var, this.u, this.f3039s, this.f3036B);
            K0(y0Var);
            this.f3043x = y0Var;
        }
    }

    @Override // S0.o0
    public final void D() {
        C0241n c0241n = (C0241n) AbstractC0882q.e(this, n0.f2971a);
        if (Intrinsics.areEqual(c0241n, this.f3045z)) {
            return;
        }
        this.f3045z = c0241n;
        this.f3035A = null;
        InterfaceC0879n interfaceC0879n = this.f3044y;
        if (interfaceC0879n != null) {
            L0(interfaceC0879n);
        }
        this.f3044y = null;
        N0();
        F.y0 y0Var = this.f3043x;
        if (y0Var != null) {
            F.z0 z0Var = this.f3037q;
            EnumC0338i0 enumC0338i0 = this.f3038r;
            y0Var.W0(this.f3041v ? this.f3035A : this.f3042w, this.f3040t, enumC0338i0, z0Var, this.u, this.f3039s, this.f3036B);
        }
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        InterfaceC0879n interfaceC0879n = this.f3044y;
        if (interfaceC0879n != null) {
            L0(interfaceC0879n);
        }
    }

    public final void N0() {
        InterfaceC0879n interfaceC0879n = this.f3044y;
        if (interfaceC0879n != null) {
            if (((AbstractC4836q) interfaceC0879n).f54998a.n) {
                return;
            }
            K0(interfaceC0879n);
            return;
        }
        if (this.f3041v) {
            AbstractC0882q.p(this, new B.I(4, this));
        }
        C0240m c0240m = this.f3041v ? this.f3035A : this.f3042w;
        if (c0240m != null) {
            AbstractC0881p abstractC0881p = c0240m.f2965i;
            if (abstractC0881p.f54998a.n) {
                return;
            }
            K0(abstractC0881p);
            this.f3044y = abstractC0881p;
        }
    }

    public final boolean O0() {
        q1.t tVar = q1.t.f54259a;
        if (this.n) {
            tVar = AbstractC0880o.g(this).f20971y;
        }
        return tVar != q1.t.f54260b || this.f3038r == EnumC0338i0.f4684a;
    }

    public final void P0(C0240m c0240m, C0343l c0343l, EnumC0338i0 enumC0338i0, F.z0 z0Var, G.j jVar, boolean z5, boolean z6) {
        boolean z10;
        this.f3037q = z0Var;
        this.f3038r = enumC0338i0;
        boolean z11 = true;
        if (this.f3041v != z5) {
            this.f3041v = z5;
            z10 = true;
        } else {
            z10 = false;
        }
        if (Intrinsics.areEqual(this.f3042w, c0240m)) {
            z11 = false;
        } else {
            this.f3042w = c0240m;
        }
        if (z10 || (z11 && !z5)) {
            InterfaceC0879n interfaceC0879n = this.f3044y;
            if (interfaceC0879n != null) {
                L0(interfaceC0879n);
            }
            this.f3044y = null;
            N0();
        }
        this.f3039s = z6;
        this.f3040t = c0343l;
        this.u = jVar;
        boolean O02 = O0();
        this.f3036B = O02;
        F.y0 y0Var = this.f3043x;
        if (y0Var != null) {
            y0Var.W0(this.f3041v ? this.f3035A : this.f3042w, c0343l, enumC0338i0, z0Var, jVar, z6, O02);
        }
    }

    @Override // S0.InterfaceC0879n
    public final void x() {
        boolean O02 = O0();
        if (this.f3036B != O02) {
            this.f3036B = O02;
            F.z0 z0Var = this.f3037q;
            EnumC0338i0 enumC0338i0 = this.f3038r;
            boolean z5 = this.f3041v;
            P0(z5 ? this.f3035A : this.f3042w, this.f3040t, enumC0338i0, z0Var, this.u, z5, this.f3039s);
        }
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return false;
    }
}
