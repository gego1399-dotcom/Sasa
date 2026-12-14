package com.oppwa.mobile.connect.checkout.uicomponent.card.token;

import Ag.a;
import Ag.b;
import Ag.c;
import android.widget.EditText;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSkipCVVMode;
import com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.CardSecurityCodeValidator;
import com.oppwa.mobile.connect.checkout.uicomponent.util.view.CardSecurityCodeEditTextWrapper;
import com.oppwa.mobile.connect.checkout.uicomponent.util.view.EditTextWrapper;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.CVVMode;
import com.oppwa.mobile.connect.payment.CardBrandInfo;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.token.Card;
import com.oppwa.mobile.connect.payment.token.TokenPaymentParams;
import java.util.Optional;

/* loaded from: classes4.dex */
public class CardTokenUiComponentContainer extends PaymentDetailsUiComponentContainer<CardTokenUiComponent> implements CardTokenUiComponentInteraction {

    /* renamed from: i, reason: collision with root package name */
    private EditTextWrapper f39407i;

    /* renamed from: j, reason: collision with root package name */
    private Integer f39408j;

    private void a(CardBrandInfo cardBrandInfo) {
        EditText cardSecurityCodeEditText = ((CardTokenUiComponent) j()).getCardSecurityCodeEditText();
        CheckoutSkipCVVMode skipCVVMode = getCheckoutSettings().getSkipCVVMode();
        if (a(cardBrandInfo, skipCVVMode)) {
            this.f39407i = new CardSecurityCodeEditTextWrapper(cardSecurityCodeEditText).setInputValidator(new CardSecurityCodeValidator(requireContext(), new b(0, this, cardSecurityCodeEditText), cardBrandInfo.getCvvLength(), cardBrandInfo.getCvvMode() == CVVMode.OPTIONAL && (skipCVVMode == CheckoutSkipCVVMode.ALWAYS || skipCVVMode == CheckoutSkipCVVMode.FOR_STORED_CARDS)));
        } else {
            ((CardTokenUiComponent) j()).onViewVisibilityChange(cardSecurityCodeEditText, 8);
        }
    }

    private String u() {
        return (String) Optional.ofNullable(this.f39407i).map(new a(1)).orElse(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException v() {
        return new IllegalStateException("Missing card token.");
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.card.token.CardTokenUiComponentInteraction
    public String getBrand() {
        return s();
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.card.token.CardTokenUiComponentInteraction
    public Card getCard() {
        return (Card) Optional.ofNullable(t().getCard()).orElseThrow(new c(0));
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.card.token.CardTokenUiComponentInteraction
    public Integer[] getInstallmentOptions() {
        return getCheckoutSettings().getInstallmentOptions();
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer
    public void i() {
        a(r().getCardBrandInfo(s()));
        ((CardTokenUiComponent) j()).onUiComponentCreated(this);
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer
    public PaymentParams m() throws PaymentException {
        TokenPaymentParams tokenPaymentParams = new TokenPaymentParams(getCheckoutSettings().getCheckoutId(), t().getTokenId(), s(), u());
        if (getCheckoutSettings().isInstallmentEnabled()) {
            tokenPaymentParams.setNumberOfInstallments(this.f39408j);
        }
        return tokenPaymentParams;
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer
    public boolean n() {
        return ((Boolean) Optional.ofNullable(this.f39407i).map(new a(0)).orElse(Boolean.TRUE)).booleanValue();
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.card.token.CardTokenUiComponentInteraction
    public void setNumberOfInstallments(int i10) {
        this.f39408j = Integer.valueOf(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(EditText editText, String str) {
        ((CardTokenUiComponent) j()).onInputValidation(editText, str);
    }

    private boolean a(CardBrandInfo cardBrandInfo, CheckoutSkipCVVMode checkoutSkipCVVMode) {
        if (checkoutSkipCVVMode == CheckoutSkipCVVMode.NEVER) {
            return cardBrandInfo.getCvvMode() == CVVMode.REQUIRED || cardBrandInfo.getCvvMode() == CVVMode.OPTIONAL;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(EditTextWrapper editTextWrapper) {
        editTextWrapper.validateInput();
        return Boolean.valueOf(editTextWrapper.isInputValid());
    }
}
