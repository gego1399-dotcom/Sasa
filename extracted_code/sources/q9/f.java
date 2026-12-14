package q9;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f extends h {

    /* renamed from: a, reason: collision with root package name */
    public final String f54332a;

    public f(String str) {
        this.f54332a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.areEqual(this.f54332a, ((f) obj).f54332a);
    }

    public final int hashCode() {
        String str = this.f54332a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return B.m("Failure(declineReason=", this.f54332a, ")");
    }
}
