package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.meta.MbWayConfig;
import com.oppwa.mobile.connect.checkout.uicomponent.util.InputFormatter;
import com.oppwa.mobile.connect.databinding.OppFragmentMbwayPaymentInfoBinding;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.mbway.MBWayPaymentParams;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.Optional;

/* loaded from: classes4.dex */
public class MBWayPaymentInfoFragment extends PaymentInfoFragment {

    /* renamed from: q, reason: collision with root package name */
    private static final InputFilter[] f39002q = new InputFilter[0];

    /* renamed from: o, reason: collision with root package name */
    private OppFragmentMbwayPaymentInfoBinding f39003o;

    /* renamed from: p, reason: collision with root package name */
    private MbWayConfig f39004p;

    public class a implements TextWatcher {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ EditText f39005a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ InputFormatter f39006b;

        public a(EditText editText, InputFormatter inputFormatter) {
            this.f39005a = editText;
            this.f39006b = inputFormatter;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.f39005a.removeTextChangedListener(this);
            InputFilter[] filters = editable.getFilters();
            editable.setFilters(MBWayPaymentInfoFragment.f39002q);
            this.f39006b.applyMask(editable);
            this.f39005a.setText(editable);
            this.f39005a.setSelection(editable.length());
            editable.setFilters(filters);
            this.f39005a.addTextChangedListener(this);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void a(EditText editText) {
        editText.addTextChangedListener(new a(editText, new InputFormatter(InputFormatter.PHONE_COUNTRY_CODE_MASK)));
    }

    private String f() {
        MbWayConfig k10 = k();
        return a(k10.isCountryCodeDisplayed() ? this.f39003o.countryCodeInputLayout.getText() : k10.getCountryCode());
    }

    private String g() {
        return this.f39003o.mobilePhoneInputLayout.getText();
    }

    private String h() {
        return getString(R.string.checkout_layout_text_push_notification_sent) + System.lineSeparator() + getString(R.string.checkout_layout_text_accept_mbway_pin);
    }

    private boolean i() {
        boolean z5 = !k().isCountryCodeDisplayed() || this.f39003o.countryCodeInputLayout.validate();
        if (this.f39003o.mobilePhoneInputLayout.validate()) {
            return z5;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ MbWayConfig j() {
        MbWayConfig mbWayConfig = (MbWayConfig) Optional.ofNullable(this.f39024d.getMbWayConfig()).orElse(new MbWayConfig());
        this.f39004p = mbWayConfig;
        return mbWayConfig;
    }

    private MbWayConfig k() {
        return (MbWayConfig) Optional.ofNullable(this.f39004p).orElseGet(new p0(1, this));
    }

    private void l() {
        this.f39003o.mobilePhoneInputLayout.requestFocus();
        ((InputMethodManager) requireActivity().getSystemService("input_method")).showSoftInput(this.f39003o.mobilePhoneInputLayout.getEditText(), 0);
    }

    private void m() {
        a(this.f39003o.countryCodeInputLayout.getEditText());
        this.f39003o.countryCodeInputLayout.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(R.integer.countryCodeMaxLegth))});
        this.f39003o.countryCodeInputLayout.getEditText().setInputType(524290);
        this.f39003o.countryCodeInputLayout.setInputValidator(C2707q.a(R.string.checkout_error_phone_country_code_invalid));
        this.f39003o.countryCodeInputLayout.setText(k().getCountryCode());
        this.f39003o.countryCodeInputLayout.setVisibility(0);
    }

    private void n() {
        if (k().isCountryCodeDisplayed()) {
            this.f39003o.countryCodeInputLayout.setHint(getString(R.string.checkout_layout_hint_country_code));
        }
        this.f39003o.mobilePhoneInputLayout.setHint(getString(R.string.checkout_layout_hint_phone_number));
    }

    private void o() {
        this.f39003o.mobilePhoneInputLayout.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(R.integer.mobilePhoneNumberMaxLength))});
        this.f39003o.mobilePhoneInputLayout.getEditText().setInputType(524290);
        this.f39003o.mobilePhoneInputLayout.getEditText().setImeOptions(6);
        this.f39003o.mobilePhoneInputLayout.setInputValidator(C2707q.g());
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment
    public PaymentParams b() {
        if (!i()) {
            return null;
        }
        try {
            return new MBWayPaymentParams(this.f39024d.getCheckoutId(), f(), g());
        } catch (PaymentException e10) {
            Logger.error(e10);
            return null;
        }
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        OppFragmentMbwayPaymentInfoBinding inflate = OppFragmentMbwayPaymentInfoBinding.inflate(layoutInflater, viewGroup, false);
        this.f39003o = inflate;
        return inflate.getRoot();
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onStart() {
        super.onStart();
        n();
        l();
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (k().isCountryCodeDisplayed()) {
            m();
        }
        o();
        this.f39003o.notificationTextView.setText(h());
    }

    public String a(String str) {
        String replace = str.replace("+", "");
        return !replace.startsWith("00") ? "00".concat(replace) : replace;
    }
}
