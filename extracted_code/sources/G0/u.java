package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class u extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5448c;

    public u(float f6) {
        super(3);
        this.f5448c = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && Float.compare(this.f5448c, ((u) obj).f5448c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5448c);
    }

    public final String toString() {
        return AbstractC0032a.g(new StringBuilder("RelativeHorizontalTo(dx="), this.f5448c, ')');
    }
}
