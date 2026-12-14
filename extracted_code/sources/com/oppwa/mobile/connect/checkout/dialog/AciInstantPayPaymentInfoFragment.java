package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.databinding.OppFragmentAciInstantpayPaymentInfoBinding;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.bankaccount.BankAccountPaymentParams;

/* loaded from: classes4.dex */
public class AciInstantPayPaymentInfoFragment extends PaymentInfoFragment {

    /* renamed from: o, reason: collision with root package name */
    private final C2711v f38786o = new C2711v(' ', null);

    /* renamed from: p, reason: collision with root package name */
    private OppFragmentAciInstantpayPaymentInfoBinding f38787p;

    private void e() {
        this.f38787p.accountHolderInputLayout.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(R.integer.accountHolderMaxLength))});
        this.f38787p.accountHolderInputLayout.getEditText().setInputType(524288);
        this.f38787p.accountHolderInputLayout.getEditText().setContentDescription(getString(R.string.checkout_layout_hint_direct_debit_sepa_account_holder));
        this.f38787p.accountHolderInputLayout.getEditText().setImeOptions(5);
        this.f38787p.accountHolderInputLayout.setInputValidator(C2707q.b());
    }

    private void f() {
        InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(getResources().getInteger(R.integer.accountNumberMaxLength))};
        this.f38787p.accountNumberInputLayout.getEditText().setContentDescription(getString(R.string.checkout_layout_hint_account_number));
        this.f38787p.accountNumberInputLayout.getEditText().setInputType(524288);
        this.f38787p.accountNumberInputLayout.getEditText().setImeOptions(5);
        this.f38787p.accountNumberInputLayout.getEditText().setFilters(inputFilterArr);
        this.f38787p.accountNumberInputLayout.setInputValidator(C2707q.a(this.f38786o, true));
    }

    private void g() {
        this.f38787p.accountHolderInputLayout.setHint(getString(R.string.checkout_layout_hint_direct_debit_sepa_account_holder));
        this.f38787p.accountNumberInputLayout.setHint(getString(R.string.checkout_layout_hint_account_number));
        this.f38787p.routingNumberInputLayout.setHint(getString(R.string.checkout_layout_hint_routing_number));
    }

    private void h() {
        this.f38787p.routingNumberInputLayout.getEditText().setContentDescription(getString(R.string.checkout_layout_hint_routing_number));
        this.f38787p.routingNumberInputLayout.getEditText().setImeOptions(6);
        this.f38787p.routingNumberInputLayout.setInputValidator(C2707q.h());
    }

    private boolean i() {
        boolean validate = this.f38787p.accountHolderInputLayout.validate();
        if (!this.f38787p.accountNumberInputLayout.validate()) {
            validate = false;
        }
        if (this.f38787p.routingNumberInputLayout.validate()) {
            return validate;
        }
        return false;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment
    public PaymentParams b() {
        if (!i()) {
            return null;
        }
        try {
            return BankAccountPaymentParams.createAciInstantPayPaymentParams(this.f39024d.getCheckoutId(), this.f38787p.accountHolderInputLayout.getText(), this.f38787p.accountNumberInputLayout.getText(), this.f38787p.routingNumberInputLayout.getText(), this.f39024d.getAciInstantPayCountry());
        } catch (PaymentException unused) {
            return null;
        }
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        OppFragmentAciInstantpayPaymentInfoBinding inflate = OppFragmentAciInstantpayPaymentInfoBinding.inflate(layoutInflater, viewGroup, false);
        this.f38787p = inflate;
        return inflate.getRoot();
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onStart() {
        super.onStart();
        g();
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        e();
        f();
        h();
    }
}
