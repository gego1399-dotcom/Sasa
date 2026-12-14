package A;

import B.C0128c;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final C0128c f167a;

    /* renamed from: b, reason: collision with root package name */
    public long f168b;

    public n0(C0128c c0128c, long j10) {
        this.f167a = c0128c;
        this.f168b = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.areEqual(this.f167a, n0Var.f167a) && q1.r.a(this.f168b, n0Var.f168b);
    }

    public final int hashCode() {
        return Long.hashCode(this.f168b) + (this.f167a.hashCode() * 31);
    }

    public final String toString() {
        return "AnimData(anim=" + this.f167a + ", startSize=" + ((Object) q1.r.b(this.f168b)) + ')';
    }
}
