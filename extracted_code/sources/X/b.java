package X;

import D.C0239l;
import M0.C0596o;
import M0.J;
import M0.O;
import M0.p;
import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.C0864e;
import S0.G0;
import S0.z0;
import kotlin.jvm.functions.Function0;
import q1.InterfaceC4633e;
import y0.InterfaceC5287e;
import y0.r;
import y0.u;

/* loaded from: classes3.dex */
public final class b extends AbstractC0881p implements z0, InterfaceC5287e, r {

    /* renamed from: q, reason: collision with root package name */
    public Function0 f18147q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f18148r;

    /* renamed from: s, reason: collision with root package name */
    public final O f18149s;

    public b(Function0 function0) {
        this.f18147q = function0;
        C0239l c0239l = new C0239l(4, this);
        C0596o c0596o = J.f9948a;
        O o3 = new O(null, null, c0239l);
        K0(o3);
        this.f18149s = o3;
    }

    @Override // S0.z0
    public final long N() {
        S0.r rVar = androidx.compose.foundation.text.handwriting.a.f20802a;
        InterfaceC4633e interfaceC4633e = AbstractC0880o.g(this).f20970x;
        rVar.getClass();
        int i10 = G0.f14651b;
        return C0864e.d(interfaceC4633e.F(rVar.f14874a), interfaceC4633e.F(rVar.f14875b), interfaceC4633e.F(rVar.f14876c), interfaceC4633e.F(rVar.f14877d));
    }

    @Override // y0.InterfaceC5287e
    public final void U(u uVar) {
        this.f18148r = uVar.a();
    }

    @Override // S0.z0
    public final void X() {
        this.f18149s.X();
    }

    @Override // S0.z0
    public final void f(C0596o c0596o, p pVar, long j10) {
        this.f18149s.f(c0596o, pVar, j10);
    }
}
