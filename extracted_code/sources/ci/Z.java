package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class Z {

    /* renamed from: a, reason: collision with root package name */
    public final C1646r0 f23880a;

    /* renamed from: b, reason: collision with root package name */
    public final double f23881b;

    public Z(C1646r0 c1646r0, double d7) {
        this.f23880a = c1646r0;
        this.f23881b = d7;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23880a, Double.valueOf(this.f23881b));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), Z.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        Z z5 = (Z) obj;
        return android.support.v4.media.session.a.n(this.f23880a, z5.f23880a) && android.support.v4.media.session.a.n(Double.valueOf(this.f23881b), Double.valueOf(z5.f23881b));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Double.valueOf(this.f23881b)) + ((android.support.v4.media.session.a.p(this.f23880a) + (Z.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformCameraUpdateNewLatLngZoom(latLng=" + this.f23880a + ", zoom=" + this.f23881b + ")";
    }
}
