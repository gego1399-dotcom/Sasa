package m9;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class n implements q {

    /* renamed from: a, reason: collision with root package name */
    public final String f51745a;

    public n(String str) {
        this.f51745a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && Intrinsics.areEqual(this.f51745a, ((n) obj).f51745a);
    }

    public final int hashCode() {
        String str = this.f51745a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return B.m("BinRejected(message=", this.f51745a, ")");
    }
}
