package le;

/* loaded from: classes3.dex */
public final class w extends k {

    /* renamed from: a, reason: collision with root package name */
    public static final w f51424a = new w();

    @Override // le.k
    public final String a() {
        return ".value";
    }

    @Override // le.k
    public final boolean b(r rVar) {
        return true;
    }

    @Override // le.k
    public final p c(c cVar, r rVar) {
        return new p(cVar, rVar);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        p pVar = (p) obj;
        p pVar2 = (p) obj2;
        int compareTo = pVar.f51416b.compareTo(pVar2.f51416b);
        return compareTo == 0 ? pVar.f51415a.compareTo(pVar2.f51415a) : compareTo;
    }

    @Override // le.k
    public final p d() {
        return new p(c.f51390c, r.f51417G0);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        return obj instanceof w;
    }

    public final int hashCode() {
        return 4;
    }

    public final String toString() {
        return "ValueIndex";
    }
}
