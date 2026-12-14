package O4;

/* loaded from: classes3.dex */
public final class t extends w {

    /* renamed from: a, reason: collision with root package name */
    public final C0641h f11157a = C0641h.f11128b;

    public final C0641h a() {
        return this.f11157a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        return this.f11157a.equals(((t) obj).f11157a);
    }

    public final int hashCode() {
        return this.f11157a.hashCode() + (t.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.f11157a + '}';
    }
}
