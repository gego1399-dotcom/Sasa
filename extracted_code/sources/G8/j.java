package G8;

import com.checkout.components.interfaces.component.StandaloneComponentOption;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class j implements StandaloneComponentOption {

    /* renamed from: a, reason: collision with root package name */
    public final h f5610a;

    public j(h hVar, int i10) {
        this.f5610a = (i10 & 2) != 0 ? new h(null, 3) : hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            return Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f5610a, ((j) obj).f5610a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5610a.hashCode();
    }

    public final String toString() {
        return "CardCvvConfiguration(cardCvvLength=null, callback=" + this.f5610a + ")";
    }
}
