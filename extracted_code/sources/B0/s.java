package B0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final float f1405a;

    /* renamed from: b, reason: collision with root package name */
    public final float f1406b;

    public s(float f6, float f10) {
        this.f1405a = f6;
        this.f1406b = f10;
    }

    public final float[] a() {
        float f6 = this.f1405a;
        float f10 = this.f1406b;
        return new float[]{f6 / f10, 1.0f, ((1.0f - f6) - f10) / f10};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Float.compare(this.f1405a, sVar.f1405a) == 0 && Float.compare(this.f1406b, sVar.f1406b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1406b) + (Float.hashCode(this.f1405a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WhitePoint(x=");
        sb2.append(this.f1405a);
        sb2.append(", y=");
        return AbstractC0032a.g(sb2, this.f1406b, ')');
    }
}
