package l8;

import Rh.C;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class g extends h {

    /* renamed from: a, reason: collision with root package name */
    public final Object f51355a;

    public g(Object obj) {
        this.f51355a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.areEqual(this.f51355a, ((g) obj).f51355a);
    }

    public final int hashCode() {
        Object obj = this.f51355a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return C.q("Success(data=", ")", this.f51355a);
    }
}
