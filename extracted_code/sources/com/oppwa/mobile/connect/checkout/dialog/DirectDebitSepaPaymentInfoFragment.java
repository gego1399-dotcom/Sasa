package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.uicomponent.util.InputFormatter;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.bankaccount.BankAccountPaymentParams;
import com.oppwa.mobile.connect.payment.token.TokenPaymentParams;

/* loaded from: classes4.dex */
public class DirectDebitSepaPaymentInfoFragment extends PaymentInfoFragmentWithTokenization {

    /* renamed from: p, reason: collision with root package name */
    private InputLayout f38895p;

    /* renamed from: q, reason: collision with root package name */
    private InputLayout f38896q;

    /* renamed from: r, reason: collision with root package name */
    private final C2711v f38897r = new C2711v(' ', InputFormatter.IBAN_MASK);

    /* renamed from: s, reason: collision with root package name */
    private int f38898s = 0;

    private PaymentParams g() {
        String checkoutId = this.f39024d.getCheckoutId();
        String text = this.f38895p.getText();
        String text2 = this.f38896q.getText();
        if (!m()) {
            return null;
        }
        try {
            return BankAccountPaymentParams.createDirectDebitSepaPaymentParams(checkoutId, text, this.f38897r.a(text2), f());
        } catch (PaymentException unused) {
            return null;
        }
    }

    private PaymentParams h() {
        try {
            return new TokenPaymentParams(this.f39024d.getCheckoutId(), this.f39028h.getTokenId(), this.f39027g);
        } catch (PaymentException unused) {
            return null;
        }
    }

    private void i() {
        this.f38895p.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(R.integer.accountHolderMaxLength))});
        this.f38895p.getEditText().setInputType(528384);
        this.f38895p.setHint(getString(R.string.checkout_layout_hint_direct_debit_sepa_account_holder));
        this.f38895p.getEditText().setContentDescription(getString(R.string.checkout_layout_hint_direct_debit_sepa_account_holder));
        this.f38895p.getEditText().setImeOptions(5);
        this.f38895p.setInputValidator(C2707q.b());
    }

    private void j() {
        this.f38896q.getEditText().setFilters(new InputFilter[]{new InputFilter.AllCaps(), new C2691a(false), new InputFilter.LengthFilter(38)});
        this.f38896q.getEditText().setInputType(524432);
        this.f38896q.setHint(getString(R.string.checkout_layout_hint_direct_debit_sepa_iban));
        this.f38896q.getEditText().setContentDescription(getString(R.string.checkout_layout_hint_direct_debit_sepa_iban));
        this.f38896q.setHelperText(getString(R.string.checkout_helper_iban));
        this.f38896q.getEditText().setImeOptions(6);
        this.f38896q.setInputValidator(C2707q.a(this.f38897r, false));
        if (this.f38898s == 1) {
            this.f38896q.setGravityForRTLLanguages();
        }
        this.f38896q.getEditText().addTextChangedListener(this.f38897r);
    }

    private void k() {
        this.f38895p.setNotEditableText(this.f39028h.getBankAccount().getHolder());
        this.f38895p.setHint(getString(R.string.checkout_layout_hint_direct_debit_sepa_account_holder));
    }

    private void l() {
        this.f38896q.getEditText().addTextChangedListener(this.f38897r);
        this.f38896q.setNotEditableText(this.f39028h.getBankAccount().getIban());
        this.f38896q.setHint(getString(R.string.checkout_layout_hint_direct_debit_sepa_iban));
    }

    private boolean m() {
        boolean validate = this.f38895p.validate();
        if (this.f38896q.validate()) {
            return validate;
        }
        return false;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment
    public PaymentParams b() {
        return this.f39028h == null ? g() : h();
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.opp_fragment_direct_debit_sepa_payment_info, viewGroup, false);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragmentWithTokenization, com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f38898s = getResources().getConfiguration().getLayoutDirection();
        this.f38895p = (InputLayout) view.findViewById(R.id.holder_input_layout);
        this.f38896q = (InputLayout) view.findViewById(R.id.iban_input_layout);
        if (this.f39028h == null) {
            i();
            j();
        } else {
            k();
            l();
        }
    }
}
