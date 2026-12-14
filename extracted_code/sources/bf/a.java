package bf;

import A.B;
import j0.f;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f23094a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23095b;

    /* renamed from: c, reason: collision with root package name */
    public final float f23096c;

    public a(float f6, int i10, int i11) {
        this.f23094a = i10;
        this.f23095b = i11;
        this.f23096c = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f23094a == aVar.f23094a && this.f23095b == aVar.f23095b && Float.compare(this.f23096c, aVar.f23096c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23096c) + B.e(this.f23095b, Integer.hashCode(this.f23094a) * 31, 31);
    }

    public final String toString() {
        StringBuilder k10 = f.k(this.f23094a, this.f23095b, "ColorInterval(color1=", ", color2=", ", duration=");
        k10.append(this.f23096c);
        k10.append(")");
        return k10.toString();
    }
}
