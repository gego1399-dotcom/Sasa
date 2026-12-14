package J0;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f8131a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f8131a == ((a) obj).f8131a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8131a);
    }

    public final String toString() {
        int i10 = this.f8131a;
        return i10 == 1 ? "Touch" : i10 == 2 ? "Keyboard" : "Error";
    }
}
