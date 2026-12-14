package com.checkout.components.interfaces.api;

import G8.p;
import com.checkout.components.interfaces.localisation.Locale;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.PaymentMethodName;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Lcom/checkout/components/interfaces/api/CheckoutComponents;", "Lcom/checkout/components/interfaces/api/StandaloneComponentFactory;", "Lcom/checkout/components/interfaces/model/ComponentName$Flow;", "componentName", "LG8/p;", "specificOptions", "Lcom/checkout/components/interfaces/api/PaymentMethodComponent;", "create", "(Lcom/checkout/components/interfaces/model/ComponentName$Flow;LG8/p;)Lcom/checkout/components/interfaces/api/PaymentMethodComponent;", "Lcom/checkout/components/interfaces/model/PaymentMethodName;", "(Lcom/checkout/components/interfaces/model/PaymentMethodName;LG8/p;)Lcom/checkout/components/interfaces/api/PaymentMethodComponent;", "", "resultCode", "", "paymentData", "", "handleActivityResult", "(ILjava/lang/String;)V", "Lcom/checkout/components/interfaces/localisation/Locale;", "getComponentLocale", "()Lcom/checkout/components/interfaces/localisation/Locale;", "componentLocale", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface CheckoutComponents extends StandaloneComponentFactory {
    static /* synthetic */ PaymentMethodComponent create$default(CheckoutComponents checkoutComponents, ComponentName.Flow flow, p pVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
        }
        if ((i10 & 2) != 0) {
            pVar = null;
        }
        return checkoutComponents.create(flow, pVar);
    }

    PaymentMethodComponent create(ComponentName.Flow componentName, p specificOptions);

    PaymentMethodComponent create(PaymentMethodName componentName, p specificOptions);

    Locale getComponentLocale();

    void handleActivityResult(int resultCode, String paymentData);

    static /* synthetic */ PaymentMethodComponent create$default(CheckoutComponents checkoutComponents, PaymentMethodName paymentMethodName, p pVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
        }
        if ((i10 & 2) != 0) {
            pVar = null;
        }
        return checkoutComponents.create(paymentMethodName, pVar);
    }
}
