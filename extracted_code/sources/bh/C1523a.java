package bh;

import Rh.C;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* renamed from: bh.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1523a {

    /* renamed from: a, reason: collision with root package name */
    public final long f23121a;

    /* renamed from: b, reason: collision with root package name */
    public final long f23122b;

    /* renamed from: c, reason: collision with root package name */
    public final String f23123c;

    /* renamed from: d, reason: collision with root package name */
    public final String f23124d;

    public C1523a(long j10, long j11, String str, String str2) {
        this.f23121a = j10;
        this.f23122b = j11;
        this.f23123c = str;
        this.f23124d = str2;
    }

    public final List a() {
        return CollectionsKt.listOf(Long.valueOf(this.f23121a), Long.valueOf(this.f23122b), this.f23123c, this.f23124d);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1523a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return za.i.q(a(), ((C1523a) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        StringBuilder n = j0.f.n("AppStartupTime(timeMillis=", this.f23121a, ", processStartTimeMillis=");
        n.append(this.f23122b);
        n.append(", appStartupTimeError=");
        n.append(this.f23123c);
        return C.u(n, ", appProcessStartError=", this.f23124d, ")");
    }
}
