package ci;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.j0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1631j0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f23934a;

    public C1631j0(long j10) {
        this.f23934a = j10;
    }

    public final List a() {
        return kotlin.collections.o.h(Long.valueOf(this.f23934a));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1631j0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return android.support.v4.media.session.a.n(Long.valueOf(this.f23934a), Long.valueOf(((C1631j0) obj).f23934a));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Long.valueOf(this.f23934a)) + (C1631j0.class.hashCode() * 31);
    }

    public final String toString() {
        return A.B.l("PlatformColor(argbValue=", this.f23934a, ")");
    }
}
