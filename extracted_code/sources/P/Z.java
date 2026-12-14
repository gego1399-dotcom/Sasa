package P;

import A0.C0065i;
import A0.C0076u;
import Q0.InterfaceC0716w;
import T0.S0;
import d1.AbstractC2837h;
import d1.C2836g;
import h0.C3497m0;
import h0.H0;
import h0.InterfaceC3475b0;
import i1.C3640C;
import i1.C3652h;
import kotlin.jvm.functions.Function1;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class Z {

    /* renamed from: A, reason: collision with root package name */
    public final InterfaceC3475b0 f11748A;

    /* renamed from: B, reason: collision with root package name */
    public final InterfaceC3475b0 f11749B;

    /* renamed from: a, reason: collision with root package name */
    public h0 f11750a;

    /* renamed from: b, reason: collision with root package name */
    public final C3497m0 f11751b;

    /* renamed from: c, reason: collision with root package name */
    public final S0 f11752c;

    /* renamed from: d, reason: collision with root package name */
    public final C3652h f11753d;

    /* renamed from: e, reason: collision with root package name */
    public C3640C f11754e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC3475b0 f11755f;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC3475b0 f11756g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC0716w f11757h;

    /* renamed from: i, reason: collision with root package name */
    public final InterfaceC3475b0 f11758i;

    /* renamed from: j, reason: collision with root package name */
    public C2836g f11759j;

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC3475b0 f11760k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC3475b0 f11761l;
    public final InterfaceC3475b0 m;
    public final InterfaceC3475b0 n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC3475b0 f11762o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f11763p;

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC3475b0 f11764q;

    /* renamed from: r, reason: collision with root package name */
    public final C5066c f11765r;

    /* renamed from: s, reason: collision with root package name */
    public final InterfaceC3475b0 f11766s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC3475b0 f11767t;
    public Function1 u;

    /* renamed from: v, reason: collision with root package name */
    public final A f11768v;

    /* renamed from: w, reason: collision with root package name */
    public final A f11769w;

    /* renamed from: x, reason: collision with root package name */
    public final A f11770x;

    /* renamed from: y, reason: collision with root package name */
    public final C0065i f11771y;

    /* renamed from: z, reason: collision with root package name */
    public long f11772z;

    public Z(h0 h0Var, C3497m0 c3497m0, S0 s02) {
        this.f11750a = h0Var;
        this.f11751b = c3497m0;
        this.f11752c = s02;
        C3652h c3652h = new C3652h();
        C2836g c2836g = AbstractC2837h.f41676a;
        long j10 = d1.L.f41645b;
        i1.w wVar = new i1.w(c2836g, j10, (d1.L) null);
        c3652h.f46608a = wVar;
        c3652h.f46609b = new C2.r(c2836g, wVar.f46638b);
        this.f11753d = c3652h;
        Boolean bool = Boolean.FALSE;
        this.f11755f = androidx.compose.runtime.d.j(bool);
        this.f11756g = androidx.compose.runtime.d.j(new q1.i(0));
        this.f11758i = androidx.compose.runtime.d.j(null);
        this.f11760k = androidx.compose.runtime.d.j(O.f11680a);
        this.f11761l = androidx.compose.runtime.d.j(bool);
        this.m = androidx.compose.runtime.d.j(bool);
        this.n = androidx.compose.runtime.d.j(bool);
        this.f11762o = androidx.compose.runtime.d.j(bool);
        this.f11763p = true;
        this.f11764q = androidx.compose.runtime.d.j(Boolean.TRUE);
        this.f11765r = new C5066c(s02);
        this.f11766s = androidx.compose.runtime.d.j(bool);
        this.f11767t = androidx.compose.runtime.d.j(bool);
        this.u = new Mi.c(7);
        this.f11768v = new A(this, 1);
        this.f11769w = new A(this, 2);
        this.f11770x = new A(this, 3);
        this.f11771y = A0.M.g();
        this.f11772z = C0076u.f326h;
        this.f11748A = androidx.compose.runtime.d.j(new d1.L(j10));
        this.f11749B = androidx.compose.runtime.d.j(new d1.L(j10));
    }

    public final O a() {
        return (O) ((H0) this.f11760k).getValue();
    }

    public final boolean b() {
        return ((Boolean) ((H0) this.f11755f).getValue()).booleanValue();
    }

    public final InterfaceC0716w c() {
        InterfaceC0716w interfaceC0716w = this.f11757h;
        if (interfaceC0716w == null || !interfaceC0716w.f()) {
            return null;
        }
        return interfaceC0716w;
    }

    public final y0 d() {
        return (y0) ((H0) this.f11758i).getValue();
    }

    public final void e(long j10) {
        ((H0) this.f11749B).setValue(new d1.L(j10));
    }

    public final void f(long j10) {
        ((H0) this.f11748A).setValue(new d1.L(j10));
    }
}
