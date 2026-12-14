package h1;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final int f46060a;

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f46060a == ((p) obj).f46060a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f46060a);
    }

    public final String toString() {
        int i10 = this.f46060a;
        return i10 == 0 ? "None" : i10 == 1 ? "Weight" : i10 == 2 ? "Style" : i10 == 65535 ? "All" : "Invalid";
    }
}
