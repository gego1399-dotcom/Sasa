package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.C2707q;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSkipCVVMode;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.CardBrandInfo;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.card.IkanoPrivateLabelVAPaymentParams;
import com.oppwa.mobile.connect.utils.StringUtils;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class IkanoPrivateLabelVAPaymentInfoFragment extends PaymentInfoFragment {

    /* renamed from: o, reason: collision with root package name */
    private CardNumberInputLayout f38941o;

    /* renamed from: p, reason: collision with root package name */
    private DateInputLayout f38942p;

    /* renamed from: q, reason: collision with root package name */
    private InputLayout f38943q;

    /* renamed from: r, reason: collision with root package name */
    private int f38944r = 0;

    private void d(View view) {
        this.f38944r = getResources().getConfiguration().getLayoutDirection();
        this.f38941o = (CardNumberInputLayout) view.findViewById(R.id.number_input_layout);
        this.f38942p = (DateInputLayout) view.findViewById(R.id.expiry_date_input_layout);
        this.f38943q = (InputLayout) view.findViewById(R.id.verification_input_layout);
        h();
        i();
        j();
    }

    private PaymentParams e() {
        if (!k()) {
            return null;
        }
        try {
            return new IkanoPrivateLabelVAPaymentParams(this.f39024d.getCheckoutId(), f(), this.f38942p.getMonth(), this.f38942p.getYear(), g());
        } catch (PaymentException unused) {
            return null;
        }
    }

    private String f() {
        StringBuilder sb2 = new StringBuilder(this.f38941o.getEditText().getText());
        StringUtils.replaceNonstandardDigits(sb2);
        StringUtils.removeSubstring(sb2, " ");
        return sb2.toString();
    }

    private String g() {
        String text = this.f38943q.getText();
        if (TextUtils.isEmpty(text)) {
            return null;
        }
        return StringUtils.replaceNonstandardDigits(text);
    }

    private void h() {
        this.f38941o.setHint(getString(R.string.checkout_layout_hint_account_number));
        this.f38941o.setHelperText(getString(R.string.checkout_helper_account_number));
        this.f38941o.getEditText().setContentDescription(getString(R.string.checkout_layout_hint_account_number));
        this.f38941o.getEditText().setImeOptions(5);
        CardBrandInfo cardBrandInfo = new CardBrandInfo();
        C2707q.n nVar = new C2707q.n(Pattern.compile(cardBrandInfo.getValidation()), false, R.string.checkout_error_account_number_invalid);
        this.f38941o.setCardBrand(CheckoutConstants.PaymentBrands.IKANO_PRIVATE_LABEL_VA);
        this.f38941o.setNumberPatternAndValidator(cardBrandInfo.getPattern(), nVar);
        if (this.f38944r == 1) {
            this.f38941o.setGravityForRTLLanguages();
        }
    }

    private void i() {
        this.f38942p.setHint(getString(R.string.checkout_layout_hint_card_expiration_date));
        this.f38942p.getEditText().setContentDescription(getString(R.string.checkout_layout_hint_card_expiration_date));
        this.f38942p.setHelperText(getString(R.string.checkout_helper_expiration_date));
        this.f38942p.getEditText().setImeOptions(5);
        this.f38942p.setInputValidator(new C2707q.o(R.string.checkout_error_account_expiration_date_invalid, R.string.checkout_error_account_expired));
        if (this.f38944r == 1) {
            this.f38942p.setGravityForRTLLanguages();
        }
    }

    private void j() {
        if (this.f39024d.getSkipCVVMode() == CheckoutSkipCVVMode.ALWAYS) {
            this.f38943q.setVisibility(8);
            this.f38942p.getEditText().setImeOptions(6);
            return;
        }
        this.f38943q.getEditText().setInputType(524290);
        this.f38943q.getEditText().setImeOptions(6);
        this.f38943q.setHint(getString(R.string.checkout_layout_hint_account_verification));
        this.f38943q.setHelperText(getString(R.string.checkout_helper_account_verification));
        this.f38943q.getEditText().setContentDescription(getString(R.string.checkout_layout_hint_account_verification));
        this.f38943q.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(R.integer.accountVerificationMaxLength))});
        if (this.f38944r == 1) {
            this.f38943q.setGravityForRTLLanguages();
        }
    }

    private boolean k() {
        boolean validate = this.f38941o.validate();
        if (this.f38942p.validate()) {
            return validate;
        }
        return false;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment
    public PaymentParams b() {
        return e();
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.opp_fragment_ikano_private_label_va_payment_info, viewGroup, false);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        d(view);
    }
}
