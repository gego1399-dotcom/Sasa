package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class t extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5442c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5443d;

    /* renamed from: e, reason: collision with root package name */
    public final float f5444e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5445f;

    /* renamed from: g, reason: collision with root package name */
    public final float f5446g;

    /* renamed from: h, reason: collision with root package name */
    public final float f5447h;

    public t(float f6, float f10, float f11, float f12, float f13, float f14) {
        super(2);
        this.f5442c = f6;
        this.f5443d = f10;
        this.f5444e = f11;
        this.f5445f = f12;
        this.f5446g = f13;
        this.f5447h = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Float.compare(this.f5442c, tVar.f5442c) == 0 && Float.compare(this.f5443d, tVar.f5443d) == 0 && Float.compare(this.f5444e, tVar.f5444e) == 0 && Float.compare(this.f5445f, tVar.f5445f) == 0 && Float.compare(this.f5446g, tVar.f5446g) == 0 && Float.compare(this.f5447h, tVar.f5447h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5447h) + AbstractC0032a.c(this.f5446g, AbstractC0032a.c(this.f5445f, AbstractC0032a.c(this.f5444e, AbstractC0032a.c(this.f5443d, Float.hashCode(this.f5442c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeCurveTo(dx1=");
        sb2.append(this.f5442c);
        sb2.append(", dy1=");
        sb2.append(this.f5443d);
        sb2.append(", dx2=");
        sb2.append(this.f5444e);
        sb2.append(", dy2=");
        sb2.append(this.f5445f);
        sb2.append(", dx3=");
        sb2.append(this.f5446g);
        sb2.append(", dy3=");
        return AbstractC0032a.g(sb2, this.f5447h, ')');
    }
}
