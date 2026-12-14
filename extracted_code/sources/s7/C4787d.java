package s7;

import A.B;
import com.checkout.components.ui.model.CardScheme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: s7.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4787d {

    /* renamed from: a, reason: collision with root package name */
    public final String f54824a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f54825b;

    /* renamed from: c, reason: collision with root package name */
    public final CardScheme f54826c;

    /* renamed from: d, reason: collision with root package name */
    public final CardScheme f54827d;

    public C4787d(String cardNumber, boolean z5, CardScheme cardScheme, CardScheme cardScheme2) {
        Intrinsics.d(cardNumber, "cardNumber");
        this.f54824a = cardNumber;
        this.f54825b = z5;
        this.f54826c = cardScheme;
        this.f54827d = cardScheme2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4787d)) {
            return false;
        }
        C4787d c4787d = (C4787d) obj;
        return Intrinsics.areEqual(this.f54824a, c4787d.f54824a) && this.f54825b == c4787d.f54825b && this.f54826c == c4787d.f54826c && this.f54827d == c4787d.f54827d;
    }

    public final int hashCode() {
        int h6 = B.h(this.f54824a.hashCode() * 31, 31, this.f54825b);
        CardScheme cardScheme = this.f54826c;
        int hashCode = (h6 + (cardScheme == null ? 0 : cardScheme.hashCode())) * 31;
        CardScheme cardScheme2 = this.f54827d;
        return hashCode + (cardScheme2 != null ? cardScheme2.hashCode() : 0);
    }

    public final String toString() {
        return "CardNumberValidationRequest(cardNumber=" + this.f54824a + ", isValidatePartialCardNumber=" + this.f54825b + ", metadataScheme=" + this.f54826c + ", metadataSchemeLocal=" + this.f54827d + ")";
    }
}
