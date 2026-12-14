package le;

/* loaded from: classes3.dex */
public final class m extends k {

    /* renamed from: a, reason: collision with root package name */
    public static final m f51409a = new m();

    @Override // le.k
    public final String a() {
        return ".key";
    }

    @Override // le.k
    public final boolean b(r rVar) {
        return true;
    }

    @Override // le.k
    public final p c(c cVar, r rVar) {
        ge.k.c(rVar instanceof v);
        return new p(c.b((String) rVar.getValue()), j.f51404e);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ((p) obj).f51415a.compareTo(((p) obj2).f51415a);
    }

    @Override // le.k
    public final p d() {
        return p.f51414d;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        return obj instanceof m;
    }

    public final int hashCode() {
        return 37;
    }

    public final String toString() {
        return "KeyIndex";
    }
}
