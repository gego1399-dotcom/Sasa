package Ba;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public n f1837a;

    /* renamed from: b, reason: collision with root package name */
    public o f1838b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f1837a == fVar.f1837a && this.f1838b == fVar.f1838b;
    }

    public final int hashCode() {
        int hashCode = this.f1837a.hashCode() * 31;
        o oVar = this.f1838b;
        return hashCode + (oVar == null ? 0 : oVar.hashCode());
    }

    public final String toString() {
        return "SectionFieldMapping(section=" + this.f1837a + ", field=" + this.f1838b + ')';
    }
}
