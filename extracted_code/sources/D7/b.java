package D7;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f3405a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3406b;

    public b(String month, String year) {
        Intrinsics.d(month, "month");
        Intrinsics.d(year, "year");
        this.f3405a = month;
        this.f3406b = year;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f3405a, bVar.f3405a) && Intrinsics.areEqual(this.f3406b, bVar.f3406b);
    }

    public final int hashCode() {
        return this.f3406b.hashCode() + (this.f3405a.hashCode() * 31);
    }

    public final String toString() {
        return B.o("ExpiryDateValidationRequest(month=", this.f3405a, ", year=", this.f3406b, ")");
    }
}
