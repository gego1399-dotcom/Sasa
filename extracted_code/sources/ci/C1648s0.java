package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.s0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1648s0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1646r0 f24023a;

    /* renamed from: b, reason: collision with root package name */
    public final C1646r0 f24024b;

    public C1648s0(C1646r0 c1646r0, C1646r0 c1646r02) {
        this.f24023a = c1646r0;
        this.f24024b = c1646r02;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f24023a, this.f24024b);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1648s0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1648s0 c1648s0 = (C1648s0) obj;
        return android.support.v4.media.session.a.n(this.f24023a, c1648s0.f24023a) && android.support.v4.media.session.a.n(this.f24024b, c1648s0.f24024b);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f24024b) + ((android.support.v4.media.session.a.p(this.f24023a) + (C1648s0.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformLatLngBounds(northeast=" + this.f24023a + ", southwest=" + this.f24024b + ")";
    }
}
