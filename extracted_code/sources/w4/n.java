package W4;

import O4.J;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public String f17580a;

    /* renamed from: b, reason: collision with root package name */
    public J f17581b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.areEqual(this.f17580a, nVar.f17580a) && this.f17581b == nVar.f17581b;
    }

    public final int hashCode() {
        return this.f17581b.hashCode() + (this.f17580a.hashCode() * 31);
    }

    public final String toString() {
        return "IdAndState(id=" + this.f17580a + ", state=" + this.f17581b + ')';
    }
}
