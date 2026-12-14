package ji;

import java.util.List;

/* loaded from: classes4.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final long f50137a;

    public s(long j10) {
        this.f50137a = j10;
    }

    public final long a() {
        return this.f50137a;
    }

    public final List b() {
        return kotlin.collections.o.h(Long.valueOf(this.f50137a));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kotlin.jvm.internal.j.w(b(), ((s) obj).b());
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final String toString() {
        return A.B.l("PlatformVideoViewCreationParams(playerId=", this.f50137a, ")");
    }
}
