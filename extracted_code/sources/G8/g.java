package G8;

import A.B;
import com.checkout.components.interfaces.component.AcceptedCardSchemes;
import com.checkout.components.interfaces.component.AcceptedCardTypes;
import com.checkout.components.interfaces.model.CardholderNamePosition;
import com.checkout.components.interfaces.model.DisplayCvvConfiguration;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class g implements AcceptedCardSchemes, AcceptedCardTypes {

    /* renamed from: a, reason: collision with root package name */
    public final CardholderNamePosition f5602a;

    /* renamed from: b, reason: collision with root package name */
    public final DisplayCvvConfiguration f5603b;

    /* renamed from: c, reason: collision with root package name */
    public final List f5604c;

    /* renamed from: d, reason: collision with root package name */
    public final List f5605d;

    /* renamed from: e, reason: collision with root package name */
    public final int f5606e;

    /* renamed from: f, reason: collision with root package name */
    public final String f5607f;

    public g(CardholderNamePosition displayCardholderName, DisplayCvvConfiguration displayCvvConfiguration, int i10) {
        displayCardholderName = (i10 & 1) != 0 ? CardholderNamePosition.TOP : displayCardholderName;
        displayCvvConfiguration = (i10 & 2) != 0 ? DisplayCvvConfiguration.SHOW : displayCvvConfiguration;
        String str = (i10 & 32) != 0 ? null : "Talabat";
        Intrinsics.d(displayCardholderName, "displayCardholderName");
        Intrinsics.d(displayCvvConfiguration, "displayCvvConfiguration");
        this.f5602a = displayCardholderName;
        this.f5603b = displayCvvConfiguration;
        this.f5604c = null;
        this.f5605d = null;
        this.f5606e = 255;
        this.f5607f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f5602a == gVar.f5602a && this.f5603b == gVar.f5603b && Intrinsics.areEqual(this.f5604c, gVar.f5604c) && Intrinsics.areEqual(this.f5605d, gVar.f5605d) && this.f5606e == gVar.f5606e && Intrinsics.areEqual(this.f5607f, gVar.f5607f);
    }

    @Override // com.checkout.components.interfaces.component.AcceptedCardSchemes
    public final List getAcceptedCardSchemes() {
        return this.f5604c;
    }

    @Override // com.checkout.components.interfaces.component.AcceptedCardTypes
    public final List getAcceptedCardTypes() {
        return this.f5605d;
    }

    public final int hashCode() {
        int hashCode = (this.f5603b.hashCode() + (this.f5602a.hashCode() * 31)) * 31;
        List list = this.f5604c;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f5605d;
        int e10 = B.e(this.f5606e, (hashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31, 31);
        String str = this.f5607f;
        return e10 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "CardConfiguration(displayCardholderName=" + this.f5602a + ", displayCvvConfiguration=" + this.f5603b + ", acceptedCardSchemes=" + this.f5604c + ", acceptedCardTypes=" + this.f5605d + ", cardholderNameMaxLength=" + this.f5606e + ", cardholderName=" + this.f5607f + ")";
    }
}
