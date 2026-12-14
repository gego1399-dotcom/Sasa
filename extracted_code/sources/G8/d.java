package G8;

import A.B;
import com.checkout.components.interfaces.component.ApmPaymentContextResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class d implements ApmPaymentContextResult {

    /* renamed from: a, reason: collision with root package name */
    public final String f5597a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5598b;

    public d(String str, String str2) {
        this.f5597a = str;
        this.f5598b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f5597a, dVar.f5597a) && Intrinsics.areEqual(this.f5598b, dVar.f5598b);
    }

    public final int hashCode() {
        int hashCode = this.f5597a.hashCode() * 31;
        String str = this.f5598b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return B.o("Failure(declineMessage=", this.f5597a, ", declineReason=", this.f5598b, ")");
    }
}
