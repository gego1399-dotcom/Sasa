package A;

/* renamed from: A.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0033b {

    /* renamed from: a, reason: collision with root package name */
    public final float f97a;

    /* renamed from: b, reason: collision with root package name */
    public final float f98b;

    public C0033b(float f6, float f10) {
        this.f97a = f6;
        this.f98b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0033b)) {
            return false;
        }
        C0033b c0033b = (C0033b) obj;
        return Float.compare(this.f97a, c0033b.f97a) == 0 && Float.compare(this.f98b, c0033b.f98b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f98b) + (Float.hashCode(this.f97a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FlingResult(distanceCoefficient=");
        sb2.append(this.f97a);
        sb2.append(", velocityCoefficient=");
        return AbstractC0032a.g(sb2, this.f98b, ')');
    }
}
