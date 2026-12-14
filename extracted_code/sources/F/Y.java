package F;

import A.AbstractC0032a;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class Y {

    /* renamed from: a, reason: collision with root package name */
    public final long f4621a;

    /* renamed from: b, reason: collision with root package name */
    public final long f4622b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4623c;

    public Y(long j10, long j11, boolean z5) {
        this.f4621a = j10;
        this.f4622b = j11;
        this.f4623c = z5;
    }

    public final Y a(Y y6) {
        return new Y(C5364b.f(this.f4621a, y6.f4621a), Math.max(this.f4622b, y6.f4622b), this.f4623c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        Y y6 = (Y) obj;
        return C5364b.b(this.f4621a, y6.f4621a) && this.f4622b == y6.f4622b && this.f4623c == y6.f4623c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4623c) + A.B.f(Long.hashCode(this.f4621a) * 31, 31, this.f4622b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MouseWheelScrollDelta(value=");
        sb2.append((Object) C5364b.h(this.f4621a));
        sb2.append(", timeMillis=");
        sb2.append(this.f4622b);
        sb2.append(", shouldApplyImmediately=");
        return AbstractC0032a.h(sb2, this.f4623c, ')');
    }
}
