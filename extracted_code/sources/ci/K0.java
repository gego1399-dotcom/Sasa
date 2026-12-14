package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class K0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1646r0 f23816a;

    /* renamed from: b, reason: collision with root package name */
    public final double f23817b;

    public K0(C1646r0 c1646r0, double d7) {
        this.f23816a = c1646r0;
        this.f23817b = d7;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23816a, Double.valueOf(this.f23817b));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), K0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        K0 k02 = (K0) obj;
        return android.support.v4.media.session.a.n(this.f23816a, k02.f23816a) && android.support.v4.media.session.a.n(Double.valueOf(this.f23817b), Double.valueOf(k02.f23817b));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Double.valueOf(this.f23817b)) + ((android.support.v4.media.session.a.p(this.f23816a) + (K0.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformWeightedLatLng(point=" + this.f23816a + ", weight=" + this.f23817b + ")";
    }
}
