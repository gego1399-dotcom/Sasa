package am;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class l implements k {

    /* renamed from: a, reason: collision with root package name */
    public final String f20141a;

    public l(String region) {
        Intrinsics.d(region, "region");
        this.f20141a = region;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.f20141a, ((l) obj).f20141a);
    }

    public final int hashCode() {
        return this.f20141a.hashCode();
    }

    public final String toString() {
        return A.B.m("RegionQualifier(region='", this.f20141a, "')");
    }
}
