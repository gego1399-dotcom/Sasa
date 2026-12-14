package V;

import P.D;
import P2.u;
import Q0.InterfaceC0716w;
import S0.AbstractC0881p;
import S0.InterfaceC0878m;
import U.m;
import a0.C1058L;
import a0.C1059M;
import dl.E0;
import h0.F;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class f extends AbstractC0881p implements InterfaceC0878m, W.e {

    /* renamed from: q, reason: collision with root package name */
    public u f16421q;

    /* renamed from: r, reason: collision with root package name */
    public C1058L f16422r;

    /* renamed from: s, reason: collision with root package name */
    public C1059M f16423s;

    /* renamed from: t, reason: collision with root package name */
    public D f16424t;
    public E0 u;

    /* renamed from: v, reason: collision with root package name */
    public final F f16425v = androidx.compose.runtime.d.e(new m(2, this));

    /* renamed from: w, reason: collision with root package name */
    public C5365c f16426w = C5365c.f58659e;

    public f(u uVar, C1058L c1058l, C1059M c1059m, D d7) {
        this.f16421q = uVar;
        this.f16422r = c1058l;
        this.f16423s = c1059m;
        this.f16424t = d7;
    }

    @Override // t0.AbstractC4836q
    public final void C0() {
        this.f16421q.f12196b = this;
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        this.f16421q.f12196b = null;
    }

    @Override // W.e
    public final C5365c J(InterfaceC0716w interfaceC0716w) {
        if (!this.n) {
            return this.f16426w;
        }
        C5365c c5365c = (C5365c) this.f16424t.invoke(interfaceC0716w);
        this.f16426w = c5365c;
        return c5365c;
    }

    @Override // W.e
    public final long O(InterfaceC0716w interfaceC0716w) {
        return J(interfaceC0716w).c();
    }

    @Override // W.e
    public final S.c v() {
        return (S.c) this.f16425v.getValue();
    }
}
