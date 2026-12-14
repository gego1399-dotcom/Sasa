package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class p extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5425c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5426d;

    /* renamed from: e, reason: collision with root package name */
    public final float f5427e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5428f;

    public p(float f6, float f10, float f11, float f12) {
        super(1);
        this.f5425c = f6;
        this.f5426d = f10;
        this.f5427e = f11;
        this.f5428f = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Float.compare(this.f5425c, pVar.f5425c) == 0 && Float.compare(this.f5426d, pVar.f5426d) == 0 && Float.compare(this.f5427e, pVar.f5427e) == 0 && Float.compare(this.f5428f, pVar.f5428f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5428f) + AbstractC0032a.c(this.f5427e, AbstractC0032a.c(this.f5426d, Float.hashCode(this.f5425c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("QuadTo(x1=");
        sb2.append(this.f5425c);
        sb2.append(", y1=");
        sb2.append(this.f5426d);
        sb2.append(", x2=");
        sb2.append(this.f5427e);
        sb2.append(", y2=");
        return AbstractC0032a.g(sb2, this.f5428f, ')');
    }
}
