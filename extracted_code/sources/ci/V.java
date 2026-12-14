package ci;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class V {

    /* renamed from: a, reason: collision with root package name */
    public final Object f23872a;

    public V(Object obj) {
        this.f23872a = obj;
    }

    public final List a() {
        return kotlin.collections.o.h(this.f23872a);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), V.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return android.support.v4.media.session.a.n(this.f23872a, ((V) obj).f23872a);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23872a) + (V.class.hashCode() * 31);
    }

    public final String toString() {
        return Rh.C.q("PlatformCameraUpdate(cameraUpdate=", ")", this.f23872a);
    }
}
