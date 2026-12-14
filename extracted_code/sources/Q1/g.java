package Q1;

import Rd.A0;
import com.huawei.hms.flutter.map.constants.Param;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final float f12709a;

    /* renamed from: b, reason: collision with root package name */
    public final float f12710b;

    public g(float f6, float f10) {
        A0.h(Param.WIDTH, f6);
        this.f12709a = f6;
        A0.h(Param.HEIGHT, f10);
        this.f12710b = f10;
    }

    public final float a() {
        return this.f12710b;
    }

    public final float b() {
        return this.f12709a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return gVar.f12709a == this.f12709a && gVar.f12710b == this.f12710b;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f12709a) ^ Float.floatToIntBits(this.f12710b);
    }

    public final String toString() {
        return this.f12709a + Param.f34045X + this.f12710b;
    }
}
