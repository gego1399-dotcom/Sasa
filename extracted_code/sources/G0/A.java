package G0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class A extends C {

    /* renamed from: c, reason: collision with root package name */
    public final float f5285c;

    public A(float f6) {
        super(3);
        this.f5285c = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof A) && Float.compare(this.f5285c, ((A) obj).f5285c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5285c);
    }

    public final String toString() {
        return AbstractC0032a.g(new StringBuilder("RelativeVerticalTo(dy="), this.f5285c, ')');
    }
}
