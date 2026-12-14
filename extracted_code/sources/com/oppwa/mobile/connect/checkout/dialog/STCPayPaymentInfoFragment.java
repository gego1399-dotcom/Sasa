package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.stcpay.STCPayPaymentParams;
import com.oppwa.mobile.connect.payment.stcpay.STCPayVerificationOption;
import com.oppwa.mobile.connect.utils.StringUtils;

/* loaded from: classes4.dex */
public class STCPayPaymentInfoFragment extends PaymentInfoFragment {

    /* renamed from: o, reason: collision with root package name */
    private RadioGroup f39048o;

    /* renamed from: p, reason: collision with root package name */
    private RadioButton f39049p;

    /* renamed from: q, reason: collision with root package name */
    private RadioButton f39050q;

    /* renamed from: r, reason: collision with root package name */
    private InputLayout f39051r;

    /* renamed from: s, reason: collision with root package name */
    private RelativeLayout f39052s;

    /* renamed from: t, reason: collision with root package name */
    private int f39053t = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(RadioGroup radioGroup, int i10) {
        if (!this.f39049p.isChecked()) {
            this.f39051r.setVisibility(8);
        } else {
            this.f39051r.clearError();
            this.f39051r.setVisibility(0);
        }
    }

    private void e() {
        this.f39051r.getEditText().setInputType(2);
        this.f39051r.getEditText().setImeOptions(6);
        this.f39051r.setHint(getString(R.string.checkout_layout_hint_phone_number));
        this.f39051r.setInputValidator(C2707q.g());
        if (this.f39053t == 1) {
            this.f39051r.setGravityForRTLLanguages();
        }
    }

    private void f() {
        this.f39048o.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.oppwa.mobile.connect.checkout.dialog.k0
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i10) {
                STCPayPaymentInfoFragment.this.a(radioGroup, i10);
            }
        });
    }

    private void g() {
        this.f39053t = getResources().getConfiguration().getLayoutDirection();
        if (this.f39024d.isSTCPayQrCodeRequired()) {
            f();
        } else {
            this.f39052s.setVisibility(8);
        }
        e();
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment
    public PaymentParams b() {
        if (this.f39049p.isChecked() && this.f39051r.validate()) {
            STCPayPaymentParams sTCPayPaymentParams = new STCPayPaymentParams(this.f39024d.getCheckoutId(), STCPayVerificationOption.MOBILE_PHONE);
            sTCPayPaymentParams.setMobilePhoneNumber(StringUtils.replaceNonstandardDigits(this.f39051r.getText()));
            return sTCPayPaymentParams;
        }
        if (this.f39050q.isChecked()) {
            return new STCPayPaymentParams(this.f39024d.getCheckoutId(), STCPayVerificationOption.QR_CODE);
        }
        return null;
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.opp_fragment_stcpay_payment_info, viewGroup, false);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f39048o = (RadioGroup) view.findViewById(R.id.form_type_radio_group);
        this.f39049p = (RadioButton) view.findViewById(R.id.mobile_phone_radio_button);
        this.f39051r = (InputLayout) view.findViewById(R.id.mobile_phone_input_layout);
        this.f39050q = (RadioButton) view.findViewById(R.id.qrcode_radio_button);
        this.f39052s = (RelativeLayout) view.findViewById(R.id.form_type_method_group);
        g();
    }
}
