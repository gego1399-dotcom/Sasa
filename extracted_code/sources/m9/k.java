package m9;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Function2 f51733a;

    /* renamed from: b, reason: collision with root package name */
    public final Function2 f51734b;

    public k(Function2 function2, Function2 function22) {
        this.f51733a = function2;
        this.f51734b = function22;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.areEqual(this.f51733a, kVar.f51733a) && Intrinsics.areEqual(this.f51734b, kVar.f51734b);
    }

    public final int hashCode() {
        Function2 function2 = this.f51733a;
        int hashCode = (function2 == null ? 0 : function2.hashCode()) * 31;
        Function2 function22 = this.f51734b;
        return hashCode + (function22 != null ? function22.hashCode() : 0);
    }

    public final String toString() {
        return "StoredCardConsentSlots(abovePayButton=" + this.f51733a + ", belowPayButton=" + this.f51734b + ")";
    }
}
