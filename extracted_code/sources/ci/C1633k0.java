package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.k0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1633k0 {

    /* renamed from: a, reason: collision with root package name */
    public final double f23971a;

    /* renamed from: b, reason: collision with root package name */
    public final double f23972b;

    public C1633k0(double d7, double d8) {
        this.f23971a = d7;
        this.f23972b = d8;
    }

    public final List a() {
        return CollectionsKt.listOf(Double.valueOf(this.f23971a), Double.valueOf(this.f23972b));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1633k0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1633k0 c1633k0 = (C1633k0) obj;
        return android.support.v4.media.session.a.n(Double.valueOf(this.f23971a), Double.valueOf(c1633k0.f23971a)) && android.support.v4.media.session.a.n(Double.valueOf(this.f23972b), Double.valueOf(c1633k0.f23972b));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Double.valueOf(this.f23972b)) + Re.j.i(this.f23971a, C1633k0.class.hashCode() * 31, 31);
    }

    public final String toString() {
        return "PlatformDoublePair(x=" + this.f23971a + ", y=" + this.f23972b + ")";
    }
}
