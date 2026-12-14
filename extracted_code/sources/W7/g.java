package W7;

import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.google.android.gms.internal.auth.AbstractC2093y;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class g implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17639a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f17640b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G8.o f17641c;

    public /* synthetic */ g(k kVar, G8.o oVar, int i10) {
        this.f17639a = i10;
        this.f17640b = kVar;
        this.f17641c = oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function2 function2;
        Function2 function22;
        PaymentMethodComponent l10;
        Function2 function23;
        CheckoutError error = (CheckoutError) obj;
        switch (this.f17639a) {
            case 0:
                Intrinsics.d(error, "error");
                k9.b l11 = this.f17640b.l();
                if (l11 != null && (function2 = this.f17641c.f5630e) != null) {
                    function2.invoke(l11, error);
                }
                break;
            case 1:
                Intrinsics.d(error, "error");
                k9.b l12 = this.f17640b.l();
                if (l12 != null && (function22 = this.f17641c.f5630e) != null) {
                    function22.invoke(l12, AbstractC2093y.E(error, l12.f50562i));
                }
                break;
            default:
                Intrinsics.d(error, "error");
                k kVar = this.f17640b;
                boolean r5 = kVar.r();
                LinkedHashMap linkedHashMap = kVar.f17649B;
                if (r5) {
                    l10 = kVar.l();
                    if (l10 == null) {
                        l10 = (PaymentMethodComponent) linkedHashMap.get(PaymentMethodName.INSTANCE.getCard());
                    }
                } else {
                    PaymentMethodComponent paymentMethodComponent = (PaymentMethodComponent) linkedHashMap.get(PaymentMethodName.INSTANCE.getCard());
                    l10 = paymentMethodComponent == null ? kVar.l() : paymentMethodComponent;
                }
                if (l10 != null && (function23 = this.f17641c.f5630e) != null) {
                    function23.invoke(l10, AbstractC2093y.E(error, l10.getName()));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
