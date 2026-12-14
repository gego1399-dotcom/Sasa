package G8;

import com.checkout.components.interfaces.model.Phone;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final String f5665a;

    /* renamed from: b, reason: collision with root package name */
    public final Phone f5666b;

    public u(String str, Phone phone) {
        this.f5665a = str;
        this.f5666b = phone;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.areEqual(this.f5665a, uVar.f5665a) && Intrinsics.areEqual(this.f5666b, uVar.f5666b);
    }

    public final int hashCode() {
        String str = this.f5665a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Phone phone = this.f5666b;
        return hashCode + (phone != null ? phone.hashCode() : 0);
    }

    public final String toString() {
        return "Data(email=" + this.f5665a + ", phone=" + this.f5666b + ")";
    }
}
