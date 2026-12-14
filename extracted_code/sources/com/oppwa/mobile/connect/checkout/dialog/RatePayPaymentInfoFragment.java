package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.ratepay.RatePayPaymentParams;

/* loaded from: classes4.dex */
public class RatePayPaymentInfoFragment extends PaymentInfoFragment {

    /* renamed from: o, reason: collision with root package name */
    private DateOfBirthInputLayout f39045o;

    private void d(View view) {
        this.f39045o = (DateOfBirthInputLayout) view.findViewById(R.id.date_of_birth_input_layout);
        f();
    }

    private PaymentParams e() {
        if (this.f39045o.validate() && this.f39045o.getDateOfBirth() != null) {
            try {
                return new RatePayPaymentParams(this.f39024d.getCheckoutId(), this.f39045o.getDateOfBirth());
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private void f() {
        this.f39045o.setHint(getString(R.string.checkout_layout_hint_date_of_birth));
        this.f39045o.getEditText().setContentDescription(getString(R.string.checkout_layout_hint_date_of_birth));
        this.f39045o.setHelperText(getString(R.string.checkout_helper_birth_date));
        this.f39045o.getEditText().setImeOptions(6);
        this.f39045o.setInputValidator();
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment
    public PaymentParams b() {
        return e();
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.opp_fragment_ratepay_payment_info, viewGroup, false);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        d(view);
    }
}
