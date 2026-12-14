package d0;

import A.AbstractC0032a;

/* renamed from: d0.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2820e {

    /* renamed from: a, reason: collision with root package name */
    public final float f41555a;

    /* renamed from: b, reason: collision with root package name */
    public final float f41556b;

    /* renamed from: c, reason: collision with root package name */
    public final float f41557c;

    /* renamed from: d, reason: collision with root package name */
    public final float f41558d;

    public C2820e(float f6, float f10, float f11, float f12) {
        this.f41555a = f6;
        this.f41556b = f10;
        this.f41557c = f11;
        this.f41558d = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2820e)) {
            return false;
        }
        C2820e c2820e = (C2820e) obj;
        return this.f41555a == c2820e.f41555a && this.f41556b == c2820e.f41556b && this.f41557c == c2820e.f41557c && this.f41558d == c2820e.f41558d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f41558d) + AbstractC0032a.c(this.f41557c, AbstractC0032a.c(this.f41556b, Float.hashCode(this.f41555a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb2.append(this.f41555a);
        sb2.append(", focusedAlpha=");
        sb2.append(this.f41556b);
        sb2.append(", hoveredAlpha=");
        sb2.append(this.f41557c);
        sb2.append(", pressedAlpha=");
        return AbstractC0032a.g(sb2, this.f41558d, ')');
    }
}
