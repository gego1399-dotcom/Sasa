package o1;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final int f53351a;

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f53351a == ((r) obj).f53351a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f53351a);
    }

    public final String toString() {
        int i10 = this.f53351a;
        return i10 == 1 ? "Linearity.Linear" : i10 == 2 ? "Linearity.FontHinting" : i10 == 3 ? "Linearity.None" : "Invalid";
    }
}
