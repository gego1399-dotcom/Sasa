package ci;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public final C1648s0 f23864a;

    public U(C1648s0 c1648s0) {
        this.f23864a = c1648s0;
    }

    public final List a() {
        return kotlin.collections.o.h(this.f23864a);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), U.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return android.support.v4.media.session.a.n(this.f23864a, ((U) obj).f23864a);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23864a) + (U.class.hashCode() * 31);
    }

    public final String toString() {
        return "PlatformCameraTargetBounds(bounds=" + this.f23864a + ")";
    }
}
