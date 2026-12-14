package com.oppwa.mobile.connect.checkout.uicomponent.aciinstantpay;

import android.text.InputFilter;
import android.widget.EditText;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.util.filter.AlphaNumericInputFilter;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.AccountHolderValidator;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.AccountNumberValidator;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.RoutingNumberValidator;
import com.oppwa.mobile.connect.checkout.uicomponent.util.view.EditTextWrapper;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.bankaccount.BankAccountPaymentParams;
import wg.C5112a;

/* loaded from: classes4.dex */
public class AciInstantPayUiComponentContainer extends PaymentDetailsUiComponentContainer<AciInstantPayUiComponent> implements AciInstantPayUiComponentInteraction {

    /* renamed from: i, reason: collision with root package name */
    private EditTextWrapper f39382i;

    /* renamed from: j, reason: collision with root package name */
    private EditTextWrapper f39383j;

    /* renamed from: k, reason: collision with root package name */
    private EditTextWrapper f39384k;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(EditText editText, String str) {
        ((AciInstantPayUiComponent) j()).onInputValidation(editText, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(EditText editText, String str) {
        ((AciInstantPayUiComponent) j()).onInputValidation(editText, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(EditText editText, String str) {
        ((AciInstantPayUiComponent) j()).onInputValidation(editText, str);
    }

    private void u() {
        EditText accountHolderEditText = ((AciInstantPayUiComponent) j()).getAccountHolderEditText();
        if (this.f39382i == null) {
            this.f39382i = new EditTextWrapper(accountHolderEditText, 524288).setInputValidator(new AccountHolderValidator(requireContext(), new C5112a(this, accountHolderEditText, 1))).setMaxLength(getResources().getInteger(R.integer.accountHolderMaxLength));
        }
    }

    private void v() {
        EditText accountNumberEditText = ((AciInstantPayUiComponent) j()).getAccountNumberEditText();
        if (this.f39383j == null) {
            this.f39383j = new EditTextWrapper(accountNumberEditText, 524288).setInputValidator(new AccountNumberValidator(requireContext(), new C5112a(this, accountNumberEditText, 2)));
            accountNumberEditText.setFilters(new InputFilter[]{new InputFilter.AllCaps(), new AlphaNumericInputFilter(true), new InputFilter.LengthFilter(getResources().getInteger(R.integer.accountNumberMaxLength))});
        }
    }

    private void w() {
        EditText routingNumberEditText = ((AciInstantPayUiComponent) j()).getRoutingNumberEditText();
        if (this.f39384k == null) {
            this.f39384k = new EditTextWrapper(routingNumberEditText, 524288).setInputValidator(new RoutingNumberValidator(requireContext(), new C5112a(this, routingNumberEditText, 0)));
            routingNumberEditText.setFilters(new InputFilter[]{new InputFilter.AllCaps(), new AlphaNumericInputFilter(true), new InputFilter.LengthFilter(getResources().getInteger(R.integer.routingNumberMaxLength))});
        }
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer
    public void i() {
        u();
        v();
        w();
        ((AciInstantPayUiComponent) j()).onUiComponentCreated(this);
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer
    public PaymentParams m() throws PaymentException {
        return BankAccountPaymentParams.createAciInstantPayPaymentParams(getCheckoutSettings().getCheckoutId(), this.f39382i.getInput(), this.f39383j.getInput(), this.f39384k.getInput(), getCheckoutSettings().getAciInstantPayCountry());
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer
    public boolean n() {
        this.f39382i.validateInput();
        this.f39383j.validateInput();
        this.f39384k.validateInput();
        return this.f39382i.isInputValid() && this.f39383j.isInputValid() && this.f39384k.isInputValid();
    }
}
