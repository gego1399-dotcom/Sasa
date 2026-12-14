package G0;

import A.AbstractC0032a;

/* renamed from: G0.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0403l extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5414c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5415d;

    /* renamed from: e, reason: collision with root package name */
    public final float f5416e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5417f;

    /* renamed from: g, reason: collision with root package name */
    public final float f5418g;

    /* renamed from: h, reason: collision with root package name */
    public final float f5419h;

    public C0403l(float f6, float f10, float f11, float f12, float f13, float f14) {
        super(2);
        this.f5414c = f6;
        this.f5415d = f10;
        this.f5416e = f11;
        this.f5417f = f12;
        this.f5418g = f13;
        this.f5419h = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0403l)) {
            return false;
        }
        C0403l c0403l = (C0403l) obj;
        return Float.compare(this.f5414c, c0403l.f5414c) == 0 && Float.compare(this.f5415d, c0403l.f5415d) == 0 && Float.compare(this.f5416e, c0403l.f5416e) == 0 && Float.compare(this.f5417f, c0403l.f5417f) == 0 && Float.compare(this.f5418g, c0403l.f5418g) == 0 && Float.compare(this.f5419h, c0403l.f5419h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5419h) + AbstractC0032a.c(this.f5418g, AbstractC0032a.c(this.f5417f, AbstractC0032a.c(this.f5416e, AbstractC0032a.c(this.f5415d, Float.hashCode(this.f5414c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CurveTo(x1=");
        sb2.append(this.f5414c);
        sb2.append(", y1=");
        sb2.append(this.f5415d);
        sb2.append(", x2=");
        sb2.append(this.f5416e);
        sb2.append(", y2=");
        sb2.append(this.f5417f);
        sb2.append(", x3=");
        sb2.append(this.f5418g);
        sb2.append(", y3=");
        return AbstractC0032a.g(sb2, this.f5419h, ')');
    }
}
