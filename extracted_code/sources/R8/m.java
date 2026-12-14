package R8;

import Fi.y;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class m extends o {

    /* renamed from: a, reason: collision with root package name */
    public final y f13803a;

    /* renamed from: b, reason: collision with root package name */
    public final Exception f13804b;

    public m(y yVar, Exception exc) {
        this.f13803a = yVar;
        this.f13804b = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual(this.f13803a, mVar.f13803a) && Intrinsics.areEqual(this.f13804b, mVar.f13804b);
    }

    public final int hashCode() {
        y yVar = this.f13803a;
        return this.f13804b.hashCode() + ((yVar == null ? 0 : Integer.hashCode(yVar.f5264a)) * 31);
    }

    public final String toString() {
        return "Failed(code=" + this.f13803a + ", error=" + this.f13804b + ")";
    }
}
