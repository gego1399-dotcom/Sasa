package m9;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f51729a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f51730b;

    public i(Function1 function1, Function1 function12) {
        this.f51729a = function1;
        this.f51730b = function12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.areEqual(this.f51729a, iVar.f51729a) && Intrinsics.areEqual(this.f51730b, iVar.f51730b);
    }

    public final int hashCode() {
        return this.f51730b.hashCode() + (this.f51729a.hashCode() * 31);
    }

    public final String toString() {
        return "StoredCardConsentGate(validateForSubmission=" + this.f51729a + ", isValid=" + this.f51730b + ")";
    }
}
