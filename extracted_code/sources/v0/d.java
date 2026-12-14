package v0;

import A.B;
import P2.u;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f56568a;

    /* renamed from: b, reason: collision with root package name */
    public final long f56569b;

    /* renamed from: c, reason: collision with root package name */
    public final e f56570c;

    /* renamed from: d, reason: collision with root package name */
    public final u f56571d;

    public d(int i10, long j10, e eVar, u uVar) {
        this.f56568a = i10;
        this.f56569b = j10;
        this.f56570c = eVar;
        this.f56571d = uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f56568a == dVar.f56568a && this.f56569b == dVar.f56569b && this.f56570c == dVar.f56570c && Intrinsics.areEqual(this.f56571d, dVar.f56571d);
    }

    public final int hashCode() {
        int hashCode = (this.f56570c.hashCode() + B.f(Integer.hashCode(this.f56568a) * 31, 31, this.f56569b)) * 31;
        u uVar = this.f56571d;
        return hashCode + (uVar == null ? 0 : uVar.hashCode());
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.f56568a + ", timestamp=" + this.f56569b + ", type=" + this.f56570c + ", structureCompat=" + this.f56571d + ')';
    }
}
