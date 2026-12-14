package S0;

import A.AbstractC0032a;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final float f14874a;

    /* renamed from: b, reason: collision with root package name */
    public final float f14875b;

    /* renamed from: c, reason: collision with root package name */
    public final float f14876c;

    /* renamed from: d, reason: collision with root package name */
    public final float f14877d;

    public r(float f6, float f10, float f11, float f12) {
        this.f14874a = f6;
        this.f14875b = f10;
        this.f14876c = f11;
        this.f14877d = f12;
        if (f6 < BitmapDescriptorFactory.HUE_RED) {
            P0.a.a("Left must be non-negative");
        }
        if (f10 < BitmapDescriptorFactory.HUE_RED) {
            P0.a.a("Top must be non-negative");
        }
        if (f11 < BitmapDescriptorFactory.HUE_RED) {
            P0.a.a("Right must be non-negative");
        }
        if (f12 >= BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        P0.a.a("Bottom must be non-negative");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return q1.i.a(this.f14874a, rVar.f14874a) && q1.i.a(this.f14875b, rVar.f14875b) && q1.i.a(this.f14876c, rVar.f14876c) && q1.i.a(this.f14877d, rVar.f14877d);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC0032a.c(this.f14877d, AbstractC0032a.c(this.f14876c, AbstractC0032a.c(this.f14875b, Float.hashCode(this.f14874a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "DpTouchBoundsExpansion(start=" + ((Object) q1.i.b(this.f14874a)) + ", top=" + ((Object) q1.i.b(this.f14875b)) + ", end=" + ((Object) q1.i.b(this.f14876c)) + ", bottom=" + ((Object) q1.i.b(this.f14877d)) + ", isLayoutDirectionAware=true)";
    }
}
