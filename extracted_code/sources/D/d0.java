package D;

import B.C0133e0;
import Rd.A0;
import S0.AbstractC0880o;
import S0.AbstractC0882q;
import S0.D0;
import S0.InterfaceC0883s;
import S0.InterfaceC0884t;
import a1.C1111k;
import a1.InterfaceC1098A;
import android.view.View;
import androidx.compose.ui.node.NodeCoordinator;
import h0.H0;
import h0.InterfaceC3475b0;
import kotlin.Unit;
import q1.InterfaceC4633e;
import t0.AbstractC4836q;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class d0 extends AbstractC4836q implements InterfaceC0884t, InterfaceC0883s, D0, S0.o0 {

    /* renamed from: o, reason: collision with root package name */
    public W7.t f2888o;

    /* renamed from: p, reason: collision with root package name */
    public a0.a0 f2889p;

    /* renamed from: q, reason: collision with root package name */
    public p0 f2890q;

    /* renamed from: r, reason: collision with root package name */
    public View f2891r;

    /* renamed from: s, reason: collision with root package name */
    public InterfaceC4633e f2892s;

    /* renamed from: t, reason: collision with root package name */
    public o0 f2893t;

    /* renamed from: v, reason: collision with root package name */
    public h0.F f2894v;

    /* renamed from: x, reason: collision with root package name */
    public q1.r f2896x;

    /* renamed from: y, reason: collision with root package name */
    public fl.i f2897y;
    public final InterfaceC3475b0 u = androidx.compose.runtime.d.i(null, h0.W.f45773c);

    /* renamed from: w, reason: collision with root package name */
    public long f2895w = 9205357640488583168L;

    public d0(W7.t tVar, a0.a0 a0Var, p0 p0Var) {
        this.f2888o = tVar;
        this.f2889p = a0Var;
        this.f2890q = p0Var;
    }

    @Override // t0.AbstractC4836q
    public final void C0() {
        D();
        this.f2897y = A0.a(0, null, null, 7);
        dl.J.x(y0(), null, dl.H.f42935d, new C0133e0(this, null, 3), 1);
    }

    @Override // S0.o0
    public final void D() {
        AbstractC0882q.p(this, new c0(this, 0));
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        o0 o0Var = this.f2893t;
        if (o0Var != null) {
            ((q0) o0Var).d();
        }
        this.f2893t = null;
    }

    @Override // S0.InterfaceC0883s
    public final void I(S0.M m) {
        m.a();
        fl.i iVar = this.f2897y;
        if (iVar != null) {
            iVar.n(Unit.INSTANCE);
        }
    }

    public final long K0() {
        if (this.f2894v == null) {
            this.f2894v = androidx.compose.runtime.d.e(new c0(this, 2));
        }
        h0.F f6 = this.f2894v;
        if (f6 != null) {
            return ((C5364b) f6.getValue()).f58658a;
        }
        return 9205357640488583168L;
    }

    public final void L0() {
        o0 o0Var = this.f2893t;
        if (o0Var != null) {
            ((q0) o0Var).d();
        }
        View view = this.f2891r;
        if (view == null) {
            view = AbstractC0882q.q(this);
        }
        this.f2891r = view;
        InterfaceC4633e interfaceC4633e = this.f2892s;
        if (interfaceC4633e == null) {
            interfaceC4633e = AbstractC0880o.g(this).f20970x;
        }
        this.f2892s = interfaceC4633e;
        this.f2893t = this.f2890q.a(view, interfaceC4633e);
        N0();
    }

    public final void M0() {
        InterfaceC4633e interfaceC4633e = this.f2892s;
        if (interfaceC4633e == null) {
            interfaceC4633e = AbstractC0880o.g(this).f20970x;
            this.f2892s = interfaceC4633e;
        }
        long j10 = ((C5364b) this.f2888o.invoke(interfaceC4633e)).f58658a;
        if ((j10 & 9223372034707292159L) == 9205357640488583168L || (9223372034707292159L & K0()) == 9205357640488583168L) {
            this.f2895w = 9205357640488583168L;
            o0 o0Var = this.f2893t;
            if (o0Var != null) {
                ((q0) o0Var).d();
                return;
            }
            return;
        }
        this.f2895w = C5364b.f(K0(), j10);
        if (this.f2893t == null) {
            L0();
        }
        o0 o0Var2 = this.f2893t;
        if (o0Var2 != null) {
            o0Var2.a(this.f2895w, 9205357640488583168L);
        }
        N0();
    }

    public final void N0() {
        InterfaceC4633e interfaceC4633e;
        o0 o0Var = this.f2893t;
        if (o0Var == null || (interfaceC4633e = this.f2892s) == null) {
            return;
        }
        q0 q0Var = (q0) o0Var;
        long e10 = q0Var.e();
        q1.r rVar = this.f2896x;
        if (rVar != null && e10 == rVar.f54258a) {
            return;
        }
        this.f2889p.invoke(new q1.l(interfaceC4633e.l(q1.s.k(q0Var.e()))));
        this.f2896x = new q1.r(q0Var.e());
    }

    @Override // S0.D0
    public final void o(InterfaceC1098A interfaceC1098A) {
        ((C1111k) interfaceC1098A).s(e0.f2903a, new c0(this, 1));
    }

    @Override // S0.InterfaceC0884t
    public final void v0(NodeCoordinator nodeCoordinator) {
        ((H0) this.u).setValue(nodeCoordinator);
    }
}
