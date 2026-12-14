package sa;

import A.B;
import kotlin.jvm.internal.Intrinsics;
import q1.w;

/* loaded from: classes3.dex */
public final class b extends w {

    /* renamed from: a, reason: collision with root package name */
    public final String f54862a;

    public b(String str) {
        this.f54862a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof b) && Intrinsics.areEqual(this.f54862a, ((b) obj).f54862a);
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f54862a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return B.q(new StringBuilder("Failure(errorMessage="), this.f54862a, ")");
    }
}
