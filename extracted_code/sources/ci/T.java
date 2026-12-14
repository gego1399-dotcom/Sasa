package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    public final double f23859a;

    /* renamed from: b, reason: collision with root package name */
    public final C1646r0 f23860b;

    /* renamed from: c, reason: collision with root package name */
    public final double f23861c;

    /* renamed from: d, reason: collision with root package name */
    public final double f23862d;

    public T(double d7, C1646r0 c1646r0, double d8, double d10) {
        this.f23859a = d7;
        this.f23860b = c1646r0;
        this.f23861c = d8;
        this.f23862d = d10;
    }

    public final List a() {
        return CollectionsKt.listOf(Double.valueOf(this.f23859a), this.f23860b, Double.valueOf(this.f23861c), Double.valueOf(this.f23862d));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), T.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        T t9 = (T) obj;
        return android.support.v4.media.session.a.n(Double.valueOf(this.f23859a), Double.valueOf(t9.f23859a)) && android.support.v4.media.session.a.n(this.f23860b, t9.f23860b) && android.support.v4.media.session.a.n(Double.valueOf(this.f23861c), Double.valueOf(t9.f23861c)) && android.support.v4.media.session.a.n(Double.valueOf(this.f23862d), Double.valueOf(t9.f23862d));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Double.valueOf(this.f23862d)) + Re.j.i(this.f23861c, (android.support.v4.media.session.a.p(this.f23860b) + Re.j.i(this.f23859a, T.class.hashCode() * 31, 31)) * 31, 31);
    }

    public final String toString() {
        return "PlatformCameraPosition(bearing=" + this.f23859a + ", target=" + this.f23860b + ", tilt=" + this.f23861c + ", zoom=" + this.f23862d + ")";
    }
}
