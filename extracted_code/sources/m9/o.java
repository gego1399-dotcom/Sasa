package m9;

import com.checkout.components.interfaces.model.CardTypeName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class o implements q {

    /* renamed from: a, reason: collision with root package name */
    public final CardTypeName f51746a;

    public o(CardTypeName cardTypeName) {
        this.f51746a = cardTypeName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Intrinsics.areEqual(this.f51746a, ((o) obj).f51746a);
    }

    public final int hashCode() {
        CardTypeName cardTypeName = this.f51746a;
        if (cardTypeName == null) {
            return 0;
        }
        return cardTypeName.hashCode();
    }

    public final String toString() {
        return "CardTypeNotSupported(cardType=" + this.f51746a + ")";
    }
}
