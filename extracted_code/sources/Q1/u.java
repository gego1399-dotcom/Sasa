package q1;

import A.AbstractC0032a;
import r1.InterfaceC4684a;

/* loaded from: classes3.dex */
public final class u implements InterfaceC4684a {

    /* renamed from: a, reason: collision with root package name */
    public final float f54262a;

    public u(float f6) {
        this.f54262a = f6;
    }

    @Override // r1.InterfaceC4684a
    public final float a(float f6) {
        return f6 / this.f54262a;
    }

    @Override // r1.InterfaceC4684a
    public final float b(float f6) {
        return f6 * this.f54262a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && Float.compare(this.f54262a, ((u) obj).f54262a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f54262a);
    }

    public final String toString() {
        return AbstractC0032a.g(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f54262a, ')');
    }
}
