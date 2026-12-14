package G9;

import Rh.C;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f5701a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5702b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5703c;

    public f(String str, String hint, int i10) {
        Intrinsics.d(hint, "hint");
        this.f5701a = str;
        this.f5702b = hint;
        this.f5703c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f5701a, fVar.f5701a) && Intrinsics.areEqual(this.f5702b, fVar.f5702b) && this.f5703c == fVar.f5703c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5703c) + C.e(this.f5701a.hashCode() * 31, 31, this.f5702b);
    }

    public final String toString() {
        return C.k(this.f5703c, ")", j0.f.p("Hint(merchant=", this.f5701a, ", hint=", this.f5702b, ", ordinal="));
    }
}
