package eh;

import A.B;
import Rh.C;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final long f44116a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f44117b;

    /* renamed from: c, reason: collision with root package name */
    public final String f44118c;

    public g(String stackTrace, long j10, boolean z5) {
        Intrinsics.d(stackTrace, "stackTrace");
        this.f44116a = j10;
        this.f44117b = z5;
        this.f44118c = stackTrace;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f44116a == gVar.f44116a && this.f44117b == gVar.f44117b && Intrinsics.areEqual(this.f44118c, gVar.f44118c);
    }

    public final int hashCode() {
        return this.f44118c.hashCode() + B.h(Long.hashCode(this.f44116a) * 31, 31, this.f44117b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RecordedAnr(timestampMs=");
        sb2.append(this.f44116a);
        sb2.append(", isBackground=");
        sb2.append(this.f44117b);
        return C.u(sb2, ", stackTrace=", this.f44118c, ")");
    }
}
