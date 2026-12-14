package ci;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final Object f23815a;

    public K(Object obj) {
        this.f23815a = obj;
    }

    public final List a() {
        return kotlin.collections.o.h(this.f23815a);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), K.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return android.support.v4.media.session.a.n(this.f23815a, ((K) obj).f23815a);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23815a) + (K.class.hashCode() * 31);
    }

    public final String toString() {
        return Rh.C.q("PlatformBitmap(bitmap=", ")", this.f23815a);
    }
}
