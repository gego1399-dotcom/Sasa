package ge;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f45323a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f45324b;

    public e(Object obj, Object obj2) {
        this.f45323a = obj;
        this.f45324b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        Object obj2 = eVar.f45324b;
        Object obj3 = eVar.f45323a;
        Object obj4 = this.f45323a;
        if (obj4 == null ? obj3 != null : !obj4.equals(obj3)) {
            return false;
        }
        Object obj5 = this.f45324b;
        return obj5 == null ? obj2 == null : obj5.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f45323a;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f45324b;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "Pair(" + this.f45323a + "," + this.f45324b + ")";
    }
}
