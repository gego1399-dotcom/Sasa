package k9;

import com.checkout.components.interfaces.model.PaymentState;
import h0.O0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class q extends kotlin.jvm.internal.i implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0 f50627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0 f50628b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(O0 o02, O0 o03) {
        super(1, kotlin.jvm.internal.k.class, "rowPaymentState", "StoredCardView$rowPaymentState(Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Ljava/lang/String;)Lcom/checkout/components/interfaces/model/PaymentState;", 0);
        this.f50627a = o02;
        this.f50628b = o03;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String p02 = (String) obj;
        Intrinsics.d(p02, "p0");
        PaymentState paymentState = (PaymentState) this.f50627a.getValue();
        if ((paymentState instanceof PaymentState.Declined) && !Intrinsics.areEqual((String) this.f50628b.getValue(), p02)) {
            paymentState = null;
        }
        return paymentState == null ? PaymentState.Default.INSTANCE : paymentState;
    }
}
