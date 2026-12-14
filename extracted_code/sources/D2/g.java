package D2;

import P4.y;
import z2.InterfaceC5374C;

/* loaded from: classes3.dex */
public final class g implements InterfaceC5374C {

    /* renamed from: a, reason: collision with root package name */
    public final float f3169a;

    /* renamed from: b, reason: collision with root package name */
    public final float f3170b;

    public g(float f6, float f10) {
        y.j("Invalid latitude or longitude", f6 >= -90.0f && f6 <= 90.0f && f10 >= -180.0f && f10 <= 180.0f);
        this.f3169a = f6;
        this.f3170b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g.class == obj.getClass()) {
            g gVar = (g) obj;
            if (this.f3169a == gVar.f3169a && this.f3170b == gVar.f3170b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.valueOf(this.f3170b).hashCode() + ((Float.valueOf(this.f3169a).hashCode() + 527) * 31);
    }

    public final String toString() {
        return "xyz: latitude=" + this.f3169a + ", longitude=" + this.f3170b;
    }
}
