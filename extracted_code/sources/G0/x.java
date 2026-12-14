package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class x extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5453c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5454d;

    /* renamed from: e, reason: collision with root package name */
    public final float f5455e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5456f;

    public x(float f6, float f10, float f11, float f12) {
        super(1);
        this.f5453c = f6;
        this.f5454d = f10;
        this.f5455e = f11;
        this.f5456f = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Float.compare(this.f5453c, xVar.f5453c) == 0 && Float.compare(this.f5454d, xVar.f5454d) == 0 && Float.compare(this.f5455e, xVar.f5455e) == 0 && Float.compare(this.f5456f, xVar.f5456f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5456f) + AbstractC0032a.c(this.f5455e, AbstractC0032a.c(this.f5454d, Float.hashCode(this.f5453c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeQuadTo(dx1=");
        sb2.append(this.f5453c);
        sb2.append(", dy1=");
        sb2.append(this.f5454d);
        sb2.append(", dx2=");
        sb2.append(this.f5455e);
        sb2.append(", dy2=");
        return AbstractC0032a.g(sb2, this.f5456f, ')');
    }
}
