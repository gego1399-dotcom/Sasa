package h1;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final int f46059a;

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f46059a == ((o) obj).f46059a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f46059a);
    }

    public final String toString() {
        int i10 = this.f46059a;
        return i10 == 0 ? "Normal" : i10 == 1 ? "Italic" : "Invalid";
    }
}
