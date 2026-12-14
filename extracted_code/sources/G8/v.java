package G8;

import com.checkout.components.interfaces.component.AcceptedCardSchemes;
import com.checkout.components.interfaces.component.AcceptedCardTypes;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class v implements AcceptedCardSchemes, AcceptedCardTypes {

    /* renamed from: a, reason: collision with root package name */
    public final u f5667a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f5668b;

    /* renamed from: c, reason: collision with root package name */
    public final List f5669c;

    /* renamed from: d, reason: collision with root package name */
    public final List f5670d;

    public v(u uVar, Boolean bool, List list, List list2) {
        this.f5667a = uVar;
        this.f5668b = bool;
        this.f5669c = list;
        this.f5670d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.areEqual(this.f5667a, vVar.f5667a) && Intrinsics.areEqual(this.f5668b, vVar.f5668b) && Intrinsics.areEqual(this.f5669c, vVar.f5669c) && Intrinsics.areEqual(this.f5670d, vVar.f5670d);
    }

    @Override // com.checkout.components.interfaces.component.AcceptedCardSchemes
    public final List getAcceptedCardSchemes() {
        return this.f5669c;
    }

    @Override // com.checkout.components.interfaces.component.AcceptedCardTypes
    public final List getAcceptedCardTypes() {
        return this.f5670d;
    }

    public final int hashCode() {
        u uVar = this.f5667a;
        int hashCode = (uVar == null ? 0 : uVar.hashCode()) * 31;
        Boolean bool = this.f5668b;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List list = this.f5669c;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f5670d;
        return hashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "RememberMeConfiguration(data=" + this.f5667a + ", showPayButton=" + this.f5668b + ", acceptedCardSchemes=" + this.f5669c + ", acceptedCardTypes=" + this.f5670d + ")";
    }
}
