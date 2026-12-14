package A;

/* loaded from: classes3.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f136a;

    /* renamed from: b, reason: collision with root package name */
    public final float f137b;

    /* renamed from: c, reason: collision with root package name */
    public final long f138c;

    public h0(float f6, float f10, long j10) {
        this.f136a = f6;
        this.f137b = f10;
        this.f138c = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Float.compare(this.f136a, h0Var.f136a) == 0 && Float.compare(this.f137b, h0Var.f137b) == 0 && this.f138c == h0Var.f138c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f138c) + AbstractC0032a.c(this.f137b, Float.hashCode(this.f136a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FlingInfo(initialVelocity=");
        sb2.append(this.f136a);
        sb2.append(", distance=");
        sb2.append(this.f137b);
        sb2.append(", duration=");
        return Rh.C.r(sb2, this.f138c, ')');
    }
}
