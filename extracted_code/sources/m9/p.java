package m9;

import com.checkout.components.ui.model.CardScheme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class p implements q {

    /* renamed from: a, reason: collision with root package name */
    public final CardScheme f51747a;

    public p(CardScheme scheme) {
        Intrinsics.d(scheme, "scheme");
        this.f51747a = scheme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && this.f51747a == ((p) obj).f51747a;
    }

    public final int hashCode() {
        return this.f51747a.hashCode();
    }

    public final String toString() {
        return "SchemeNotSupported(scheme=" + this.f51747a + ")";
    }
}
