package de;

import ie.C3759b;
import ie.C3760c;

/* loaded from: classes3.dex */
public final class J extends AbstractC2955f {

    /* renamed from: d, reason: collision with root package name */
    public final p f42354d;

    /* renamed from: e, reason: collision with root package name */
    public final Yd.o f42355e;

    /* renamed from: f, reason: collision with root package name */
    public final ie.g f42356f;

    public J(p pVar, Yd.o oVar, ie.g gVar) {
        this.f42354d = pVar;
        this.f42355e = oVar;
        this.f42356f = gVar;
    }

    @Override // de.AbstractC2955f
    public final AbstractC2955f a(ie.g gVar) {
        return new J(this.f42354d, this.f42355e, gVar);
    }

    @Override // de.AbstractC2955f
    public final C3760c b(C3759b c3759b, ie.g gVar) {
        return new C3760c(5, this, new Yd.b(new Yd.f(this.f42354d, gVar.f47157a), c3759b.f47139b), null);
    }

    @Override // de.AbstractC2955f
    public final void c(Yd.c cVar) {
        this.f42355e.j(cVar);
    }

    @Override // de.AbstractC2955f
    public final void d(C3760c c3760c) {
        if (this.f42390a.get()) {
            return;
        }
        this.f42355e.f(c3760c.f47145c);
    }

    @Override // de.AbstractC2955f
    public final ie.g e() {
        return this.f42356f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof J)) {
            return false;
        }
        J j10 = (J) obj;
        return j10.f42355e.equals(this.f42355e) && j10.f42354d.equals(this.f42354d) && j10.f42356f.equals(this.f42356f);
    }

    @Override // de.AbstractC2955f
    public final boolean f(AbstractC2955f abstractC2955f) {
        return (abstractC2955f instanceof J) && ((J) abstractC2955f).f42355e.equals(this.f42355e);
    }

    @Override // de.AbstractC2955f
    public final boolean g(int i10) {
        return i10 == 5;
    }

    public final int hashCode() {
        return this.f42356f.hashCode() + ((this.f42354d.hashCode() + (this.f42355e.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ValueEventRegistration";
    }
}
