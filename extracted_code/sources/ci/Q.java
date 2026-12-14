package ci;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class Q {

    /* renamed from: a, reason: collision with root package name */
    public final Double f23843a;

    public Q(Double d7) {
        this.f23843a = d7;
    }

    public final List a() {
        return kotlin.collections.o.h(this.f23843a);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), Q.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return android.support.v4.media.session.a.n(this.f23843a, ((Q) obj).f23843a);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23843a) + (Q.class.hashCode() * 31);
    }

    public final String toString() {
        return "PlatformBitmapDefaultMarker(hue=" + this.f23843a + ")";
    }
}
