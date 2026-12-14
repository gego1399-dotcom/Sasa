package de;

import ai.C1154a;
import g0.AbstractC3328c;
import ie.C3759b;
import ie.C3760c;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: de.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2950a extends AbstractC2955f {

    /* renamed from: d, reason: collision with root package name */
    public final p f42366d;

    /* renamed from: e, reason: collision with root package name */
    public final C1154a f42367e;

    /* renamed from: f, reason: collision with root package name */
    public final ie.g f42368f;

    public C2950a(p pVar, C1154a c1154a, ie.g gVar) {
        this.f42366d = pVar;
        this.f42367e = c1154a;
        this.f42368f = gVar;
    }

    @Override // de.AbstractC2955f
    public final AbstractC2955f a(ie.g gVar) {
        return new C2950a(this.f42366d, this.f42367e, gVar);
    }

    @Override // de.AbstractC2955f
    public final C3760c b(C3759b c3759b, ie.g gVar) {
        Yd.b bVar = new Yd.b(new Yd.f(this.f42366d, gVar.f47157a.r(c3759b.f47141d)), c3759b.f47139b);
        le.c cVar = c3759b.f47142e;
        return new C3760c(c3759b.f47138a, this, bVar, cVar != null ? cVar.f51393a : null);
    }

    @Override // de.AbstractC2955f
    public final void c(Yd.c error) {
        C1154a c1154a = this.f42367e;
        c1154a.getClass();
        Intrinsics.d(error, "error");
        int i10 = ai.p.f19980c;
        ai.p s6 = jc.g.s(error);
        ((Sh.h) c1154a.f5236c).error(s6.f19981a, s6.getMessage(), s6.f19982b);
    }

    @Override // de.AbstractC2955f
    public final void d(C3760c c3760c) {
        if (this.f42390a.get()) {
            return;
        }
        int i10 = c3760c.f47143a;
        String str = c3760c.f47146d;
        Yd.b bVar = c3760c.f47145c;
        int d7 = AbstractC3328c.d(i10);
        C1154a c1154a = this.f42367e;
        if (d7 == 0) {
            c1154a.getClass();
            c1154a.s("childRemoved", bVar, null);
            return;
        }
        if (d7 == 1) {
            c1154a.getClass();
            c1154a.s("childAdded", bVar, str);
        } else if (d7 == 2) {
            c1154a.getClass();
            c1154a.s("childMoved", bVar, str);
        } else {
            if (d7 != 3) {
                return;
            }
            c1154a.getClass();
            c1154a.s("childChanged", bVar, str);
        }
    }

    @Override // de.AbstractC2955f
    public final ie.g e() {
        return this.f42368f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2950a)) {
            return false;
        }
        C2950a c2950a = (C2950a) obj;
        return c2950a.f42367e.equals(this.f42367e) && c2950a.f42366d.equals(this.f42366d) && c2950a.f42368f.equals(this.f42368f);
    }

    @Override // de.AbstractC2955f
    public final boolean f(AbstractC2955f abstractC2955f) {
        return (abstractC2955f instanceof C2950a) && ((C2950a) abstractC2955f).f42367e.equals(this.f42367e);
    }

    @Override // de.AbstractC2955f
    public final boolean g(int i10) {
        return i10 != 5;
    }

    public final int hashCode() {
        return this.f42368f.hashCode() + ((this.f42366d.hashCode() + (this.f42367e.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ChildEventRegistration";
    }
}
