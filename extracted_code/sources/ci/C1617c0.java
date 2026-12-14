package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.c0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1617c0 {

    /* renamed from: a, reason: collision with root package name */
    public final double f23892a;

    /* renamed from: b, reason: collision with root package name */
    public final C1633k0 f23893b;

    public C1617c0(double d7, C1633k0 c1633k0) {
        this.f23892a = d7;
        this.f23893b = c1633k0;
    }

    public final List a() {
        return CollectionsKt.listOf(Double.valueOf(this.f23892a), this.f23893b);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1617c0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1617c0 c1617c0 = (C1617c0) obj;
        return android.support.v4.media.session.a.n(Double.valueOf(this.f23892a), Double.valueOf(c1617c0.f23892a)) && android.support.v4.media.session.a.n(this.f23893b, c1617c0.f23893b);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23893b) + Re.j.i(this.f23892a, C1617c0.class.hashCode() * 31, 31);
    }

    public final String toString() {
        return "PlatformCameraUpdateZoomBy(amount=" + this.f23892a + ", focus=" + this.f23893b + ")";
    }
}
