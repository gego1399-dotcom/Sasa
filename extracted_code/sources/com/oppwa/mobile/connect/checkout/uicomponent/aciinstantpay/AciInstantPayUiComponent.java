package com.oppwa.mobile.connect.checkout.uicomponent.aciinstantpay;

import android.widget.EditText;
import com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponent;

/* loaded from: classes4.dex */
public interface AciInstantPayUiComponent extends PaymentDetailsUiComponent<AciInstantPayUiComponentInteraction> {
    EditText getAccountHolderEditText();

    EditText getAccountNumberEditText();

    EditText getRoutingNumberEditText();
}
