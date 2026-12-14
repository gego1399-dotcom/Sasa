package ci;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.d0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1619d0 {

    /* renamed from: a, reason: collision with root package name */
    public final double f23899a;

    public C1619d0(double d7) {
        this.f23899a = d7;
    }

    public final List a() {
        return kotlin.collections.o.h(Double.valueOf(this.f23899a));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1619d0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return android.support.v4.media.session.a.n(Double.valueOf(this.f23899a), Double.valueOf(((C1619d0) obj).f23899a));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Double.valueOf(this.f23899a)) + (C1619d0.class.hashCode() * 31);
    }

    public final String toString() {
        return "PlatformCameraUpdateZoomTo(zoom=" + this.f23899a + ")";
    }
}
