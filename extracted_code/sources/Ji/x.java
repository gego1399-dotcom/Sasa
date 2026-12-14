package ji;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final long f50142a;

    /* renamed from: b, reason: collision with root package name */
    public final long f50143b;

    public x(long j10, long j11) {
        this.f50142a = j10;
        this.f50143b = j11;
    }

    public final List a() {
        return CollectionsKt.listOf(Long.valueOf(this.f50142a), Long.valueOf(this.f50143b));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kotlin.jvm.internal.j.w(a(), ((x) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return Rh.C.l(this.f50143b, ")", j0.f.n("TexturePlayerIds(playerId=", this.f50142a, ", textureId="));
    }
}
