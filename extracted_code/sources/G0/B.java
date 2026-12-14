package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class B extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5286c;

    public B(float f6) {
        super(3);
        this.f5286c = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B) && Float.compare(this.f5286c, ((B) obj).f5286c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5286c);
    }

    public final String toString() {
        return AbstractC0032a.g(new StringBuilder("VerticalTo(y="), this.f5286c, ')');
    }
}
