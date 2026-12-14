package I;

import A.AbstractC0032a;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class c0 implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f6794a;

    /* renamed from: b, reason: collision with root package name */
    public final float f6795b;

    /* renamed from: c, reason: collision with root package name */
    public final float f6796c;

    /* renamed from: d, reason: collision with root package name */
    public final float f6797d;

    public c0(float f6, float f10, float f11, float f12) {
        this.f6794a = f6;
        this.f6795b = f10;
        this.f6796c = f11;
        this.f6797d = f12;
        if (!((f6 >= BitmapDescriptorFactory.HUE_RED) & (f10 >= BitmapDescriptorFactory.HUE_RED) & (f11 >= BitmapDescriptorFactory.HUE_RED)) || !(f12 >= BitmapDescriptorFactory.HUE_RED)) {
            J.a.a("Padding must be non-negative");
        }
    }

    @Override // I.b0
    public final float a() {
        return this.f6797d;
    }

    @Override // I.b0
    public final float b(q1.t tVar) {
        return tVar == q1.t.f54259a ? this.f6796c : this.f6794a;
    }

    @Override // I.b0
    public final float c(q1.t tVar) {
        return tVar == q1.t.f54259a ? this.f6794a : this.f6796c;
    }

    @Override // I.b0
    public final float d() {
        return this.f6795b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return q1.i.a(this.f6794a, c0Var.f6794a) && q1.i.a(this.f6795b, c0Var.f6795b) && q1.i.a(this.f6796c, c0Var.f6796c) && q1.i.a(this.f6797d, c0Var.f6797d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f6797d) + AbstractC0032a.c(this.f6796c, AbstractC0032a.c(this.f6795b, Float.hashCode(this.f6794a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) q1.i.b(this.f6794a)) + ", top=" + ((Object) q1.i.b(this.f6795b)) + ", end=" + ((Object) q1.i.b(this.f6796c)) + ", bottom=" + ((Object) q1.i.b(this.f6797d)) + ')';
    }
}
