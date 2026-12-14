package com.oppwa.mobile.connect.checkout.uicomponent.bankaccount.sepa;

import android.text.InputFilter;
import android.widget.EditText;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.util.InputFormatter;
import com.oppwa.mobile.connect.checkout.uicomponent.util.filter.AlphaNumericInputFilter;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.AccountHolderValidator;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.IbanValidator;
import com.oppwa.mobile.connect.checkout.uicomponent.util.view.EditTextWrapper;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.bankaccount.BankAccountPaymentParams;
import com.oppwa.mobile.connect.payment.token.a;
import java.util.Optional;
import xg.C5203a;
import xg.C5204b;

/* loaded from: classes4.dex */
public class DirectDebitSepaUiComponentContainer extends PaymentDetailsUiComponentContainer<DirectDebitSepaUiComponent> implements DirectDebitSepaUiComponentInteraction {

    /* renamed from: i, reason: collision with root package name */
    private boolean f39385i;

    /* renamed from: j, reason: collision with root package name */
    private EditTextWrapper f39386j;

    /* renamed from: k, reason: collision with root package name */
    private EditTextWrapper f39387k;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(EditText editText, String str) {
        ((DirectDebitSepaUiComponent) j()).onInputValidation(editText, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(EditText editText, String str) {
        ((DirectDebitSepaUiComponent) j()).onInputValidation(editText, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException u() {
        return new PaymentException(PaymentError.getUiComponentError("Missing account holder."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException v() {
        return new PaymentException(PaymentError.getUiComponentError("Missing iban."));
    }

    private String w() throws PaymentException {
        return (String) Optional.ofNullable(this.f39386j.getInput()).orElseThrow(new a(29));
    }

    private String x() throws PaymentException {
        return (String) Optional.ofNullable(this.f39387k.getInput()).orElseThrow(new C5204b(0));
    }

    private void y() {
        EditText accountHolderEditText = ((DirectDebitSepaUiComponent) j()).getAccountHolderEditText();
        if (this.f39386j == null) {
            this.f39386j = new EditTextWrapper(accountHolderEditText, 528384).setInputValidator(new AccountHolderValidator(requireContext(), new C5203a(this, accountHolderEditText, 0))).setMaxLength(getResources().getInteger(R.integer.accountHolderMaxLength));
        }
    }

    private void z() {
        EditText ibanEditText = ((DirectDebitSepaUiComponent) j()).getIbanEditText();
        if (this.f39387k == null) {
            this.f39387k = new EditTextWrapper(ibanEditText, 524432).setInputMask(InputFormatter.IBAN_MASK).setInputValidator(new IbanValidator(requireContext(), new C5203a(this, ibanEditText, 1)));
            ibanEditText.setFilters(new InputFilter[]{new InputFilter.AllCaps(), new AlphaNumericInputFilter(true), new InputFilter.LengthFilter(38)});
        }
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer
    public void i() {
        y();
        z();
        ((DirectDebitSepaUiComponent) j()).onUiComponentCreated(this);
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer
    public PaymentParams m() throws PaymentException {
        return BankAccountPaymentParams.createDirectDebitSepaPaymentParams(getCheckoutSettings().getCheckoutId(), w(), x(), this.f39385i);
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer
    public boolean n() {
        this.f39386j.validateInput();
        this.f39387k.validateInput();
        return this.f39386j.isInputValid() && this.f39387k.isInputValid();
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.bankaccount.sepa.DirectDebitSepaUiComponentInteraction
    public void setTokenizationEnabled(boolean z5) {
        this.f39385i = z5;
    }
}
