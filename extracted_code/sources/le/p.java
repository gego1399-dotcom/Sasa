package le;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    public static final p f51413c = new p(c.f51389b, j.f51404e);

    /* renamed from: d, reason: collision with root package name */
    public static final p f51414d = new p(c.f51390c, r.f51417G0);

    /* renamed from: a, reason: collision with root package name */
    public final c f51415a;

    /* renamed from: b, reason: collision with root package name */
    public final r f51416b;

    public p(c cVar, r rVar) {
        this.f51415a = cVar;
        this.f51416b = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        return this.f51415a.equals(pVar.f51415a) && this.f51416b.equals(pVar.f51416b);
    }

    public final int hashCode() {
        return this.f51416b.hashCode() + (this.f51415a.f51393a.hashCode() * 31);
    }

    public final String toString() {
        return "NamedNode{name=" + this.f51415a + ", node=" + this.f51416b + '}';
    }
}
