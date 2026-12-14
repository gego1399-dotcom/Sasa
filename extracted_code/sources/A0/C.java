package A0;

/* loaded from: classes3.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public final int f226a;

    public final boolean equals(Object obj) {
        if (obj instanceof C) {
            return this.f226a == ((C) obj).f226a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f226a);
    }

    public final String toString() {
        int i10 = this.f226a;
        return i10 == 0 ? "Argb8888" : i10 == 1 ? "Alpha8" : i10 == 2 ? "Rgb565" : i10 == 3 ? "F16" : i10 == 4 ? "Gpu" : "Unknown";
    }
}
