package le;

import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final class i extends n {

    /* renamed from: c, reason: collision with root package name */
    public final Double f51403c;

    public i(Double d7, r rVar) {
        super(rVar);
        this.f51403c = d7;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f51403c.equals(iVar.f51403c) && this.f51410a.equals(iVar.f51410a);
    }

    @Override // le.n
    public final int f(n nVar) {
        return this.f51403c.compareTo(((i) nVar).f51403c);
    }

    @Override // le.r
    public final Object getValue() {
        return this.f51403c;
    }

    public final int hashCode() {
        return this.f51410a.hashCode() + this.f51403c.hashCode();
    }

    @Override // le.n
    public final int n() {
        return 3;
    }

    @Override // le.r
    public final String q(int i10) {
        StringBuilder m = j0.f.m(j0.f.h(r(i10), "number:"));
        m.append(ge.k.a(this.f51403c.doubleValue()));
        return m.toString();
    }

    @Override // le.r
    public final r z0(r rVar) {
        ge.k.c(AbstractC5192a.H(rVar));
        return new i(this.f51403c, rVar);
    }
}
