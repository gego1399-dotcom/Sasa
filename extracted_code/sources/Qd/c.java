package Qd;

import A.B;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f12842a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12843b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f12844c;

    public c(Map additionalCustomKeys, String str, long j10) {
        Intrinsics.d(additionalCustomKeys, "additionalCustomKeys");
        this.f12842a = str;
        this.f12843b = j10;
        this.f12844c = additionalCustomKeys;
    }

    public final Map a() {
        return this.f12844c;
    }

    public final String b() {
        return this.f12842a;
    }

    public final long c() {
        return this.f12843b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f12842a, cVar.f12842a) && this.f12843b == cVar.f12843b && Intrinsics.areEqual(this.f12844c, cVar.f12844c);
    }

    public final int hashCode() {
        return this.f12844c.hashCode() + B.f(this.f12842a.hashCode() * 31, 31, this.f12843b);
    }

    public final String toString() {
        return "EventMetadata(sessionId=" + this.f12842a + ", timestamp=" + this.f12843b + ", additionalCustomKeys=" + this.f12844c + ')';
    }
}
