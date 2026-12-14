package I;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public float f6810a = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6811b = true;

    /* renamed from: c, reason: collision with root package name */
    public C0478v f6812c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Float.compare(this.f6810a, f0Var.f6810a) == 0 && this.f6811b == f0Var.f6811b && Intrinsics.areEqual(this.f6812c, f0Var.f6812c) && Intrinsics.areEqual(null, null);
    }

    public final int hashCode() {
        int h6 = A.B.h(Float.hashCode(this.f6810a) * 31, 31, this.f6811b);
        C0478v c0478v = this.f6812c;
        return (h6 + (c0478v == null ? 0 : c0478v.f6904i.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f6810a + ", fill=" + this.f6811b + ", crossAxisAlignment=" + this.f6812c + ", flowLayoutData=null)";
    }
}
