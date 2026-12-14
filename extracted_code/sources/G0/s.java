package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class s extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5435c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5436d;

    /* renamed from: e, reason: collision with root package name */
    public final float f5437e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f5438f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f5439g;

    /* renamed from: h, reason: collision with root package name */
    public final float f5440h;

    /* renamed from: i, reason: collision with root package name */
    public final float f5441i;

    public s(float f6, float f10, float f11, boolean z5, boolean z6, float f12, float f13) {
        super(3);
        this.f5435c = f6;
        this.f5436d = f10;
        this.f5437e = f11;
        this.f5438f = z5;
        this.f5439g = z6;
        this.f5440h = f12;
        this.f5441i = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Float.compare(this.f5435c, sVar.f5435c) == 0 && Float.compare(this.f5436d, sVar.f5436d) == 0 && Float.compare(this.f5437e, sVar.f5437e) == 0 && this.f5438f == sVar.f5438f && this.f5439g == sVar.f5439g && Float.compare(this.f5440h, sVar.f5440h) == 0 && Float.compare(this.f5441i, sVar.f5441i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5441i) + AbstractC0032a.c(this.f5440h, A.B.h(A.B.h(AbstractC0032a.c(this.f5437e, AbstractC0032a.c(this.f5436d, Float.hashCode(this.f5435c) * 31, 31), 31), 31, this.f5438f), 31, this.f5439g), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
        sb2.append(this.f5435c);
        sb2.append(", verticalEllipseRadius=");
        sb2.append(this.f5436d);
        sb2.append(", theta=");
        sb2.append(this.f5437e);
        sb2.append(", isMoreThanHalf=");
        sb2.append(this.f5438f);
        sb2.append(", isPositiveArc=");
        sb2.append(this.f5439g);
        sb2.append(", arcStartDx=");
        sb2.append(this.f5440h);
        sb2.append(", arcStartDy=");
        return AbstractC0032a.g(sb2, this.f5441i, ')');
    }
}
