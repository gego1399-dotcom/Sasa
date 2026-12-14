package Y6;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public Class f18679a;

    /* renamed from: b, reason: collision with root package name */
    public Class f18680b;

    /* renamed from: c, reason: collision with root package name */
    public Class f18681c;

    public k(Class cls, Class cls2, Class cls3) {
        this.f18679a = cls;
        this.f18680b = cls2;
        this.f18681c = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.f18679a.equals(kVar.f18679a) && this.f18680b.equals(kVar.f18680b) && m.b(this.f18681c, kVar.f18681c);
    }

    public final int hashCode() {
        int hashCode = (this.f18680b.hashCode() + (this.f18679a.hashCode() * 31)) * 31;
        Class cls = this.f18681c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f18679a + ", second=" + this.f18680b + '}';
    }
}
