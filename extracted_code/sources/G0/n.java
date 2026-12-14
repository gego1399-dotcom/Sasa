package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class n extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5421c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5422d;

    public n(float f6, float f10) {
        super(3);
        this.f5421c = f6;
        this.f5422d = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Float.compare(this.f5421c, nVar.f5421c) == 0 && Float.compare(this.f5422d, nVar.f5422d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5422d) + (Float.hashCode(this.f5421c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LineTo(x=");
        sb2.append(this.f5421c);
        sb2.append(", y=");
        return AbstractC0032a.g(sb2, this.f5422d, ')');
    }
}
