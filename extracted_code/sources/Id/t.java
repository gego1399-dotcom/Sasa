package Id;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final Class f7914a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f7915b;

    public t(Class cls, Class cls2) {
        this.f7914a = cls;
        this.f7915b = cls2;
    }

    public static t a(Class cls) {
        return new t(s.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        t tVar = (t) obj;
        if (this.f7915b.equals(tVar.f7915b)) {
            return this.f7914a.equals(tVar.f7914a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7914a.hashCode() + (this.f7915b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.f7915b;
        Class cls2 = this.f7914a;
        if (cls2 == s.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
