package D8;

import Rh.C;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b extends c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3413a;

    public b(Unit unit) {
        this.f3413a = unit;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.areEqual(this.f3413a, ((b) obj).f3413a);
    }

    public final int hashCode() {
        Object obj = this.f3413a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return C.q("Success(data=", ")", this.f3413a);
    }
}
