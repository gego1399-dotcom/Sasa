package G8;

import com.checkout.components.interfaces.component.PaymentButtonAction;
import h1.AbstractC3533l;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f5635a;

    /* renamed from: b, reason: collision with root package name */
    public final o f5636b;

    /* renamed from: c, reason: collision with root package name */
    public final PaymentButtonAction f5637c;

    /* renamed from: d, reason: collision with root package name */
    public final v f5638d;

    /* renamed from: e, reason: collision with root package name */
    public final g f5639e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f5640f;

    /* renamed from: g, reason: collision with root package name */
    public final w f5641g;

    public p(g gVar, int i10) {
        Boolean bool = (i10 & 1) != 0 ? Boolean.TRUE : Boolean.FALSE;
        PaymentButtonAction paymentButtonAction = PaymentButtonAction.PAYMENT;
        gVar = (i10 & 64) != 0 ? null : gVar;
        Intrinsics.d(paymentButtonAction, "paymentButtonAction");
        kotlin.collections.t paymentMethodConfiguration = kotlin.collections.t.f50853a;
        Intrinsics.d(paymentMethodConfiguration, "paymentMethodConfiguration");
        this.f5635a = bool;
        this.f5636b = null;
        this.f5637c = paymentButtonAction;
        this.f5638d = null;
        this.f5639e = gVar;
        this.f5640f = paymentMethodConfiguration;
        this.f5641g = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.areEqual(this.f5635a, pVar.f5635a) && Intrinsics.areEqual(this.f5636b, pVar.f5636b) && this.f5637c == pVar.f5637c && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f5638d, pVar.f5638d) && Intrinsics.areEqual(this.f5639e, pVar.f5639e) && Intrinsics.areEqual(this.f5640f, pVar.f5640f) && Intrinsics.areEqual(this.f5641g, pVar.f5641g);
    }

    public final int hashCode() {
        Boolean bool = this.f5635a;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        o oVar = this.f5636b;
        int hashCode2 = (this.f5637c.hashCode() + ((hashCode + (oVar == null ? 0 : oVar.hashCode())) * 31)) * 29791;
        v vVar = this.f5638d;
        int hashCode3 = (hashCode2 + (vVar == null ? 0 : vVar.hashCode())) * 31;
        g gVar = this.f5639e;
        int j10 = AbstractC3533l.j((hashCode3 + (gVar == null ? 0 : gVar.hashCode())) * 31, 31, this.f5640f);
        w wVar = this.f5641g;
        return j10 + (wVar != null ? wVar.hashCode() : 0);
    }

    public final String toString() {
        return "ComponentOption(showPayButton=" + this.f5635a + ", callback=" + this.f5636b + ", paymentButtonAction=" + this.f5637c + ", googlePayConfiguration=null, addressConfiguration=null, rememberMeConfiguration=" + this.f5638d + ", cardConfiguration=" + this.f5639e + ", paymentMethodConfiguration=" + this.f5640f + ", storedCardConfiguration=" + this.f5641g + ")";
    }
}
