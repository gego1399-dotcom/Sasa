package com.checkout.components.interfaces.component;

import G8.b;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.error.CheckoutError;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bç\u0080\u0001\u0018\u0000 \t2\u00020\u0001:\u0001\nJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/checkout/components/interfaces/component/ApmErrorHandler;", "", "Lcom/checkout/components/interfaces/api/PaymentMethodComponent;", "component", "Lcom/checkout/components/interfaces/error/CheckoutError;", UiComponentContainer.RESULT_ERROR, "", "onError", "(Lcom/checkout/components/interfaces/api/PaymentMethodComponent;Lcom/checkout/components/interfaces/error/CheckoutError;)V", "Companion", "G8/b", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface ApmErrorHandler {
    public static final b Companion = b.f5595a;

    void onError(PaymentMethodComponent component, CheckoutError error);
}
