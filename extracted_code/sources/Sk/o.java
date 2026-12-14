package sk;

import gk.AbstractC3410e;
import h1.AbstractC3533l;

/* loaded from: classes4.dex */
public final class o implements Ok.k {

    /* renamed from: a, reason: collision with root package name */
    public final fk.c f54936a;

    public o(fk.c cVar, int i10) {
        AbstractC3533l.p(i10, "abiStability");
        this.f54936a = cVar;
    }

    @Override // Ok.k
    public final String f() {
        return "Class '" + AbstractC3410e.a(this.f54936a.f44780a).b().b() + '\'';
    }

    public final String toString() {
        return o.class.getSimpleName() + ": " + this.f54936a;
    }
}
