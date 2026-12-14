package A;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final B.A f133a;

    public g0(B.A a2) {
        this.f133a = a2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g0) {
            return Float.compare(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == 0 && Intrinsics.areEqual(this.f133a, ((g0) obj).f133a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f133a.hashCode() + (Float.hashCode(BitmapDescriptorFactory.HUE_RED) * 31);
    }

    public final String toString() {
        return "Fade(alpha=0.0, animationSpec=" + this.f133a + ')';
    }
}
