package G8;

import com.checkout.components.interfaces.component.CardCvvTokenizeResult;
import com.checkout.components.interfaces.error.CheckoutError;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class l implements CardCvvTokenizeResult {

    /* renamed from: a, reason: collision with root package name */
    public final CheckoutError f5612a;

    public l(CheckoutError checkoutError) {
        this.f5612a = checkoutError;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Intrinsics.areEqual(this.f5612a, ((l) obj).f5612a);
    }

    public final int hashCode() {
        return this.f5612a.hashCode();
    }

    public final String toString() {
        return "Failure(error=" + this.f5612a + ")";
    }
}
