package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.h0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1627h0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f23924a;

    /* renamed from: b, reason: collision with root package name */
    public final C1646r0 f23925b;

    /* renamed from: c, reason: collision with root package name */
    public final C1648s0 f23926c;

    /* renamed from: d, reason: collision with root package name */
    public final List f23927d;

    public C1627h0(String clusterManagerId, C1646r0 c1646r0, C1648s0 c1648s0, List markerIds) {
        Intrinsics.d(clusterManagerId, "clusterManagerId");
        Intrinsics.d(markerIds, "markerIds");
        this.f23924a = clusterManagerId;
        this.f23925b = c1646r0;
        this.f23926c = c1648s0;
        this.f23927d = markerIds;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23924a, this.f23925b, this.f23926c, this.f23927d);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1627h0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1627h0 c1627h0 = (C1627h0) obj;
        return android.support.v4.media.session.a.n(this.f23924a, c1627h0.f23924a) && android.support.v4.media.session.a.n(this.f23925b, c1627h0.f23925b) && android.support.v4.media.session.a.n(this.f23926c, c1627h0.f23926c) && android.support.v4.media.session.a.n(this.f23927d, c1627h0.f23927d);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23927d) + ((android.support.v4.media.session.a.p(this.f23926c) + ((android.support.v4.media.session.a.p(this.f23925b) + ((android.support.v4.media.session.a.p(this.f23924a) + (C1627h0.class.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PlatformCluster(clusterManagerId=" + this.f23924a + ", position=" + this.f23925b + ", bounds=" + this.f23926c + ", markerIds=" + this.f23927d + ")";
    }
}
