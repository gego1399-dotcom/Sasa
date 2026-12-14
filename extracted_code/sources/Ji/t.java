package ji;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final long f50138a;

    /* renamed from: b, reason: collision with root package name */
    public final long f50139b;

    public t(long j10, long j11) {
        this.f50138a = j10;
        this.f50139b = j11;
    }

    public final List a() {
        return CollectionsKt.listOf(Long.valueOf(this.f50138a), Long.valueOf(this.f50139b));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kotlin.jvm.internal.j.w(a(), ((t) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return Rh.C.l(this.f50139b, ")", j0.f.n("PlaybackState(playPosition=", this.f50138a, ", bufferPosition="));
    }
}
