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

/* loaded from: classes4.dex */
public class GiropayPaymentInfoFragment extends PaymentInfoFragment {

    /* renamed from: o, reason: collision with root package name */
    private InputLayout f38919o;

    /* renamed from: p, reason: collision with root package name */
    private InputLayout f38920p;

    /* renamed from: q, reason: collision with root package name */
    private final C2711v f38921q = new C2711v(' ', InputFormatter.IBAN_MASK);

    /* renamed from: r, reason: collision with root package name */
    private int f38922r = 0;

    private void a(InputLayout inputLayout) {
        inputLayout.setHint(getString(R.string.checkout_helper_bic_bank_code));
        inputLayout.setHelperText(getString(R.string.checkout_helper_bic_bank_code));
        inputLayout.setInputValidator(C2707q.c());
        inputLayout.getEditText().setInputType(528384);
        inputLayout.getEditText().setImeOptions(6);
        inputLayout.getEditText().setContentDescription(getString(R.string.checkout_helper_bic_bank_code));
        inputLayout.getEditText().setFilters(new InputFilter[]{new C2691a(false), new InputFilter.LengthFilter(12)});
        if (this.f38922r == 1) {
            inputLayout.setGravityForRTLLanguages();
        }
    }

    private void b(InputLayout inputLayout) {
        if (!this.f39024d.isIBANRequired()) {
            inputLayout.setVisibility(8);
            return;
        }
        inputLayout.setHint(getString(R.string.checkout_helper_iban_account_number));
        inputLayout.setHelperText(getString(R.string.checkout_helper_iban_account_number));
        inputLayout.setInputValidator(C2707q.a(this.f38921q, true));
        inputLayout.getEditText().setInputType(528384);
        inputLayout.getEditText().setImeOptions(5);
        inputLayout.getEditText().setContentDescription(getString(R.string.checkout_helper_iban_account_number));
        inputLayout.getEditText().addTextChangedListener(this.f38921q);
        inputLayout.getEditText().setFilters(new InputFilter[]{new C2691a(false), new InputFilter.LengthFilter(38)});
        if (this.f38922r == 1) {
            inputLayout.setGravityForRTLLanguages();
        }
    }

    private PaymentParams e() {
        String str;
        String str2;
        String str3;
        String checkoutId = this.f39024d.getCheckoutId();
        String text = this.f38919o.getText();
        String text2 = this.f38920p.getText();
        if (!f()) {
            return null;
        }
        if (this.f39024d.isIBANRequired()) {
            str = this.f38921q.a(text);
            if (b(str)) {
                str2 = null;
            } else {
                str2 = str;
                str = null;
            }
        } else {
            str = null;
            str2 = null;
        }
        if (a(text2)) {
            str3 = text2;
            text2 = null;
        } else {
            str3 = null;
        }
        try {
            return BankAccountPaymentParams.createGiroPayPaymentParams(checkoutId, str, str2, text2, str3);
        } catch (PaymentException unused) {
            return null;
        }
    }

    private boolean f() {
        boolean z5 = !this.f39024d.isIBANRequired() || this.f38919o.validate();
        if (this.f38920p.validate()) {
            return z5;
        }
        return false;
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.opp_fragment_giropay_payment_info, viewGroup, false);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f38922r = getResources().getConfiguration().getLayoutDirection();
        this.f38919o = (InputLayout) view.findViewById(R.id.iban_input_layout);
        this.f38920p = (InputLayout) view.findViewById(R.id.bic_or_bank_code_input_layout);
        b(this.f38919o);
        a(this.f38920p);
    }

    private boolean a(String str) {
        if (BankAccountPaymentParams.isBankCodeValid(str)) {
            return true;
        }
        BankAccountPaymentParams.isBicValid(str);
        return false;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment
    public PaymentParams b() {
        return e();
    }

    private boolean b(String str) {
        if (BankAccountPaymentParams.isIbanValid(str)) {
            return true;
        }
        BankAccountPaymentParams.isAccountNumberValid(str);
        return false;
    }
}
