package le;

import de.C2957h;

/* loaded from: classes3.dex */
public final class s extends k {

    /* renamed from: a, reason: collision with root package name */
    public final C2957h f51418a;

    public s(C2957h c2957h) {
        if (c2957h.size() == 1 && c2957h.x().equals(c.f51391d)) {
            throw new IllegalArgumentException("Can't create PathIndex with '.priority' as key. Please use PriorityIndex instead!");
        }
        this.f51418a = c2957h;
    }

    @Override // le.k
    public final String a() {
        return this.f51418a.B();
    }

    @Override // le.k
    public final boolean b(r rVar) {
        return !rVar.p0(this.f51418a).isEmpty();
    }

    @Override // le.k
    public final p c(c cVar, r rVar) {
        return new p(cVar, j.f51404e.o(this.f51418a, rVar));
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        p pVar = (p) obj;
        p pVar2 = (p) obj2;
        r rVar = pVar.f51416b;
        C2957h c2957h = this.f51418a;
        int compareTo = rVar.p0(c2957h).compareTo(pVar2.f51416b.p0(c2957h));
        return compareTo == 0 ? pVar.f51415a.compareTo(pVar2.f51415a) : compareTo;
    }

    @Override // le.k
    public final p d() {
        return new p(c.f51390c, j.f51404e.o(this.f51418a, r.f51417G0));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && s.class == obj.getClass() && this.f51418a.equals(((s) obj).f51418a);
    }

    public final int hashCode() {
        return this.f51418a.hashCode();
    }
}
