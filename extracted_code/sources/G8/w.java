package G8;

import A.B;
import com.checkout.components.interfaces.component.AcceptedCardSchemes;
import com.checkout.components.interfaces.component.AcceptedCardTypes;
import com.checkout.components.interfaces.model.StoredCardDisplayMode;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class w implements AcceptedCardSchemes, AcceptedCardTypes {

    /* renamed from: a, reason: collision with root package name */
    public final StoredCardDisplayMode f5671a;

    public w() {
        StoredCardDisplayMode displayMode = StoredCardDisplayMode.DEFAULT_ONLY;
        Intrinsics.d(displayMode, "displayMode");
        this.f5671a = displayMode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && this.f5671a == ((w) obj).f5671a && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(null, null);
    }

    @Override // com.checkout.components.interfaces.component.AcceptedCardSchemes
    public final List getAcceptedCardSchemes() {
        return null;
    }

    @Override // com.checkout.components.interfaces.component.AcceptedCardTypes
    public final List getAcceptedCardTypes() {
        return null;
    }

    public final int hashCode() {
        return B.h(this.f5671a.hashCode() * 31, 961, false);
    }

    public final String toString() {
        return "StoredCardConfiguration(displayMode=" + this.f5671a + ", captureCardCvv=false, acceptedCardSchemes=null, acceptedCardTypes=null)";
    }
}
