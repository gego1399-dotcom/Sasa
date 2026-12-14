package R8;

import Rh.C;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class n extends o {

    /* renamed from: a, reason: collision with root package name */
    public final Object f13805a;

    public n(Object obj) {
        this.f13805a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && Intrinsics.areEqual(this.f13805a, ((n) obj).f13805a);
    }

    public final int hashCode() {
        Object obj = this.f13805a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return C.q("Success(data=", ")", this.f13805a);
    }
}
