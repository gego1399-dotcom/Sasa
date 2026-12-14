package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class v extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5449c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5450d;

    public v(float f6, float f10) {
        super(3);
        this.f5449c = f6;
        this.f5450d = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Float.compare(this.f5449c, vVar.f5449c) == 0 && Float.compare(this.f5450d, vVar.f5450d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5450d) + (Float.hashCode(this.f5449c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeLineTo(dx=");
        sb2.append(this.f5449c);
        sb2.append(", dy=");
        return AbstractC0032a.g(sb2, this.f5450d, ')');
    }
}
