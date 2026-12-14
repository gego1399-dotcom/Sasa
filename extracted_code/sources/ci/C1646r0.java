package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.r0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1646r0 {

    /* renamed from: a, reason: collision with root package name */
    public final double f24014a;

    /* renamed from: b, reason: collision with root package name */
    public final double f24015b;

    public C1646r0(double d7, double d8) {
        this.f24014a = d7;
        this.f24015b = d8;
    }

    public final List a() {
        return CollectionsKt.listOf(Double.valueOf(this.f24014a), Double.valueOf(this.f24015b));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1646r0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1646r0 c1646r0 = (C1646r0) obj;
        return android.support.v4.media.session.a.n(Double.valueOf(this.f24014a), Double.valueOf(c1646r0.f24014a)) && android.support.v4.media.session.a.n(Double.valueOf(this.f24015b), Double.valueOf(c1646r0.f24015b));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Double.valueOf(this.f24015b)) + Re.j.i(this.f24014a, C1646r0.class.hashCode() * 31, 31);
    }

    public final String toString() {
        return "PlatformLatLng(latitude=" + this.f24014a + ", longitude=" + this.f24015b + ")";
    }
}
