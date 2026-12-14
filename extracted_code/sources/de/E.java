package de;

import ie.C3759b;
import ie.C3760c;

/* loaded from: classes3.dex */
public final class E extends AbstractC2955f {

    /* renamed from: d, reason: collision with root package name */
    public final ie.g f42339d;

    public E(ie.g gVar) {
        this.f42339d = gVar;
    }

    @Override // de.AbstractC2955f
    public final AbstractC2955f a(ie.g gVar) {
        return new E(gVar);
    }

    @Override // de.AbstractC2955f
    public final C3760c b(C3759b c3759b, ie.g gVar) {
        return null;
    }

    @Override // de.AbstractC2955f
    public final void c(Yd.c cVar) {
    }

    @Override // de.AbstractC2955f
    public final void d(C3760c c3760c) {
    }

    @Override // de.AbstractC2955f
    public final ie.g e() {
        return this.f42339d;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof E) && ((E) obj).f42339d.equals(this.f42339d);
    }

    @Override // de.AbstractC2955f
    public final boolean f(AbstractC2955f abstractC2955f) {
        return abstractC2955f instanceof E;
    }

    @Override // de.AbstractC2955f
    public final boolean g(int i10) {
        return false;
    }

    public final int hashCode() {
        return this.f42339d.hashCode();
    }
}
