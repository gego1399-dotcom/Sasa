package G0;

import A.AbstractC0032a;

/* renamed from: G0.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0401j extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5406c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5407d;

    /* renamed from: e, reason: collision with root package name */
    public final float f5408e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f5409f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f5410g;

    /* renamed from: h, reason: collision with root package name */
    public final float f5411h;

    /* renamed from: i, reason: collision with root package name */
    public final float f5412i;

    public C0401j(float f6, float f10, float f11, boolean z5, boolean z6, float f12, float f13) {
        super(3);
        this.f5406c = f6;
        this.f5407d = f10;
        this.f5408e = f11;
        this.f5409f = z5;
        this.f5410g = z6;
        this.f5411h = f12;
        this.f5412i = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0401j)) {
            return false;
        }
        C0401j c0401j = (C0401j) obj;
        return Float.compare(this.f5406c, c0401j.f5406c) == 0 && Float.compare(this.f5407d, c0401j.f5407d) == 0 && Float.compare(this.f5408e, c0401j.f5408e) == 0 && this.f5409f == c0401j.f5409f && this.f5410g == c0401j.f5410g && Float.compare(this.f5411h, c0401j.f5411h) == 0 && Float.compare(this.f5412i, c0401j.f5412i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5412i) + AbstractC0032a.c(this.f5411h, A.B.h(A.B.h(AbstractC0032a.c(this.f5408e, AbstractC0032a.c(this.f5407d, Float.hashCode(this.f5406c) * 31, 31), 31), 31, this.f5409f), 31, this.f5410g), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ArcTo(horizontalEllipseRadius=");
        sb2.append(this.f5406c);
        sb2.append(", verticalEllipseRadius=");
        sb2.append(this.f5407d);
        sb2.append(", theta=");
        sb2.append(this.f5408e);
        sb2.append(", isMoreThanHalf=");
        sb2.append(this.f5409f);
        sb2.append(", isPositiveArc=");
        sb2.append(this.f5410g);
        sb2.append(", arcStartX=");
        sb2.append(this.f5411h);
        sb2.append(", arcStartY=");
        return AbstractC0032a.g(sb2, this.f5412i, ')');
    }
}
