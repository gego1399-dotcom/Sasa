package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class m extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5420c;

    public m(float f6) {
        super(3);
        this.f5420c = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && Float.compare(this.f5420c, ((m) obj).f5420c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5420c);
    }

    public final String toString() {
        return AbstractC0032a.g(new StringBuilder("HorizontalTo(x="), this.f5420c, ')');
    }
}
