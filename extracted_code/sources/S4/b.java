package S4;

/* loaded from: classes3.dex */
public final class b extends c {

    /* renamed from: a, reason: collision with root package name */
    public final int f14999a;

    public b(int i10) {
        this.f14999a = i10;
    }

    public final int a() {
        return this.f14999a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f14999a == ((b) obj).f14999a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f14999a);
    }

    public final String toString() {
        return j0.f.j(new StringBuilder("ConstraintsNotMet(reason="), this.f14999a, ')');
    }
}
