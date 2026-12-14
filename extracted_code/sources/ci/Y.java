package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class Y {

    /* renamed from: a, reason: collision with root package name */
    public final C1648s0 f23878a;

    /* renamed from: b, reason: collision with root package name */
    public final double f23879b;

    public Y(C1648s0 c1648s0, double d7) {
        this.f23878a = c1648s0;
        this.f23879b = d7;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23878a, Double.valueOf(this.f23879b));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), Y.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        Y y6 = (Y) obj;
        return android.support.v4.media.session.a.n(this.f23878a, y6.f23878a) && android.support.v4.media.session.a.n(Double.valueOf(this.f23879b), Double.valueOf(y6.f23879b));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Double.valueOf(this.f23879b)) + ((android.support.v4.media.session.a.p(this.f23878a) + (Y.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformCameraUpdateNewLatLngBounds(bounds=" + this.f23878a + ", padding=" + this.f23879b + ")";
    }
}
