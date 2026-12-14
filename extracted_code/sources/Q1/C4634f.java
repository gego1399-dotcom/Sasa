package q1;

import A.AbstractC0032a;

/* renamed from: q1.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4634f implements InterfaceC4633e {

    /* renamed from: a, reason: collision with root package name */
    public final float f54244a;

    /* renamed from: b, reason: collision with root package name */
    public final float f54245b;

    public C4634f(float f6, float f10) {
        this.f54244a = f6;
        this.f54245b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4634f)) {
            return false;
        }
        C4634f c4634f = (C4634f) obj;
        return Float.compare(this.f54244a, c4634f.f54244a) == 0 && Float.compare(this.f54245b, c4634f.f54245b) == 0;
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        return this.f54245b;
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        return this.f54244a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f54245b) + (Float.hashCode(this.f54244a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DensityImpl(density=");
        sb2.append(this.f54244a);
        sb2.append(", fontScale=");
        return AbstractC0032a.g(sb2, this.f54245b, ')');
    }
}
