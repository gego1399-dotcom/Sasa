package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class z extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5461c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5462d;

    public z(float f6, float f10) {
        super(1);
        this.f5461c = f6;
        this.f5462d = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Float.compare(this.f5461c, zVar.f5461c) == 0 && Float.compare(this.f5462d, zVar.f5462d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5462d) + (Float.hashCode(this.f5461c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        sb2.append(this.f5461c);
        sb2.append(", dy=");
        return AbstractC0032a.g(sb2, this.f5462d, ')');
    }
}
