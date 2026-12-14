package D;

import A.AbstractC0032a;
import A0.C0076u;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f2955a;

    /* renamed from: b, reason: collision with root package name */
    public final I.c0 f2956b;

    public l0() {
        long d7 = A0.M.d(4284900966L);
        float f6 = 0;
        I.c0 c0Var = new I.c0(f6, f6, f6, f6);
        this.f2955a = d7;
        this.f2956b = c0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(l0.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.b(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        l0 l0Var = (l0) obj;
        return C0076u.c(this.f2955a, l0Var.f2955a) && Intrinsics.areEqual(this.f2956b, l0Var.f2956b);
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return this.f2956b.hashCode() + (Long.hashCode(this.f2955a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OverscrollConfiguration(glowColor=");
        AbstractC0032a.l(this.f2955a, ", drawPadding=", sb2);
        sb2.append(this.f2956b);
        sb2.append(')');
        return sb2.toString();
    }
}
