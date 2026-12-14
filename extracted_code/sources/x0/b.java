package x0;

import S0.AbstractC0880o;
import S0.AbstractC0882q;
import S0.InterfaceC0883s;
import S0.M;
import S0.o0;
import kk.C4053b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;
import o2.C4479d;
import q1.InterfaceC4633e;
import q1.s;
import q1.t;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class b extends AbstractC4836q implements o0, InterfaceC5178a, InterfaceC0883s {

    /* renamed from: o, reason: collision with root package name */
    public final c f57304o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f57305p;

    /* renamed from: q, reason: collision with root package name */
    public g f57306q;

    /* renamed from: r, reason: collision with root package name */
    public Function1 f57307r;

    public b(c cVar, Function1 function1) {
        this.f57304o = cVar;
        this.f57307r = function1;
        cVar.f57308a = this;
        new Uj.o0(24, this);
    }

    @Override // S0.o0
    public final void D() {
        K0();
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        g gVar = this.f57306q;
        if (gVar != null) {
            gVar.c();
        }
    }

    @Override // t0.AbstractC4836q
    public final void E0() {
        K0();
    }

    @Override // S0.InterfaceC0883s
    public final void I(M m) {
        boolean z5 = this.f57305p;
        c cVar = this.f57304o;
        if (!z5) {
            cVar.f57309b = null;
            AbstractC0882q.p(this, new C4053b(5, this, cVar));
            if (cVar.f57309b == null) {
                throw AbstractC4307q.j("DrawResult not defined, did you forget to call onDraw?");
            }
            this.f57305p = true;
        }
        C4479d c4479d = cVar.f57309b;
        Intrinsics.checkNotNull(c4479d);
        ((Function1) c4479d.f53358b).invoke(m);
    }

    public final void K0() {
        g gVar = this.f57306q;
        if (gVar != null) {
            gVar.c();
        }
        this.f57305p = false;
        this.f57304o.f57309b = null;
        AbstractC0882q.i(this);
    }

    @Override // S0.InterfaceC0883s
    public final void Z() {
        K0();
    }

    @Override // S0.InterfaceC0879n, S0.z0
    public final void b() {
        K0();
    }

    @Override // x0.InterfaceC5178a
    public final long d() {
        return s.k(AbstractC0880o.e(this, 128).f12599c);
    }

    @Override // x0.InterfaceC5178a
    public final InterfaceC4633e getDensity() {
        return AbstractC0880o.g(this).f20970x;
    }

    @Override // x0.InterfaceC5178a
    public final t getLayoutDirection() {
        return AbstractC0880o.g(this).f20971y;
    }

    @Override // S0.InterfaceC0879n
    public final void x() {
        K0();
    }
}
