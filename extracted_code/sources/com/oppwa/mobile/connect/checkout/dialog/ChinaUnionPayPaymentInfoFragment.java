package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.chinaunionpay.ChinaUnionPayPaymentParams;

/* loaded from: classes4.dex */
public class ChinaUnionPayPaymentInfoFragment extends PaymentInfoFragment {

    /* renamed from: o, reason: collision with root package name */
    private InputLayout f38890o;

    private PaymentParams e() {
        String checkoutId = this.f39024d.getCheckoutId();
        if (!g()) {
            return null;
        }
        try {
            return new ChinaUnionPayPaymentParams(checkoutId, this.f38890o.getText());
        } catch (PaymentException unused) {
            return null;
        }
    }

    private void f() {
        this.f38890o.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(R.integer.cardHolderMaxLength))});
        this.f38890o.getEditText().setInputType(528384);
        this.f38890o.getEditText().setImeOptions(6);
        this.f38890o.setHint(getString(R.string.checkout_layout_hint_card_holder));
        this.f38890o.getEditText().setContentDescription(getString(R.string.checkout_layout_hint_card_holder));
        this.f38890o.setHelperText(getString(R.string.checkout_helper_card_holder));
        this.f38890o.setInputValidator(C2707q.e());
        this.f38890o.setOptional(true);
    }

    private boolean g() {
        return this.f38890o.validate();
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment
    public PaymentParams b() {
        return e();
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.opp_fragment_china_union_pay_payment_info, viewGroup, false);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f38890o = (InputLayout) view.findViewById(R.id.holder_text_input_layout);
        f();
    }
}
