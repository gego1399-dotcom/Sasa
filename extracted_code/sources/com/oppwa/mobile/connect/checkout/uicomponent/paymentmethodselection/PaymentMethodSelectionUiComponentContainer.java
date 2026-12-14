package com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection;

import Ag.c;
import android.os.Bundle;
import android.view.View;
import com.oppwa.mobile.connect.checkout.meta.PaymentMethod;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import com.oppwa.mobile.connect.exception.PaymentError;
import java.util.Optional;

/* loaded from: classes4.dex */
public class PaymentMethodSelectionUiComponentContainer extends UiComponentContainer<PaymentMethodSelectionUiComponent> implements PaymentMethodSelectionUiComponentInteraction {
    public static final String ARG_PAYMENT_METHODS = "paymentMethods";
    public static final String RESULT_PAYMENT_METHOD = "paymentMethod";

    /* renamed from: e, reason: collision with root package name */
    private PaymentMethod[] f39413e;

    public static String getRequestKey() {
        return PaymentMethodSelectionUiComponentContainer.class.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException m() {
        return new IllegalStateException("Missing payment methods.");
    }

    private PaymentMethod[] n() {
        return (PaymentMethod[]) Optional.ofNullable(this.f39413e).orElseThrow(new c(1));
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentInteraction
    public void closeCheckout() {
        l();
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentInteraction
    public PaymentMethod[] getPaymentMethods() {
        return n();
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer
    public void i() {
        if (this.f39413e == null) {
            a(PaymentError.getUiComponentError("Missing payment methods."));
        } else {
            j().onUiComponentCreated(this);
        }
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentInteraction
    public void onPaymentMethodSelected(PaymentMethod paymentMethod) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(RESULT_PAYMENT_METHOD, paymentMethod);
        a(getRequestKey(), bundle);
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f39413e = (PaymentMethod[]) requireArguments().getParcelableArray(ARG_PAYMENT_METHODS);
    }
}
