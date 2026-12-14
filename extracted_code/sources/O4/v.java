package O4;

/* loaded from: classes.dex */
public final class v extends w {

    /* renamed from: a, reason: collision with root package name */
    public final C0641h f11158a = C0641h.f11128b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v.class != obj.getClass()) {
            return false;
        }
        return this.f11158a.equals(((v) obj).f11158a);
    }

    public final int hashCode() {
        return this.f11158a.hashCode() + (v.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.f11158a + '}';
    }
}
