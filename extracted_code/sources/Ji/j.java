package ji;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public final class j extends q {

    /* renamed from: a, reason: collision with root package name */
    public final long f50117a;

    /* renamed from: b, reason: collision with root package name */
    public final long f50118b;

    /* renamed from: c, reason: collision with root package name */
    public final long f50119c;

    /* renamed from: d, reason: collision with root package name */
    public final long f50120d;

    public j(long j10, long j11, long j12, long j13) {
        this.f50117a = j10;
        this.f50118b = j11;
        this.f50119c = j12;
        this.f50120d = j13;
    }

    public final List a() {
        return CollectionsKt.listOf(Long.valueOf(this.f50117a), Long.valueOf(this.f50118b), Long.valueOf(this.f50119c), Long.valueOf(this.f50120d));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kotlin.jvm.internal.j.w(a(), ((j) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        StringBuilder n = j0.f.n("InitializationEvent(duration=", this.f50117a, ", width=");
        n.append(this.f50118b);
        A.B.y(n, ", height=", this.f50119c, ", rotationCorrection=");
        return Rh.C.l(this.f50120d, ")", n);
    }
}
