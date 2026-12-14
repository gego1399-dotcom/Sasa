package O;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import q1.InterfaceC4633e;
import z0.C5367e;

/* loaded from: classes3.dex */
public final class e implements b {

    /* renamed from: a, reason: collision with root package name */
    public final float f10999a;

    public e(float f6) {
        this.f10999a = f6;
        if (f6 < BitmapDescriptorFactory.HUE_RED || f6 > 100.0f) {
            H.b.a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // O.b
    public final float a(long j10, InterfaceC4633e interfaceC4633e) {
        return (this.f10999a / 100.0f) * C5367e.c(j10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Float.compare(this.f10999a, ((e) obj).f10999a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f10999a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f10999a + "%)";
    }
}
