package a1;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: a1.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1107g {

    /* renamed from: b, reason: collision with root package name */
    public static final C1107g f19625b = new C1107g(new Qj.d());

    /* renamed from: a, reason: collision with root package name */
    public final Qj.d f19626a;

    public C1107g(Qj.d dVar) {
        this.f19626a = dVar;
        if (Float.isNaN(BitmapDescriptorFactory.HUE_RED)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1107g) && Intrinsics.areEqual(this.f19626a, ((C1107g) obj).f19626a);
    }

    public final int hashCode() {
        return (this.f19626a.hashCode() + (Float.hashCode(BitmapDescriptorFactory.HUE_RED) * 31)) * 31;
    }

    public final String toString() {
        return "ProgressBarRangeInfo(current=0.0, range=" + this.f19626a + ", steps=0)";
    }
}
