package a0;

import P.i0;
import P.y0;
import h0.H0;
import kotlin.jvm.internal.Intrinsics;
import z0.C5364b;

/* renamed from: a0.O, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1061O implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1067V f19461a;

    public C1061O(C1067V c1067v) {
        this.f19461a = c1067v;
    }

    @Override // P.i0
    public final void a() {
    }

    @Override // P.i0
    public final void b(long j10) {
        y0 d7;
        C1067V c1067v = this.f19461a;
        long a2 = AbstractC1050D.a(c1067v.m(true));
        P.Z z5 = c1067v.f19484d;
        if (z5 == null || (d7 = z5.d()) == null) {
            return;
        }
        long e10 = d7.e(a2);
        c1067v.n = e10;
        ((H0) c1067v.f19496r).setValue(new C5364b(e10));
        c1067v.f19494p = 0L;
        ((H0) c1067v.f19495q).setValue(P.N.f11676a);
        c1067v.u(false);
    }

    @Override // P.i0
    public final void c() {
        C1067V c1067v = this.f19461a;
        C1067V.d(c1067v, null);
        C1067V.c(c1067v, null);
    }

    @Override // P.i0
    public final void d(long j10) {
        y0 d7;
        I0.a aVar;
        C1067V c1067v = this.f19461a;
        c1067v.f19494p = C5364b.f(c1067v.f19494p, j10);
        P.Z z5 = c1067v.f19484d;
        if (z5 == null || (d7 = z5.d()) == null) {
            return;
        }
        ((H0) c1067v.f19496r).setValue(new C5364b(C5364b.f(c1067v.n, c1067v.f19494p)));
        i1.q qVar = c1067v.f19482b;
        C5364b k10 = c1067v.k();
        Intrinsics.checkNotNull(k10);
        int o3 = qVar.o(d7.b(k10.f58658a, true));
        long b7 = d1.D.b(o3, o3);
        if (d1.L.b(b7, c1067v.o().f46638b)) {
            return;
        }
        P.Z z6 = c1067v.f19484d;
        if ((z6 == null || ((Boolean) ((H0) z6.f11764q).getValue()).booleanValue()) && (aVar = c1067v.f19490j) != null) {
            aVar.a(9);
        }
        c1067v.f19483c.invoke(C1067V.g(c1067v.o().f46637a, b7));
        c1067v.f19499v = new d1.L(b7);
    }

    @Override // P.i0
    public final void onCancel() {
    }

    @Override // P.i0
    public final void onStop() {
        C1067V c1067v = this.f19461a;
        C1067V.d(c1067v, null);
        C1067V.c(c1067v, null);
    }
}
