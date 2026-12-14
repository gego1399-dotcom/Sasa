package le;

/* loaded from: classes3.dex */
public final class t extends k {

    /* renamed from: a, reason: collision with root package name */
    public static final t f51419a = new t();

    @Override // le.k
    public final String a() {
        throw new IllegalArgumentException("Can't get query definition on priority index!");
    }

    @Override // le.k
    public final boolean b(r rVar) {
        return !rVar.j0().isEmpty();
    }

    @Override // le.k
    public final p c(c cVar, r rVar) {
        return new p(cVar, new v("[PRIORITY-POST]", rVar));
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        p pVar = (p) obj;
        p pVar2 = (p) obj2;
        r j02 = pVar.f51416b.j0();
        r j03 = pVar2.f51416b.j0();
        c cVar = pVar.f51415a;
        c cVar2 = pVar2.f51415a;
        int compareTo = j02.compareTo(j03);
        return compareTo != 0 ? compareTo : cVar.compareTo(cVar2);
    }

    @Override // le.k
    public final p d() {
        return c(c.f51390c, r.f51417G0);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        return obj instanceof t;
    }

    public final int hashCode() {
        return 3155577;
    }

    public final String toString() {
        return "PriorityIndex";
    }
}
