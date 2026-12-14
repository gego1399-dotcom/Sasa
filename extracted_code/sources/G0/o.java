package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class o extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5423c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5424d;

    public o(float f6, float f10) {
        super(3);
        this.f5423c = f6;
        this.f5424d = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Float.compare(this.f5423c, oVar.f5423c) == 0 && Float.compare(this.f5424d, oVar.f5424d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5424d) + (Float.hashCode(this.f5423c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MoveTo(x=");
        sb2.append(this.f5423c);
        sb2.append(", y=");
        return AbstractC0032a.g(sb2, this.f5424d, ')');
    }
}
