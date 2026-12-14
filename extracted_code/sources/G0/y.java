package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class y extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5457c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5458d;

    /* renamed from: e, reason: collision with root package name */
    public final float f5459e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5460f;

    public y(float f6, float f10, float f11, float f12) {
        super(2);
        this.f5457c = f6;
        this.f5458d = f10;
        this.f5459e = f11;
        this.f5460f = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Float.compare(this.f5457c, yVar.f5457c) == 0 && Float.compare(this.f5458d, yVar.f5458d) == 0 && Float.compare(this.f5459e, yVar.f5459e) == 0 && Float.compare(this.f5460f, yVar.f5460f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5460f) + AbstractC0032a.c(this.f5459e, AbstractC0032a.c(this.f5458d, Float.hashCode(this.f5457c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
        sb2.append(this.f5457c);
        sb2.append(", dy1=");
        sb2.append(this.f5458d);
        sb2.append(", dx2=");
        sb2.append(this.f5459e);
        sb2.append(", dy2=");
        return AbstractC0032a.g(sb2, this.f5460f, ')');
    }
}
