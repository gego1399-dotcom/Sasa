package M0;

/* loaded from: classes3.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public final int f9944a;

    public final boolean equals(Object obj) {
        if (obj instanceof F) {
            return this.f9944a == ((F) obj).f9944a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9944a);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.f9944a + ')';
    }
}
