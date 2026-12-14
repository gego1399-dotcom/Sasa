package G8;

import A.B;
import com.checkout.components.interfaces.component.ApmPaymentContextResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e implements ApmPaymentContextResult {

    /* renamed from: a, reason: collision with root package name */
    public final String f5599a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5600b;

    public e(String contextId, String str) {
        Intrinsics.d(contextId, "contextId");
        this.f5599a = contextId;
        this.f5600b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.f5599a, eVar.f5599a) && Intrinsics.areEqual(this.f5600b, eVar.f5600b);
    }

    public final int hashCode() {
        int hashCode = this.f5599a.hashCode() * 31;
        String str = this.f5600b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return B.o("Success(contextId=", this.f5599a, ", clientToken=", this.f5600b, ")");
    }
}
