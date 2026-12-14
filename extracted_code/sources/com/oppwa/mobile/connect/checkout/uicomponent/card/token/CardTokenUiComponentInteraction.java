package com.oppwa.mobile.connect.checkout.uicomponent.card.token;

import com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentInteraction;
import com.oppwa.mobile.connect.payment.token.Card;

/* loaded from: classes4.dex */
public interface CardTokenUiComponentInteraction extends PaymentDetailsUiComponentInteraction {
    String getBrand();

    Card getCard();

    Integer[] getInstallmentOptions();

    void setNumberOfInstallments(int i10);
}
