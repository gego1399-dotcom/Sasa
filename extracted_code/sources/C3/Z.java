package c3;

import F2.InterfaceC0374g;
import F2.InterfaceC0375h;
import android.net.Uri;
import android.os.Looper;
import z2.C5395v;
import z2.C5398y;

/* loaded from: classes.dex */
public final class Z extends AbstractC1557a {

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC0374g f23370h;

    /* renamed from: i, reason: collision with root package name */
    public final B5.K f23371i;

    /* renamed from: j, reason: collision with root package name */
    public final O2.i f23372j;

    /* renamed from: k, reason: collision with root package name */
    public final x5.f f23373k;

    /* renamed from: l, reason: collision with root package name */
    public final int f23374l;
    public final androidx.media3.common.b m;
    public boolean n = true;

    /* renamed from: o, reason: collision with root package name */
    public long f23375o = -9223372036854775807L;

    /* renamed from: p, reason: collision with root package name */
    public boolean f23376p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f23377q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f23378r;

    /* renamed from: s, reason: collision with root package name */
    public F2.F f23379s;

    /* renamed from: t, reason: collision with root package name */
    public C5398y f23380t;
    public V2.i u;

    public Z(C5398y c5398y, InterfaceC0374g interfaceC0374g, B5.K k10, O2.i iVar, x5.f fVar, int i10, androidx.media3.common.b bVar) {
        this.f23380t = c5398y;
        this.f23370h = interfaceC0374g;
        this.f23371i = k10;
        this.f23372j = iVar;
        this.f23373k = fVar;
        this.f23374l = i10;
        this.m = bVar;
    }

    @Override // c3.AbstractC1557a
    public final InterfaceC1548A b(C1550C c1550c, g3.b bVar, long j10) {
        InterfaceC0375h a2 = this.f23370h.a();
        F2.F f6 = this.f23379s;
        if (f6 != null) {
            a2.o(f6);
        }
        C5395v c5395v = i().f58972b;
        c5395v.getClass();
        Uri uri = c5395v.f58964a;
        this.f23387g.getClass();
        return new W(uri, a2, new Bd.o((k3.q) this.f23371i.f1509b), this.f23372j, new O2.e(this.f23384d.f11048c, 0, c1550c), this.f23373k, a(c1550c), this, bVar, c5395v.f58967d, this.f23374l, this.m, C2.P.Q(c5395v.f58969f), null);
    }

    @Override // c3.AbstractC1557a
    public final synchronized C5398y i() {
        return this.f23380t;
    }

    @Override // c3.AbstractC1557a
    public final void k() {
    }

    @Override // c3.AbstractC1557a
    public final void m(F2.F f6) {
        this.f23379s = f6;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        J2.i iVar = this.f23387g;
        iVar.getClass();
        O2.i iVar2 = this.f23372j;
        iVar2.b(myLooper, iVar);
        iVar2.a();
        x();
    }

    @Override // c3.AbstractC1557a
    public final void q(InterfaceC1548A interfaceC1548A) {
        W w6 = (W) interfaceC1548A;
        if (w6.f23363y) {
            for (d0 d0Var : w6.f23360v) {
                d0Var.k();
                Fi.N n = d0Var.f23422h;
                if (n != null) {
                    n.y(d0Var.f23419e);
                    d0Var.f23422h = null;
                    d0Var.f23421g = null;
                }
            }
        }
        w6.m.e(w6);
        w6.f23357r.removeCallbacksAndMessages(null);
        w6.f23358s = null;
        w6.f23341Q = true;
    }

    @Override // c3.AbstractC1557a
    public final void s() {
        this.f23372j.release();
    }

    @Override // c3.AbstractC1557a
    public final synchronized void w(C5398y c5398y) {
        this.f23380t = c5398y;
    }

    public final void x() {
        z2.Q i0Var = new i0(this.f23375o, this.f23376p, this.f23377q, i());
        if (this.n) {
            i0Var = new X(i0Var);
        }
        n(i0Var);
    }

    public final void y(long j10, k3.y yVar, boolean z5) {
        if (this.f23378r && yVar.b()) {
            return;
        }
        this.f23378r = !yVar.b();
        if (j10 == -9223372036854775807L) {
            j10 = this.f23375o;
        }
        boolean e10 = yVar.e();
        if (!this.n && this.f23375o == j10 && this.f23376p == e10 && this.f23377q == z5) {
            return;
        }
        this.f23375o = j10;
        this.f23376p = e10;
        this.f23377q = z5;
        this.n = false;
        x();
        V2.i iVar = this.u;
        if (iVar != null) {
            iVar.b(yVar);
        }
    }
}
