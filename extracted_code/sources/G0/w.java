package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class w extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5451c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5452d;

    public w(float f6, float f10) {
        super(3);
        this.f5451c = f6;
        this.f5452d = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Float.compare(this.f5451c, wVar.f5451c) == 0 && Float.compare(this.f5452d, wVar.f5452d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5452d) + (Float.hashCode(this.f5451c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeMoveTo(dx=");
        sb2.append(this.f5451c);
        sb2.append(", dy=");
        return AbstractC0032a.g(sb2, this.f5452d, ')');
    }
}
