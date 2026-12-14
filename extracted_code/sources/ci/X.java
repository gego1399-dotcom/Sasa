package ci;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class X {

    /* renamed from: a, reason: collision with root package name */
    public final C1646r0 f23877a;

    public X(C1646r0 c1646r0) {
        this.f23877a = c1646r0;
    }

    public final List a() {
        return kotlin.collections.o.h(this.f23877a);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), X.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return android.support.v4.media.session.a.n(this.f23877a, ((X) obj).f23877a);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23877a) + (X.class.hashCode() * 31);
    }

    public final String toString() {
        return "PlatformCameraUpdateNewLatLng(latLng=" + this.f23877a + ")";
    }
}
