package G8;

import A.B;
import com.checkout.components.interfaces.component.CardCvvTokenizeResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class m implements CardCvvTokenizeResult {

    /* renamed from: a, reason: collision with root package name */
    public final String f5613a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5614b;

    public m(String str, String str2) {
        this.f5613a = str;
        this.f5614b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual(this.f5613a, mVar.f5613a) && Intrinsics.areEqual(this.f5614b, mVar.f5614b);
    }

    public final int hashCode() {
        return this.f5614b.hashCode() + (this.f5613a.hashCode() * 31);
    }

    public final String toString() {
        return B.o("Success(token=", this.f5613a, ", expiresOn=", this.f5614b, ")");
    }
}
