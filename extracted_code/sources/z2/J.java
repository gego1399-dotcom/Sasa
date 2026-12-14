package z2;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public final C5386l f58773a;

    public J(C5386l c5386l) {
        this.f58773a = c5386l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof J) {
            return this.f58773a.equals(((J) obj).f58773a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f58773a.f58900a.hashCode();
    }
}
