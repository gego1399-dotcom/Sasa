package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class r extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5433c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5434d;

    public r(float f6, float f10) {
        super(1);
        this.f5433c = f6;
        this.f5434d = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Float.compare(this.f5433c, rVar.f5433c) == 0 && Float.compare(this.f5434d, rVar.f5434d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5434d) + (Float.hashCode(this.f5433c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ReflectiveQuadTo(x=");
        sb2.append(this.f5433c);
        sb2.append(", y=");
        return AbstractC0032a.g(sb2, this.f5434d, ')');
    }
}
