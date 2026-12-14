package A7;

import A.B;
import com.checkout.components.card.operations.tokenisation.network.model.TokenRequest;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final TokenRequest f684a;

    /* renamed from: b, reason: collision with root package name */
    public final Function0 f685b;

    /* renamed from: c, reason: collision with root package name */
    public final Function0 f686c;

    /* renamed from: d, reason: collision with root package name */
    public final Function0 f687d;

    /* renamed from: e, reason: collision with root package name */
    public final String f688e;

    public a(TokenRequest tokenRequest, Function0 function0, Function0 function02, Function0 function03, String str) {
        this.f684a = tokenRequest;
        this.f685b = function0;
        this.f686c = function02;
        this.f687d = function03;
        this.f688e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f684a, aVar.f684a) && Intrinsics.areEqual(this.f685b, aVar.f685b) && Intrinsics.areEqual(this.f686c, aVar.f686c) && Intrinsics.areEqual(this.f687d, aVar.f687d) && Intrinsics.areEqual(this.f688e, aVar.f688e);
    }

    public final int hashCode() {
        int hashCode = (this.f687d.hashCode() + ((this.f686c.hashCode() + ((this.f685b.hashCode() + (this.f684a.hashCode() * 31)) * 31)) * 31)) * 31;
        String str = this.f688e;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CardTokenRequest(tokenRequest=");
        sb2.append(this.f684a);
        sb2.append(", onSuccess=");
        sb2.append(this.f685b);
        sb2.append(", onFailure=");
        sb2.append(this.f686c);
        sb2.append(", onRejectedByMerchant=");
        sb2.append(this.f687d);
        sb2.append(", rememberMeJWTToken=");
        return B.q(sb2, this.f688e, ")");
    }
}
