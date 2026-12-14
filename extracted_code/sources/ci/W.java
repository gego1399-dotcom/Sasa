package ci;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class W {

    /* renamed from: a, reason: collision with root package name */
    public final T f23876a;

    public W(T t9) {
        this.f23876a = t9;
    }

    public final List a() {
        return kotlin.collections.o.h(this.f23876a);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), W.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return android.support.v4.media.session.a.n(this.f23876a, ((W) obj).f23876a);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23876a) + (W.class.hashCode() * 31);
    }

    public final String toString() {
        return "PlatformCameraUpdateNewCameraPosition(cameraPosition=" + this.f23876a + ")";
    }
}
