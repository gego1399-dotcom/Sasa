package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class D0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f23752a;

    /* renamed from: b, reason: collision with root package name */
    public final long f23753b;

    public D0(long j10, long j11) {
        this.f23752a = j10;
        this.f23753b = j11;
    }

    public final List a() {
        return CollectionsKt.listOf(Long.valueOf(this.f23752a), Long.valueOf(this.f23753b));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), D0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        D0 d02 = (D0) obj;
        return android.support.v4.media.session.a.n(Long.valueOf(this.f23752a), Long.valueOf(d02.f23752a)) && android.support.v4.media.session.a.n(Long.valueOf(this.f23753b), Long.valueOf(d02.f23753b));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Long.valueOf(this.f23753b)) + ((android.support.v4.media.session.a.p(Long.valueOf(this.f23752a)) + (D0.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return Rh.C.l(this.f23753b, ")", j0.f.n("PlatformPoint(x=", this.f23752a, ", y="));
    }
}
