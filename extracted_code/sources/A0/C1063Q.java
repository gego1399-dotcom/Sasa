package a0;

import P.i0;
import P.y0;
import h0.H0;
import h0.InterfaceC3475b0;
import z0.C5364b;

/* renamed from: a0.Q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1063Q implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19465a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f19466b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1067V f19467c;

    public C1063Q(C1067V c1067v) {
        this.f19465a = 1;
        this.f19467c = c1067v;
        this.f19466b = true;
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void h(long j10) {
    }

    private final void i() {
    }

    @Override // P.i0
    public final void a() {
        y0 d7;
        switch (this.f19465a) {
            case 0:
                boolean z5 = this.f19466b;
                P.N n = z5 ? P.N.f11677b : P.N.f11678c;
                C1067V c1067v = this.f19467c;
                ((H0) c1067v.f19495q).setValue(n);
                long a2 = AbstractC1050D.a(c1067v.m(z5));
                P.Z z6 = c1067v.f19484d;
                if (z6 != null && (d7 = z6.d()) != null) {
                    long e10 = d7.e(a2);
                    c1067v.n = e10;
                    ((H0) c1067v.f19496r).setValue(new C5364b(e10));
                    c1067v.f19494p = 0L;
                    c1067v.f19497s = -1;
                    P.Z z10 = c1067v.f19484d;
                    if (z10 != null) {
                        ((H0) z10.f11764q).setValue(Boolean.TRUE);
                    }
                    c1067v.u(false);
                    break;
                }
                break;
        }
    }

    @Override // P.i0
    public final void b(long j10) {
        C1067V c1067v;
        long j11;
        y0 d7;
        y0 d8;
        switch (this.f19465a) {
            case 0:
                break;
            default:
                C1067V c1067v2 = this.f19467c;
                InterfaceC3475b0 interfaceC3475b0 = c1067v2.f19495q;
                if (c1067v2.l() && ((P.N) ((H0) interfaceC3475b0).getValue()) == null) {
                    ((H0) interfaceC3475b0).setValue(P.N.f11678c);
                    c1067v2.f19497s = -1;
                    this.f19466b = true;
                    c1067v2.p();
                    P.Z z5 = c1067v2.f19484d;
                    if (z5 == null || (d8 = z5.d()) == null || !d8.c(j10)) {
                        c1067v = c1067v2;
                        j11 = j10;
                        P.Z z6 = c1067v.f19484d;
                        if (z6 != null && (d7 = z6.d()) != null) {
                            int o3 = c1067v.f19482b.o(d7.b(j11, true));
                            i1.w g8 = C1067V.g(c1067v.o().f46637a, d1.D.b(o3, o3));
                            c1067v.j(false);
                            I0.a aVar = c1067v.f19490j;
                            if (aVar != null) {
                                aVar.a(9);
                            }
                            c1067v.f19483c.invoke(g8);
                            c1067v.f19499v = new d1.L(g8.f46638b);
                        }
                        this.f19466b = false;
                    } else if (c1067v2.o().f46637a.f41673b.length() != 0) {
                        c1067v2.j(false);
                        long e10 = C1067V.e(c1067v2, i1.w.a(c1067v2.o(), null, d1.L.f41645b, 5), j10, true, false, C1094w.f19595e, true);
                        c1067v = c1067v2;
                        j11 = j10;
                        c1067v.f19493o = new d1.L(e10);
                    }
                    c1067v.r(P.O.f11680a);
                    c1067v.n = j11;
                    ((H0) c1067v.f19496r).setValue(new C5364b(j11));
                    c1067v.f19494p = 0L;
                    break;
                }
                break;
        }
    }

    @Override // P.i0
    public final void c() {
        switch (this.f19465a) {
            case 0:
                C1067V c1067v = this.f19467c;
                C1067V.d(c1067v, null);
                C1067V.c(c1067v, null);
                c1067v.u(true);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00d7  */
    @Override // P.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(long r13) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.C1063Q.d(long):void");
    }

    public void g() {
        C1067V c1067v = this.f19467c;
        ((H0) c1067v.f19495q).setValue(null);
        ((H0) c1067v.f19496r).setValue(null);
        c1067v.u(true);
        boolean c2 = d1.L.c(c1067v.o().f46638b);
        c1067v.r(c2 ? P.O.f11682c : P.O.f11681b);
        P.Z z5 = c1067v.f19484d;
        if (z5 != null) {
            ((H0) z5.m).setValue(Boolean.valueOf(!c2 && Zl.b.A(c1067v, true)));
        }
        P.Z z6 = c1067v.f19484d;
        if (z6 != null) {
            ((H0) z6.n).setValue(Boolean.valueOf(!c2 && Zl.b.A(c1067v, false)));
        }
        P.Z z10 = c1067v.f19484d;
        if (z10 != null) {
            ((H0) z10.f11762o).setValue(Boolean.valueOf(c2 && Zl.b.A(c1067v, true)));
        }
        if (this.f19466b) {
            C1067V.a(c1067v, c1067v.f19493o);
        }
        c1067v.f19493o = null;
    }

    @Override // P.i0
    public final void onCancel() {
        switch (this.f19465a) {
            case 0:
                break;
            default:
                g();
                break;
        }
    }

    @Override // P.i0
    public final void onStop() {
        switch (this.f19465a) {
            case 0:
                C1067V c1067v = this.f19467c;
                C1067V.d(c1067v, null);
                C1067V.c(c1067v, null);
                c1067v.u(true);
                break;
            default:
                g();
                break;
        }
    }

    public C1063Q(C1067V c1067v, boolean z5) {
        this.f19465a = 0;
        this.f19467c = c1067v;
        this.f19466b = z5;
    }
}
