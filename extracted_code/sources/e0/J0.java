package e0;

/* loaded from: classes3.dex */
public final class J0 {

    /* renamed from: a, reason: collision with root package name */
    public final u1.w f43254a = u1.w.f55376a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f43255b = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof J0) {
            return this.f43254a == ((J0) obj).f43254a;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f43255b) + (this.f43254a.hashCode() * 31);
    }
}
