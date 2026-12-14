package sa;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import q1.w;

/* loaded from: classes3.dex */
public final class c extends w {

    /* renamed from: a, reason: collision with root package name */
    public final Object f54863a;

    public c(Unit unit) {
        this.f54863a = unit;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof c) && Intrinsics.areEqual(this.f54863a, ((c) obj).f54863a);
        }
        return true;
    }

    public final int hashCode() {
        Object obj = this.f54863a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "Success(body=" + this.f54863a + ")";
    }
}
