package A;

import B.A0;
import B.B0;
import B.I0;
import h0.H0;
import kotlin.jvm.functions.Function0;
import q1.AbstractC4632d;
import t0.C4822c;
import t0.InterfaceC4824e;

/* loaded from: classes3.dex */
public final class d0 extends k0 {

    /* renamed from: o, reason: collision with root package name */
    public I0 f106o;

    /* renamed from: p, reason: collision with root package name */
    public B0 f107p;

    /* renamed from: q, reason: collision with root package name */
    public B0 f108q;

    /* renamed from: r, reason: collision with root package name */
    public e0 f109r;

    /* renamed from: s, reason: collision with root package name */
    public f0 f110s;

    /* renamed from: t, reason: collision with root package name */
    public Function0 f111t;
    public U u;

    /* renamed from: v, reason: collision with root package name */
    public long f112v = androidx.compose.animation.c.f20661a;

    /* renamed from: w, reason: collision with root package name */
    public InterfaceC4824e f113w;

    /* renamed from: x, reason: collision with root package name */
    public final c0 f114x;

    public d0(I0 i02, B0 b0, B0 b02, e0 e0Var, f0 f0Var, Function0 function0, U u) {
        this.f106o = i02;
        this.f107p = b0;
        this.f108q = b02;
        this.f109r = e0Var;
        this.f110s = f0Var;
        this.f111t = function0;
        this.u = u;
        AbstractC4632d.b(0, 0, 15);
        this.f114x = new c0(this, 0);
        new c0(this, 1);
    }

    @Override // t0.AbstractC4836q
    public final void C0() {
        this.f112v = androidx.compose.animation.c.f20661a;
    }

    public final InterfaceC4824e K0() {
        InterfaceC4824e interfaceC4824e;
        InterfaceC4824e interfaceC4824e2;
        if (this.f106o.f().c(T.f70a, T.f71b)) {
            O o3 = this.f109r.f117a.f204b;
            if (o3 != null && (interfaceC4824e2 = o3.f60a) != null) {
                return interfaceC4824e2;
            }
            O o10 = this.f110s.f129a.f204b;
            if (o10 != null) {
                return o10.f60a;
            }
            return null;
        }
        O o11 = this.f110s.f129a.f204b;
        if (o11 != null && (interfaceC4824e = o11.f60a) != null) {
            return interfaceC4824e;
        }
        O o12 = this.f109r.f117a.f204b;
        if (o12 != null) {
            return o12.f60a;
        }
        return null;
    }

    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        A0.W w6;
        if (this.f106o.f1015a.C2() == ((H0) this.f106o.f1018d).getValue()) {
            this.f113w = null;
        } else if (this.f113w == null) {
            InterfaceC4824e K02 = K0();
            if (K02 == null) {
                K02 = C4822c.f54971a;
            }
            this.f113w = K02;
        }
        boolean B10 = o3.B();
        kotlin.collections.t tVar = kotlin.collections.t.f50853a;
        if (B10) {
            Q0.b0 L10 = l10.L(j10);
            long j11 = (L10.f12597a << 32) | (L10.f12598b & 4294967295L);
            this.f112v = j11;
            return o3.Q((int) (j11 >> 32), (int) (4294967295L & j11), tVar, new J(L10, 1));
        }
        if (!((Boolean) this.f111t.invoke()).booleanValue()) {
            Q0.b0 L11 = l10.L(j10);
            return o3.Q(L11.f12597a, L11.f12598b, tVar, new J(L11, 2));
        }
        U u = this.u;
        B0 b0 = u.f74a;
        B0 b02 = u.f75b;
        I0 i02 = u.f76c;
        e0 e0Var = u.f77d;
        u0 u0Var = e0Var.f117a;
        f0 f0Var = u.f78e;
        B0 b03 = u.f79f;
        A0 a2 = b0 != null ? b0.a(new V(e0Var, f0Var, 0), new V(e0Var, f0Var, 1)) : null;
        A0 a10 = b02 != null ? b02.a(new V(e0Var, f0Var, 2), new V(e0Var, f0Var, 3)) : null;
        if (i02.f1015a.C2() == T.f70a) {
            l0 l0Var = u0Var.f205c;
            if (l0Var != null) {
                w6 = new A0.W(l0Var.f154a);
            } else {
                l0 l0Var2 = f0Var.f129a.f205c;
                if (l0Var2 != null) {
                    w6 = new A0.W(l0Var2.f154a);
                }
                w6 = null;
            }
        } else {
            l0 l0Var3 = f0Var.f129a.f205c;
            if (l0Var3 != null) {
                w6 = new A0.W(l0Var3.f154a);
            } else {
                l0 l0Var4 = u0Var.f205c;
                if (l0Var4 != null) {
                    w6 = new A0.W(l0Var4.f154a);
                }
                w6 = null;
            }
        }
        C0043l c0043l = new C0043l(a2, a10, b03 != null ? b03.a(G.f27k, new C0043l(w6, e0Var, f0Var, 2)) : null, 1);
        Q0.b0 L12 = l10.L(j10);
        long j12 = (L12.f12597a << 32) | (L12.f12598b & 4294967295L);
        long j13 = !q1.r.a(this.f112v, androidx.compose.animation.c.f20661a) ? this.f112v : j12;
        B0 b04 = this.f107p;
        A0 a11 = b04 != null ? b04.a(this.f114x, new b0(this, j13, 0)) : null;
        if (a11 != null) {
            j12 = ((q1.r) a11.getValue()).f54258a;
        }
        long d7 = AbstractC4632d.d(j10, j12);
        B0 b05 = this.f108q;
        long j14 = b05 != null ? ((q1.n) b05.a(G.f30p, new b0(this, j13, 1)).getValue()).f54252a : 0L;
        InterfaceC4824e interfaceC4824e = this.f113w;
        return o3.Q((int) (d7 >> 32), (int) (d7 & 4294967295L), tVar, new a0(L12, q1.n.c(interfaceC4824e != null ? interfaceC4824e.a(j13, d7, q1.t.f54259a) : 0L, 0L), j14, c0043l));
    }
}
