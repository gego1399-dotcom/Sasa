package com.oppwa.mobile.connect.checkout.uicomponent;

import Ag.a;
import Ag.c;
import android.os.Bundle;
import android.view.View;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponent;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.BrandsValidation;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.token.Token;
import java.util.Optional;

/* loaded from: classes4.dex */
public abstract class PaymentDetailsUiComponentContainer<T extends UiComponent<?>> extends UiComponentContainer<T> implements PaymentDetailsUiComponentInteraction {
    public static final String ARG_BRANDS_VALIDATION = "brandsValidation";
    public static final String ARG_PAYMENT_BRAND = "paymentBrand";
    public static final String ARG_PAYMENT_TOKEN = "paymentToken";
    public static final String ARG_SKIP_PAYMENT_METHOD_SELECTION = "skipPaymentMethodSelection";
    public static final String RESULT_PAYMENT_PARAMS = "paymentParams";
    public static final String RESULT_TOKENIZED = "tokenized";

    /* renamed from: e, reason: collision with root package name */
    protected boolean f39373e;

    /* renamed from: f, reason: collision with root package name */
    private BrandsValidation f39374f;

    /* renamed from: g, reason: collision with root package name */
    private String f39375g;

    /* renamed from: h, reason: collision with root package name */
    private Token f39376h;

    public static String getRequestKey() {
        return PaymentDetailsUiComponentContainer.class.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException o() {
        return new IllegalStateException("Missing brands validation.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException p() {
        return new IllegalStateException("Missing payment brand.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException q() {
        return new IllegalStateException("Missing payment token.");
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentInteraction
    public void closeCheckout() {
        l();
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentInteraction
    public boolean isRegistrationOnly() {
        String endpoint = getCheckoutInfo().getEndpoint();
        return CheckoutConstants.ENDPOINT_REGISTRATION.equals(endpoint) || CheckoutConstants.ENDPOINT_OMNITOKEN.equals(endpoint);
    }

    public abstract PaymentParams m() throws PaymentException;

    public abstract boolean n();

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f39374f = (BrandsValidation) requireArguments().getParcelable("brandsValidation");
        Token token = (Token) requireArguments().getParcelable(ARG_PAYMENT_TOKEN);
        this.f39376h = token;
        this.f39375g = (String) Optional.ofNullable(token).map(new a(21)).orElse(requireArguments().getString(ARG_PAYMENT_BRAND));
        this.f39373e = requireArguments().getBoolean(ARG_SKIP_PAYMENT_METHOD_SELECTION);
    }

    public BrandsValidation r() {
        return (BrandsValidation) Optional.ofNullable(this.f39374f).orElseThrow(new c(16));
    }

    public String s() {
        return (String) Optional.ofNullable(this.f39375g).orElseThrow(new c(14));
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentInteraction
    public boolean shouldSkipPaymentMethodSelection() {
        return this.f39373e;
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentInteraction
    public void submitPaymentDetails() {
        if (n()) {
            Bundle bundle = new Bundle();
            try {
                bundle.putParcelable(RESULT_PAYMENT_PARAMS, m());
                Optional.ofNullable(this.f39376h).ifPresent(new com.oppwa.mobile.connect.checkout.dialog.fragment.card.a(bundle, 1));
            } catch (PaymentException e10) {
                bundle.putParcelable(UiComponentContainer.RESULT_ERROR, e10.getError());
            }
            a(getRequestKey(), bundle);
        }
    }

    public Token t() {
        return (Token) Optional.ofNullable(this.f39376h).orElseThrow(new c(15));
    }
}
