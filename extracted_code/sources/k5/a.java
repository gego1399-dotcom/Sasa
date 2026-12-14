package k5;

/* loaded from: classes3.dex */
public final class a extends Zl.b {

    /* renamed from: a, reason: collision with root package name */
    public final int f50527a;

    public a(int i10) {
        this.f50527a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException("px must be > 0.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f50527a == ((a) obj).f50527a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f50527a;
    }

    public final String toString() {
        return String.valueOf(this.f50527a);
    }
}
