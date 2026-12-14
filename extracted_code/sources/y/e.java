package Y;

import F.C0358t;
import P.A;
import P.Z;
import Rj.x;
import S0.AbstractC0881p;
import S0.D0;
import a0.C1067V;
import a1.AbstractC1110j;
import a1.C1101a;
import a1.C1111k;
import a1.InterfaceC1098A;
import a1.v;
import a1.z;
import d1.C2836g;
import d1.D;
import d1.L;
import i1.C3640C;
import i1.C3641D;
import i1.C3645a;
import i1.C3648d;
import i1.q;
import i1.w;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* loaded from: classes3.dex */
public final class e extends AbstractC0881p implements D0 {

    /* renamed from: q, reason: collision with root package name */
    public C3641D f18521q;

    /* renamed from: r, reason: collision with root package name */
    public w f18522r;

    /* renamed from: s, reason: collision with root package name */
    public Z f18523s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f18524t;
    public q u;

    /* renamed from: v, reason: collision with root package name */
    public C1067V f18525v;

    /* renamed from: w, reason: collision with root package name */
    public i1.k f18526w;

    /* renamed from: x, reason: collision with root package name */
    public y0.q f18527x;

    public static void N0(Z z5, String str, boolean z6) {
        if (z6) {
            C3640C c3640c = z5.f11754e;
            A a2 = z5.f11768v;
            if (c3640c == null) {
                int length = str.length();
                a2.invoke(new w(4, D.b(length, length), str));
            } else {
                w a10 = z5.f11753d.a(CollectionsKt.listOf(new C3648d(), new C3645a(str, 1)));
                c3640c.a(null, a10);
                a2.invoke(a10);
            }
        }
    }

    @Override // S0.D0
    public final void o(InterfaceC1098A interfaceC1098A) {
        C2836g c2836g = this.f18522r.f46637a;
        x[] xVarArr = a1.x.f19737a;
        z zVar = v.f19700D;
        x[] xVarArr2 = a1.x.f19737a;
        x xVar = xVarArr2[17];
        zVar.a(interfaceC1098A, c2836g);
        C2836g c2836g2 = this.f18521q.f46575a;
        z zVar2 = v.f19701E;
        x xVar2 = xVarArr2[18];
        zVar2.a(interfaceC1098A, c2836g2);
        long j10 = this.f18522r.f46638b;
        z zVar3 = v.f19702F;
        x xVar3 = xVarArr2[19];
        zVar3.a(interfaceC1098A, new L(j10));
        z zVar4 = v.f19727r;
        int i10 = 9;
        x xVar4 = xVarArr2[9];
        zVar4.a(interfaceC1098A, u0.j.f55297a);
        d dVar = new d(this, 0);
        z zVar5 = AbstractC1110j.f19638g;
        C1101a c1101a = new C1101a(null, dVar);
        C1111k c1111k = (C1111k) interfaceC1098A;
        c1111k.s(zVar5, c1101a);
        if (!this.f18524t) {
            c1111k.s(v.f19720i, Unit.INSTANCE);
        }
        boolean z5 = this.f18524t;
        z zVar6 = v.f19709M;
        x xVar5 = xVarArr2[25];
        zVar6.a(interfaceC1098A, Boolean.valueOf(z5));
        a1.x.a(interfaceC1098A, new d(this, 1));
        if (z5) {
            c1111k.s(AbstractC1110j.f19641j, new C1101a(null, new d(this, 2)));
            c1111k.s(AbstractC1110j.n, new C1101a(null, new d(this, interfaceC1098A)));
        }
        c1111k.s(AbstractC1110j.f19640i, new C1101a(null, new C0358t(i10, this)));
        int i11 = this.f18526w.f46616e;
        c cVar = new c(this, 6);
        c1111k.s(v.f19703G, new i1.j(i11));
        c1111k.s(AbstractC1110j.f19644o, new C1101a(null, cVar));
        c1111k.s(AbstractC1110j.f19633b, new C1101a(null, new c(this, 7)));
        c1111k.s(AbstractC1110j.f19634c, new C1101a(null, new c(this, 1)));
        if (!L.c(this.f18522r.f46638b)) {
            c1111k.s(AbstractC1110j.f19645p, new C1101a(null, new c(this, 2)));
            if (this.f18524t) {
                c1111k.s(AbstractC1110j.f19646q, new C1101a(null, new c(this, 3)));
            }
        }
        if (this.f18524t) {
            c1111k.s(AbstractC1110j.f19647r, new C1101a(null, new c(this, 5)));
        }
    }

    @Override // S0.D0
    public final boolean u0() {
        return true;
    }
}
