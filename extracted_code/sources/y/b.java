package Y;

import B.C0124a;
import B.C0134f;
import D.C0229b;
import F.C0326c0;
import M0.G;
import P.A;
import S0.AbstractC0882q;
import T0.AbstractC0931u0;
import T0.C0933v0;
import T0.S0;
import android.graphics.Rect;
import android.view.View;
import d1.J;
import d1.L;
import dl.E0;
import dl.H;
import fl.EnumC3320a;
import gl.C3438Z;
import gl.InterfaceC3431S;
import gl.a0;
import i1.q;
import i1.r;
import i1.w;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class b implements r {

    /* renamed from: a, reason: collision with root package name */
    public j f18513a;

    /* renamed from: b, reason: collision with root package name */
    public E0 f18514b;

    /* renamed from: c, reason: collision with root package name */
    public n f18515c;

    /* renamed from: d, reason: collision with root package name */
    public C3438Z f18516d;

    @Override // i1.r
    public final void a(w wVar, q qVar, J j10, G g8, C5365c c5365c, C5365c c5365c2) {
        n nVar = this.f18515c;
        if (nVar != null) {
            k kVar = nVar.m;
            synchronized (kVar.f18548i) {
                try {
                    kVar.f18549j = wVar;
                    kVar.f18551l = qVar;
                    kVar.f18550k = j10;
                    kVar.m = c5365c;
                    kVar.n = c5365c2;
                    if (!kVar.f18541b) {
                        if (kVar.f18540a) {
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                    kVar.o();
                    Unit unit2 = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // i1.r
    public final void b() {
        j(null);
    }

    @Override // i1.r
    public final void c(w wVar, w wVar2) {
        n nVar = this.f18515c;
        if (nVar != null) {
            boolean z5 = (L.b(nVar.f18564h.f46638b, wVar2.f46638b) && Intrinsics.areEqual(nVar.f18564h.f46639c, wVar2.f46639c)) ? false : true;
            nVar.f18564h = wVar2;
            int size = nVar.f18566j.size();
            for (int i10 = 0; i10 < size; i10++) {
                o oVar = (o) ((WeakReference) nVar.f18566j.get(i10)).get();
                if (oVar != null) {
                    oVar.f18575g = wVar2;
                }
            }
            k kVar = nVar.m;
            synchronized (kVar.f18548i) {
                kVar.f18549j = null;
                kVar.f18551l = null;
                kVar.f18550k = null;
                kVar.m = null;
                kVar.n = null;
                Unit unit = Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(wVar, wVar2)) {
                if (z5) {
                    i iVar = nVar.f18558b;
                    int f6 = L.f(wVar2.f46638b);
                    int e10 = L.e(wVar2.f46638b);
                    L l10 = nVar.f18564h.f46639c;
                    int f10 = l10 != null ? L.f(l10.f41647a) : -1;
                    L l11 = nVar.f18564h.f46639c;
                    iVar.J0().updateSelection((View) iVar.f18534a, f6, e10, f10, l11 != null ? L.e(l11.f41647a) : -1);
                    return;
                }
                return;
            }
            if (wVar != null && (!Intrinsics.areEqual(wVar.f46637a.f41673b, wVar2.f46637a.f41673b) || (L.b(wVar.f46638b, wVar2.f46638b) && !Intrinsics.areEqual(wVar.f46639c, wVar2.f46639c)))) {
                i iVar2 = nVar.f18558b;
                iVar2.J0().restartInput((View) iVar2.f18534a);
                return;
            }
            int size2 = nVar.f18566j.size();
            for (int i11 = 0; i11 < size2; i11++) {
                o oVar2 = (o) ((WeakReference) nVar.f18566j.get(i11)).get();
                if (oVar2 != null) {
                    w wVar3 = nVar.f18564h;
                    i iVar3 = nVar.f18558b;
                    if (oVar2.f18579k) {
                        oVar2.f18575g = wVar3;
                        if (oVar2.f18577i) {
                            iVar3.J0().updateExtractedText((View) iVar3.f18534a, oVar2.f18576h, Mj.a.n(wVar3));
                        }
                        L l12 = wVar3.f46639c;
                        long j10 = wVar3.f46638b;
                        int f11 = l12 != null ? L.f(l12.f41647a) : -1;
                        L l13 = wVar3.f46639c;
                        iVar3.J0().updateSelection((View) iVar3.f18534a, L.f(j10), L.e(j10), f11, l13 != null ? L.e(l13.f41647a) : -1);
                    }
                }
            }
        }
    }

    @Override // i1.r
    public final void d() {
        E0 e02 = this.f18514b;
        if (e02 != null) {
            e02.b(null);
        }
        this.f18514b = null;
        InterfaceC3431S i10 = i();
        if (i10 != null) {
            C3438Z c3438z = (C3438Z) i10;
            synchronized (c3438z) {
                c3438z.s(c3438z.n() + c3438z.f45582k, c3438z.f45581j, c3438z.n() + c3438z.f45582k, c3438z.n() + c3438z.f45582k + c3438z.f45583l);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // i1.r
    public final void e() {
        S0 s02;
        j jVar = this.f18513a;
        if (jVar == null || (s02 = (S0) AbstractC0882q.e(jVar, AbstractC0931u0.f15475p)) == null) {
            return;
        }
        ((C0933v0) s02).a();
    }

    @Override // i1.r
    public final void f(w wVar, i1.k kVar, C0124a c0124a, A a2) {
        j(new C0326c0(wVar, this, kVar, c0124a, a2, 2));
    }

    @Override // i1.r
    public final void g() {
        S0 s02;
        j jVar = this.f18513a;
        if (jVar == null || (s02 = (S0) AbstractC0882q.e(jVar, AbstractC0931u0.f15475p)) == null) {
            return;
        }
        ((C0933v0) s02).b();
    }

    @Override // i1.r
    public final void h(C5365c c5365c) {
        Rect rect;
        n nVar = this.f18515c;
        if (nVar != null) {
            nVar.f18568l = new Rect(Mj.a.R(c5365c.f58660a), Mj.a.R(c5365c.f58661b), Mj.a.R(c5365c.f58662c), Mj.a.R(c5365c.f58663d));
            if (!nVar.f18566j.isEmpty() || (rect = nVar.f18568l) == null) {
                return;
            }
            nVar.f18557a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    public final InterfaceC3431S i() {
        C3438Z c3438z = this.f18516d;
        if (c3438z != null) {
            return c3438z;
        }
        if (!X.c.f18150a) {
            return null;
        }
        C3438Z b7 = a0.b(1, 0, EnumC3320a.f44791c, 2);
        this.f18516d = b7;
        return b7;
    }

    public final void j(C0326c0 c0326c0) {
        j jVar = this.f18513a;
        if (jVar == null) {
            return;
        }
        this.f18514b = jVar.n ? dl.J.x(jVar.y0(), null, H.f42935d, new C0229b(jVar, new C0134f(c0326c0, this, jVar, r4, 7), r4, 23), 1) : null;
    }

    public final void k(j jVar) {
        if (this.f18513a != jVar) {
            H.b.c("Expected textInputModifierNode to be " + jVar + " but was " + this.f18513a);
        }
        this.f18513a = null;
    }
}
