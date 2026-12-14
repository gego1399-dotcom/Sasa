package I6;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final String f7540a;

    public j(String str) {
        this.f7540a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f7540a.equals(((j) obj).f7540a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7540a.hashCode();
    }

    public final String toString() {
        return A.B.q(new StringBuilder("StringHeaderFactory{value='"), this.f7540a, "'}");
    }
}
