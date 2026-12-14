package s7;

import A.B;
import h1.AbstractC3533l;

/* renamed from: s7.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4788e {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f54828a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f54829b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f54830c;

    public C4788e(boolean z5, boolean z6, boolean z10) {
        this.f54828a = z5;
        this.f54829b = z6;
        this.f54830c = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4788e)) {
            return false;
        }
        C4788e c4788e = (C4788e) obj;
        return this.f54828a == c4788e.f54828a && this.f54829b == c4788e.f54829b && this.f54830c == c4788e.f54830c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f54830c) + B.h(Boolean.hashCode(this.f54828a) * 31, 31, this.f54829b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DerivedCardInputState(hasSchemeChoices=");
        sb2.append(this.f54828a);
        sb2.append(", shouldShowInfoRow=");
        sb2.append(this.f54829b);
        sb2.append(", hasMinimumSchemes=");
        return AbstractC3533l.l(sb2, this.f54830c, ")");
    }
}
