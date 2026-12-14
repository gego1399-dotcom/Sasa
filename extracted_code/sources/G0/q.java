package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class q extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5429c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5430d;

    /* renamed from: e, reason: collision with root package name */
    public final float f5431e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5432f;

    public q(float f6, float f10, float f11, float f12) {
        super(2);
        this.f5429c = f6;
        this.f5430d = f10;
        this.f5431e = f11;
        this.f5432f = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Float.compare(this.f5429c, qVar.f5429c) == 0 && Float.compare(this.f5430d, qVar.f5430d) == 0 && Float.compare(this.f5431e, qVar.f5431e) == 0 && Float.compare(this.f5432f, qVar.f5432f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5432f) + AbstractC0032a.c(this.f5431e, AbstractC0032a.c(this.f5430d, Float.hashCode(this.f5429c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ReflectiveCurveTo(x1=");
        sb2.append(this.f5429c);
        sb2.append(", y1=");
        sb2.append(this.f5430d);
        sb2.append(", x2=");
        sb2.append(this.f5431e);
        sb2.append(", y2=");
        return AbstractC0032a.g(sb2, this.f5432f, ')');
    }
}
