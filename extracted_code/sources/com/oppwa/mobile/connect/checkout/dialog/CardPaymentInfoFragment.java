package com.oppwa.mobile.connect.checkout.dialog;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.fragment.app.C1292a;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.C2694d;
import com.oppwa.mobile.connect.checkout.dialog.C2707q;
import com.oppwa.mobile.connect.checkout.dialog.InputLayout;
import com.oppwa.mobile.connect.checkout.meta.CardIOActivityResultContract;
import com.oppwa.mobile.connect.checkout.meta.CheckoutBrandDetectionAppearanceStyle;
import com.oppwa.mobile.connect.checkout.meta.CheckoutBrandDetectionType;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSkipCVVMode;
import com.oppwa.mobile.connect.core.nfc.NfcUtils;
import com.oppwa.mobile.connect.core.nfc.model.CardDetails;
import com.oppwa.mobile.connect.core.nfc.ui.NfcCardReaderActivityResultContract;
import com.oppwa.mobile.connect.databinding.OppFragmentCardPaymentInfoBinding;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.BillingAddress;
import com.oppwa.mobile.connect.payment.CVVMode;
import com.oppwa.mobile.connect.payment.CardBrandInfo;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.card.CardPaymentParams;
import com.oppwa.mobile.connect.payment.token.Token;
import com.oppwa.mobile.connect.payment.token.TokenPaymentParams;
import com.oppwa.mobile.connect.provider.OppPaymentProvider;
import com.oppwa.mobile.connect.utils.LibraryHelper;
import com.oppwa.mobile.connect.utils.StringUtils;
import i.AbstractC3615b;
import i.InterfaceC3614a;
import io.card.payment.CreditCard;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes4.dex */
public class CardPaymentInfoFragment extends PaymentInfoFragmentWithTokenization implements C2694d.a {

    /* renamed from: r, reason: collision with root package name */
    private OppFragmentCardPaymentInfoBinding f38863r;

    /* renamed from: s, reason: collision with root package name */
    private OppPaymentProvider f38864s;

    /* renamed from: t, reason: collision with root package name */
    private String f38865t;

    /* renamed from: w, reason: collision with root package name */
    private CardBrandInfo f38867w;

    /* renamed from: z, reason: collision with root package name */
    private CardPaymentParams f38870z;

    /* renamed from: p, reason: collision with root package name */
    private final AbstractC3615b f38861p = registerForActivityResult(new CardIOActivityResultContract(), new InterfaceC3614a() { // from class: com.oppwa.mobile.connect.checkout.dialog.V
        @Override // i.InterfaceC3614a
        public final void a(Object obj) {
            CardPaymentInfoFragment.this.a((CreditCard) obj);
        }
    });

    /* renamed from: q, reason: collision with root package name */
    private final AbstractC3615b f38862q = registerForActivityResult(new NfcCardReaderActivityResultContract(), new T(this));
    private String u = null;

    /* renamed from: v, reason: collision with root package name */
    private StringBuilder f38866v = new StringBuilder();

    /* renamed from: x, reason: collision with root package name */
    private BillingAddress f38868x = null;

    /* renamed from: y, reason: collision with root package name */
    private int f38869y = 0;

    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (CardPaymentInfoFragment.this.f38863r.countryCodeInputLayout.getEditText().length() == 0) {
                CardPaymentInfoFragment.this.f38863r.countryCodeInputLayout.getEditText().setText("+");
                CardPaymentInfoFragment.this.f38863r.countryCodeInputLayout.setSelectionAtTheEnd();
            }
        }
    }

    public class c implements InputLayout.d {
        public c() {
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.d
        public void a(Editable editable) {
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.d
        public void a(boolean z5) {
            if (z5) {
                CardPaymentInfoFragment cardPaymentInfoFragment = CardPaymentInfoFragment.this;
                cardPaymentInfoFragment.d(cardPaymentInfoFragment.f38863r.expiryDateInputLayout);
            }
        }
    }

    public class d implements InputLayout.d {
        public d() {
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.d
        public void a(Editable editable) {
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.d
        public void a(boolean z5) {
            if (z5) {
                CardPaymentInfoFragment cardPaymentInfoFragment = CardPaymentInfoFragment.this;
                cardPaymentInfoFragment.d(cardPaymentInfoFragment.f38863r.cvvInputLayout);
            }
        }
    }

    private void A() {
        this.f38863r.phoneNumberInputLayout.setVisibility(0);
        this.f38863r.phoneNumberInputLayout.clearFocus();
        this.f38863r.phoneNumberInputLayout.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(R.integer.mobilePhoneNumberMaxLength))});
        this.f38863r.phoneNumberInputLayout.getEditText().setInputType(524290);
        this.f38863r.phoneNumberInputLayout.setHint(getString(R.string.checkout_layout_hint_phone_number));
        this.f38863r.phoneNumberInputLayout.setHelperText(getString(R.string.checkout_helper_phone_number));
        this.f38863r.phoneNumberInputLayout.setInputValidator(C2707q.g());
        this.f38863r.phoneNumberInputLayout.getEditText().setOnFocusChangeListener(new O(1, this));
    }

    private void B() {
        if (this.f39024d.isCardScanningEnabled()) {
            if (NfcUtils.isNfcAvailable(requireContext())) {
                this.f38863r.cardScanButton.setVisibility(0);
                this.f38863r.cardScanButton.setImageResource(R.drawable.ic_card_scan_nfc);
                this.f38863r.cardScanButton.setOnClickListener(new S(this, 0));
                return;
            } else if (LibraryHelper.isCardIOAvailable) {
                this.f38863r.cardScanButton.setVisibility(0);
                this.f38863r.cardScanButton.setImageResource(R.drawable.ic_card_scan_camera);
                this.f38863r.cardScanButton.setOnClickListener(new S(this, 1));
                return;
            }
        }
        this.f38863r.cardScanButton.setVisibility(8);
    }

    private void C() {
        Token token = this.f39028h;
        if (token == null || token.getCard() == null) {
            return;
        }
        this.f38863r.expiryDateInputLayout.setHint(getString(R.string.checkout_layout_hint_card_expiration_date));
        this.f38863r.expiryDateInputLayout.setNotEditableText(this.f39028h.getCard().getExpiryMonth() + "/" + this.f39028h.getCard().getExpiryYear());
        if (a(this.f39028h)) {
            this.f38863r.expiryDateInputLayout.showError(getString(R.string.checkout_error_expiration_date));
            this.f39032l.setVisibility(8);
        }
    }

    private void D() {
        this.f38867w = this.f39026f.getCardBrandInfo(this.f39028h.getPaymentBrand());
        this.f38863r.paymentInfoHeader.getRoot().setVisibility(0);
        if ((this.f39028h.getCard() != null ? this.f39028h.getCard().getHolder() : null) != null) {
            this.f38863r.holderInputLayout.setHint(getString(R.string.checkout_layout_hint_card_holder));
            this.f38863r.holderInputLayout.setNotEditableText(this.f39028h.getCard().getHolder());
        } else {
            this.f38863r.holderInputLayout.setVisibility(8);
        }
        this.f38863r.numberInputLayout.setCardBrand(this.f39028h.getPaymentBrand());
        this.f38863r.numberInputLayout.setHint(getString(R.string.checkout_layout_hint_card_number));
        this.f38863r.numberInputLayout.setNotEditableText("•••• " + this.f39028h.getCard().getLast4Digits());
        C();
        v();
        h();
    }

    private void E() {
        this.u = this.f38865t.equalsIgnoreCase("CARD") ? null : this.f38865t;
    }

    private void F() {
        if (this.f39028h == null) {
            t();
            x();
            s();
            z();
            B();
            w();
            r();
            d(this.f39027g);
        } else {
            D();
        }
        y();
    }

    private boolean G() {
        CheckoutSkipCVVMode skipCVVMode = this.f39024d.getSkipCVVMode();
        if (this.f38867w.getCvvMode() == CVVMode.NONE || skipCVVMode == CheckoutSkipCVVMode.ALWAYS) {
            return true;
        }
        Token token = this.f39028h;
        if (token != null) {
            return skipCVVMode == CheckoutSkipCVVMode.FOR_STORED_CARDS || a(token);
        }
        return false;
    }

    private boolean H() {
        return this.f39024d.isCardExpiryDateValidationDisabled();
    }

    private boolean I() {
        return !this.f39024d.isCardHolderVisible();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J() {
        c(this.f38866v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        this.f38863r.numberInputLayout.clearFocus();
        this.f38863r.numberInputLayout.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() {
        Bitmap image = ImageLoader.getInstance(requireContext()).getImage(this.f39027g);
        if (image != null) {
            this.f38863r.icBrand.cardBrandLogo.setImageBitmap(image);
        }
    }

    private void M() {
        this.f38863r.cardBrandSelectionLayout.hide(false);
        ((InputMethodManager) requireActivity().getSystemService("input_method")).hideSoftInputFromWindow(this.f38863r.numberInputLayout.getEditText().getWindowToken(), 0);
        this.f38863r.paymentInfoScrollView.clearFocus();
    }

    private void N() {
        E();
        p();
        O();
    }

    private void O() {
        if (this.f39027g.equalsIgnoreCase(this.f38865t)) {
            return;
        }
        d(this.f38865t);
    }

    private void P() {
        requireActivity().runOnUiThread(new Q(this, 1));
    }

    private void Q() {
        this.f38863r.icBrand.expandBrandSelectionImageview.setImageResource(R.drawable.collapse);
        this.f38863r.icBrand.expandBrandSelectionImageview.setTag("Collapse");
    }

    private void R() {
        this.f38863r.icBrand.expandBrandSelectionImageview.setImageResource(R.drawable.expand);
        this.f38863r.icBrand.expandBrandSelectionImageview.setTag("Expand");
    }

    private void S() {
        this.f38863r.numberInputLayout.setListener(new a());
    }

    private void T() {
        this.f38863r.numberInputLayout.getEditText().setOnEditorActionListener(new P(this, 1));
    }

    private void U() {
        if (this.f39024d.getBrandDetectionAppearanceStyle() == CheckoutBrandDetectionAppearanceStyle.NONE) {
            return;
        }
        if (this.f39024d.getBrandDetectionAppearanceStyle() == CheckoutBrandDetectionAppearanceStyle.INACTIVE) {
            Q();
        }
        this.f38863r.cardBrandSelectionLayout.show();
    }

    private void V() {
        if (this.f38863r.icBrand.expandBrandSelectionImageview.getVisibility() == 8) {
            CardNumberInputLayout cardNumberInputLayout = this.f38863r.numberInputLayout;
            cardNumberInputLayout.setPaddingStart(this.f38863r.icBrand.expandBrandSelectionImageview.getDrawable().getIntrinsicWidth() + cardNumberInputLayout.getPaddingStart());
            this.f38863r.icBrand.expandBrandSelectionImageview.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        if (this.f39024d.getBrandDetectionAppearanceStyle() == CheckoutBrandDetectionAppearanceStyle.INACTIVE) {
            V();
        } else if (this.f39024d.getBrandDetectionAppearanceStyle() == CheckoutBrandDetectionAppearanceStyle.ACTIVE) {
            U();
        }
    }

    private boolean X() {
        boolean z5 = I() || this.f38863r.holderInputLayout.validate();
        if (!this.f38863r.numberInputLayout.validate()) {
            z5 = false;
        }
        if (!H() && !this.f38863r.expiryDateInputLayout.validate()) {
            z5 = false;
        }
        if (!G() && !this.f38863r.cvvInputLayout.validate()) {
            z5 = false;
        }
        if (this.f38867w.isMobilePhoneRequired()) {
            if (!this.f38863r.countryCodeInputLayout.validate()) {
                z5 = false;
            }
            if (!this.f38863r.phoneNumberInputLayout.validate()) {
                z5 = false;
            }
        }
        BillingAddress billingAddress = this.f38868x;
        if (billingAddress == null || BillingAddressHelper.checkMandatoryFieldsArePreconfigured(billingAddress)) {
            return z5;
        }
        return false;
    }

    private void d(String str) {
        this.f39027g = str;
        this.f38867w = this.f39026f.getCardBrandInfo(str);
        if (!H()) {
            this.f38863r.expiryDateInputLayout.setOptional(this.f38867w.isExpiryDateOptional());
        }
        P();
        this.f38863r.numberInputLayout.setCardBrand(str);
        this.f38863r.numberInputLayout.setBrandDetected(b(str));
        this.f38863r.numberInputLayout.setNumberPatternAndValidator(this.f38867w.getPattern(), i());
        v();
        h();
        g();
    }

    private boolean e(String str) {
        long length = str.length();
        return (length == 6 || length == 8) && !C2694d.b().c(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        int e10 = e(this.f39032l);
        int e11 = e(view);
        if (e10 < view.getHeight() + e11) {
            this.f38863r.paymentInfoScrollView.scrollBy(0, (view.getHeight() + e11) - e10);
        }
    }

    private void g() {
        if (!this.f38867w.isMobilePhoneRequired()) {
            this.f38863r.countryCodeInputLayout.setVisibility(8);
            this.f38863r.phoneNumberInputLayout.setVisibility(8);
            return;
        }
        if (this.f38869y == 1) {
            this.f38863r.countryCodeAndPhoneNumber.setLayoutDirection(0);
            this.f38863r.countryCodeInputLayout.setGravityForRTLLanguages();
            this.f38863r.phoneNumberInputLayout.setGravityForRTLLanguages();
        }
        u();
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        if (this.f38863r.icBrand.expandBrandSelectionImageview.getVisibility() == 0) {
            if (this.f38863r.cardBrandSelectionLayout.isVisible()) {
                o();
            } else {
                U();
            }
        }
    }

    private C2707q.n i() {
        return new C2707q.n(this.f39024d.getBrandDetectionType() == CheckoutBrandDetectionType.REGEX ? this.f39026f.getCardValidationPattern(this.f39027g) : null, this.f38867w.isLuhnCheckRequired(), R.string.checkout_error_card_number_invalid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(View view) {
        this.f38861p.a(null);
    }

    private PaymentParams k() {
        if (!G() && !this.f38863r.cvvInputLayout.validate()) {
            return null;
        }
        try {
            TokenPaymentParams tokenPaymentParams = new TokenPaymentParams(this.f39024d.getCheckoutId(), this.f39028h.getTokenId(), this.f39027g, l());
            if (this.f39024d.isInstallmentEnabled()) {
                tokenPaymentParams.setNumberOfInstallments((Integer) this.f38863r.numberOfInstallmentsLayout.numberOfInstallmentsSpinner.getSelectedItem());
            }
            return tokenPaymentParams;
        } catch (PaymentException unused) {
            return null;
        }
    }

    private String l() {
        if (G()) {
            return null;
        }
        if (this.f38867w.getCvvMode() == CVVMode.OPTIONAL && this.f38863r.cvvInputLayout.isEmpty()) {
            return null;
        }
        return StringUtils.replaceNonstandardDigits(this.f38863r.cvvInputLayout.getText());
    }

    private String m() {
        if ((this.f38867w.isExpiryDateOptional() || H()) && this.f38863r.expiryDateInputLayout.isEmpty()) {
            return null;
        }
        return this.f38863r.expiryDateInputLayout.getMonth();
    }

    private String n() {
        if ((this.f38867w.isExpiryDateOptional() || H()) && this.f38863r.expiryDateInputLayout.isEmpty()) {
            return null;
        }
        return this.f38863r.expiryDateInputLayout.getYear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (this.f39024d.getBrandDetectionAppearanceStyle() == CheckoutBrandDetectionAppearanceStyle.INACTIVE) {
            R();
        }
        this.f38863r.cardBrandSelectionLayout.hide();
    }

    private void p() {
        if (this.f39024d.getBrandDetectionAppearanceStyle() == CheckoutBrandDetectionAppearanceStyle.INACTIVE) {
            q();
        }
        o();
    }

    private void q() {
        if (this.f38863r.icBrand.expandBrandSelectionImageview.getVisibility() == 0) {
            CardNumberInputLayout cardNumberInputLayout = this.f38863r.numberInputLayout;
            cardNumberInputLayout.setPaddingStart(cardNumberInputLayout.getPaddingStart() - this.f38863r.icBrand.expandBrandSelectionImageview.getDrawable().getIntrinsicWidth());
            this.f38863r.icBrand.expandBrandSelectionImageview.setVisibility(8);
        }
    }

    private void r() {
        if (this.f38868x != null) {
            this.f38863r.billingAddressLayout.setVisibility(0);
            if (BillingAddressHelper.checkMandatoryFieldsArePreconfigured(this.f38868x)) {
                String mergedBillingAddressData = BillingAddressHelper.getMergedBillingAddressData(this.f38868x);
                if (mergedBillingAddressData.isEmpty()) {
                    this.f38863r.billingAddressLayout.changeStyleOfBillingAddress(R.attr.checkoutHelperLabelTextViewStyle);
                    this.f38863r.billingAddressLayout.showBillingAddress(getString(R.string.checkout_billing_address_fragment_title));
                } else {
                    this.f38863r.billingAddressLayout.changeStyleOfBillingAddress(R.attr.checkoutSecondaryTextViewStyle);
                    this.f38863r.billingAddressLayout.showBillingAddress(mergedBillingAddressData);
                }
            } else {
                this.f38863r.billingAddressLayout.changeStyleOfBillingAddress(R.attr.checkoutHelperTextViewStyle);
                this.f38863r.billingAddressLayout.showBillingAddress(getString(R.string.checkout_billing_address_fragment_title));
            }
            this.f38863r.billingAddressLayout.setOnClickListener(new S(this, 2));
        }
    }

    private void s() {
        this.f38863r.icBrand.getRoot().setVisibility(0);
        this.f38863r.icBrand.loadingPanel.setVisibility(4);
        this.f38863r.icBrand.expandBrandSelectionImageview.setTag("Expand");
        if (this.f39024d.getBrandDetectionAppearanceStyle() == CheckoutBrandDetectionAppearanceStyle.INACTIVE) {
            this.f38863r.icBrand.getRoot().setOnClickListener(new S(this, 3));
        }
    }

    private void t() {
        this.f38863r.cardBrandSelectionLayout.setListener(new T(this));
    }

    private void u() {
        this.f38863r.countryCodeInputLayout.setHint(getString(R.string.checkout_layout_hint_country_code));
        this.f38863r.countryCodeInputLayout.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(R.integer.countryCodeMaxLegth))});
        this.f38863r.countryCodeInputLayout.setVisibility(0);
        this.f38863r.countryCodeInputLayout.clearFocus();
        this.f38863r.countryCodeInputLayout.getEditText().setInputType(524290);
        this.f38863r.countryCodeInputLayout.setHelperText(getString(R.string.checkout_helper_country_code));
        this.f38863r.countryCodeInputLayout.setInputValidator(C2707q.f());
        final b bVar = new b();
        this.f38863r.countryCodeInputLayout.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.oppwa.mobile.connect.checkout.dialog.U
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z5) {
                CardPaymentInfoFragment.this.a(bVar, view, z5);
            }
        });
    }

    private void v() {
        if (G()) {
            this.f38863r.cvvInputLayout.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) this.f38863r.expiryDateInputLayout.getLayoutParams()).setMarginEnd(0);
            return;
        }
        this.f38863r.cvvInputLayout.setVisibility(0);
        if (this.f38867w.getCvvLength() == 4) {
            this.f38863r.cvvInputLayout.setHelperText(getString(R.string.checkout_helper_security_code_amex));
        } else {
            this.f38863r.cvvInputLayout.setHelperText(getString(R.string.checkout_helper_security_code));
        }
        this.f38863r.cvvInputLayout.getEditText().setInputType(2);
        this.f38863r.cvvInputLayout.getEditText().setTransformationMethod(PasswordTransformationMethod.getInstance());
        this.f38863r.cvvInputLayout.setHint(getString(R.string.checkout_layout_hint_card_cvv));
        this.f38863r.cvvInputLayout.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.f38867w.getCvvLength())});
        this.f38863r.cvvInputLayout.setInputValidator(C2707q.b(this.f38867w.getCvvLength()));
        this.f38863r.cvvInputLayout.setOptional(this.f38867w.getCvvMode() == CVVMode.OPTIONAL);
        if (this.f38869y == 1) {
            this.f38863r.cvvInputLayout.setGravityForRTLLanguages();
        }
        this.f38863r.cvvInputLayout.setListener(new d());
    }

    private void w() {
        this.f38863r.expiryDateInputLayout.setHint(getString(R.string.checkout_layout_hint_card_expiration_date));
        this.f38863r.expiryDateInputLayout.getEditText().setContentDescription(getString(R.string.checkout_layout_hint_card_expiration_date));
        this.f38863r.expiryDateInputLayout.setHelperText(getString(R.string.checkout_helper_expiration_date));
        C2707q.o oVar = new C2707q.o(R.string.checkout_error_expiration_date_invalid, R.string.checkout_error_expiration_date);
        if (H()) {
            this.f38863r.expiryDateInputLayout.setOptional(true);
            oVar.a(true);
        }
        this.f38863r.expiryDateInputLayout.setInputValidator(oVar);
        if (this.f38869y == 1) {
            this.f38863r.expiryDateInputLayout.setGravityForRTLLanguages();
        }
        this.f38863r.expiryDateInputLayout.setListener(new c());
        if (getActivity() == null || !Utils.isScreenOrientationLandscape(getActivity())) {
            return;
        }
        this.f38863r.expiryDateInputLayout.getEditText().getLayoutParams().height = c(R.dimen.checkout_card_number_input_layout_height);
    }

    private void x() {
        if (I()) {
            this.f38863r.holderInputLayout.setVisibility(8);
            return;
        }
        this.f38863r.holderInputLayout.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(R.integer.cardHolderMaxLength))});
        this.f38863r.holderInputLayout.getEditText().setInputType(528384);
        this.f38863r.holderInputLayout.setHint(getString(R.string.checkout_layout_hint_card_holder));
        this.f38863r.holderInputLayout.getEditText().setContentDescription(getString(R.string.checkout_layout_hint_card_holder));
        this.f38863r.holderInputLayout.setHelperText(getString(R.string.checkout_helper_card_holder));
        this.f38863r.holderInputLayout.setInputValidator(C2707q.e());
        this.f38863r.holderInputLayout.setOptional(true);
        if (getActivity() != null && Utils.isScreenOrientationLandscape(getActivity())) {
            this.f38863r.holderInputLayout.getEditText().getLayoutParams().height = c(R.dimen.checkout_card_number_input_layout_height);
        }
        if (this.f39024d.getPaymentFormListener() != null) {
            this.f38863r.holderInputLayout.setPaymentFormListener(this.f39024d.getPaymentFormListener());
        }
    }

    private void y() {
        Token token = this.f39028h;
        if ((token == null || !a(token)) && this.f39024d.isInstallmentEnabled()) {
            this.f38863r.paymentInfoScrollView.findViewById(R.id.number_of_installments_layout).setVisibility(0);
            this.f38863r.numberOfInstallmentsLayout.numberOfInstallmentsSpinner.setAdapter((SpinnerAdapter) new ArrayAdapter(getActivity(), R.layout.opp_item_installments, this.f39024d.getInstallmentOptions()));
            this.f38863r.numberOfInstallmentsLayout.numberOfInstallmentsSpinner.setSelection(0);
        }
    }

    private void z() {
        int c2 = c(R.dimen.checkout_card_number_input_layout_height);
        this.f38863r.numberInputLayout.setHint(getString(R.string.checkout_layout_hint_card_number));
        this.f38863r.numberInputLayout.getEditText().setContentDescription(getString(R.string.checkout_layout_hint_card_number));
        this.f38863r.numberInputLayout.setHelperText(getString(R.string.checkout_helper_card_number));
        this.f38863r.numberInputLayout.getEditText().getLayoutParams().height = c2;
        this.f38863r.numberInputLayout.setPaddingStart(c(R.dimen.card_brand_logo_width) + c(R.dimen.checkout_input_layout_drawable_padding));
        if (this.f38869y == 1) {
            this.f38863r.numberInputLayout.setGravityForRTLLanguages();
        }
        S();
        T();
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.C2694d.a
    public void onBrandsLoaded(String str, String[] strArr) {
        if (this.f38866v.indexOf(str) == 0 && this.f38863r.numberInputLayout.hasFocus()) {
            requireActivity().runOnUiThread(new Q(this, 2));
        }
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getParentFragmentManager().b0(BillingAddressFragment.class.getName(), this, new T(this));
        this.f38865t = this.f39027g;
        E();
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        OppFragmentCardPaymentInfoBinding inflate = OppFragmentCardPaymentInfoBinding.inflate(layoutInflater, viewGroup, false);
        this.f38863r = inflate;
        return inflate.getRoot();
    }

    @Override // androidx.fragment.app.I
    public void onDetach() {
        super.onDetach();
        C2694d.b().a();
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.ImageLoader.Listener
    public void onImageLoaded(String str) {
        super.onImageLoaded(str);
        if (str.equals(this.f39027g)) {
            P();
        }
        this.f38863r.cardBrandSelectionLayout.updateCardBrands(str);
    }

    @Override // androidx.fragment.app.I
    public void onResume() {
        super.onResume();
        if (this.f38863r.numberInputLayout.hasFocus()) {
            W();
        }
    }

    @Override // androidx.fragment.app.I
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("CARD_BRAND_STATE_KEY", this.f39027g);
        bundle.putString("CLEANED_CARD_NUMBER_STATE_KEY", this.f38866v.toString());
        bundle.putParcelable("BILLING_ADDRESS_STATE_KEY", this.f38868x);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onStart() {
        super.onStart();
        this.f38864s = new OppPaymentProvider(requireContext(), this.f39024d.getProviderMode());
        C2694d.b().a(this);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, androidx.fragment.app.I
    public void onStop() {
        super.onStop();
        C2694d.b().b(this);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragmentWithTokenization, com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment, com.oppwa.mobile.connect.checkout.dialog.BaseFragment, androidx.fragment.app.I
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f38869y = getResources().getConfiguration().getLayoutDirection();
    }

    @Override // androidx.fragment.app.I
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        if (bundle != null) {
            this.f39027g = bundle.getString("CARD_BRAND_STATE_KEY");
            this.f38866v = new StringBuilder(bundle.getString("CLEANED_CARD_NUMBER_STATE_KEY"));
            this.f38868x = (BillingAddress) bundle.getParcelable("BILLING_ADDRESS_STATE_KEY");
        }
        if (this.f38868x == null) {
            this.f38868x = this.f39024d.getBillingAddress();
        }
        F();
    }

    private boolean b(String str) {
        String[] cardBrands;
        if (TextUtils.equals(str, "CARD") || this.f39024d.getBrandDetectionType() == CheckoutBrandDetectionType.REGEX || (cardBrands = this.f38863r.cardBrandSelectionLayout.getCardBrands()) == null) {
            return true;
        }
        for (String str2 : cardBrands) {
            if (TextUtils.equals(str2, str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str) {
        this.u = str;
        d(str);
        if (this.f38863r.cardBrandSelectionLayout.getCardBrands() != null && this.f38863r.cardBrandSelectionLayout.getCardBrands().length == 1) {
            p();
        }
        if (this.f39024d.getBrandDetectionAppearanceStyle() == CheckoutBrandDetectionAppearanceStyle.INACTIVE) {
            o();
        }
    }

    private int e(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr[1];
    }

    private PaymentParams j() {
        if (!X()) {
            return null;
        }
        try {
            CardPaymentParams cardPaymentParams = new CardPaymentParams(this.f39024d.getCheckoutId(), this.f39027g, a((CharSequence) this.f38863r.numberInputLayout.getText()).toString(), this.f38863r.holderInputLayout.getText(), m(), n(), l());
            this.f38870z = cardPaymentParams;
            cardPaymentParams.setTokenizationEnabled(f());
            this.f38870z.setBillingAddress(this.f38868x);
            if (this.f38867w.isMobilePhoneRequired()) {
                String text = this.f38863r.countryCodeInputLayout.getText();
                String text2 = this.f38863r.phoneNumberInputLayout.getText();
                this.f38870z.setCountryCode(text.replace("+", ""));
                this.f38870z.setMobilePhone(text2);
            }
            if (this.f39024d.isInstallmentEnabled()) {
                this.f38870z.setNumberOfInstallments((Integer) this.f38863r.numberOfInstallmentsLayout.numberOfInstallmentsSpinner.getSelectedItem());
            }
            return this.f38870z;
        } catch (PaymentException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 5) {
            return false;
        }
        if (I()) {
            this.f38863r.expiryDateInputLayout.getEditText().requestFocus();
            return true;
        }
        this.f38863r.holderInputLayout.getEditText().requestFocus();
        return true;
    }

    public class a implements InputLayout.d {
        public a() {
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.d
        public void a(boolean z5) {
            if (CardPaymentInfoFragment.this.isResumed()) {
                if (!z5) {
                    CardPaymentInfoFragment.this.o();
                    return;
                }
                CardPaymentInfoFragment cardPaymentInfoFragment = CardPaymentInfoFragment.this;
                cardPaymentInfoFragment.b(cardPaymentInfoFragment.f38863r.numberInputLayout.getEditText().getText());
                if (CardPaymentInfoFragment.this.f38863r.cardBrandSelectionLayout.isVisible()) {
                    return;
                }
                CardPaymentInfoFragment.this.W();
            }
        }

        @Override // com.oppwa.mobile.connect.checkout.dialog.InputLayout.d
        public void a(Editable editable) {
            if (CardPaymentInfoFragment.this.isResumed()) {
                CardPaymentInfoFragment.this.b(editable);
            }
        }
    }

    private void h() {
        InputLayout inputLayout;
        this.f38863r.numberInputLayout.getEditText().setImeOptions(5);
        this.f38863r.holderInputLayout.getEditText().setImeOptions(5);
        this.f38863r.expiryDateInputLayout.getEditText().setImeOptions(5);
        this.f38863r.cvvInputLayout.getEditText().setImeOptions(5);
        this.f38863r.countryCodeInputLayout.getEditText().setImeOptions(5);
        this.f38863r.phoneNumberInputLayout.getEditText().setImeOptions(5);
        if (this.f38867w.isMobilePhoneRequired()) {
            inputLayout = this.f38863r.phoneNumberInputLayout;
        } else if (G()) {
            inputLayout = this.f38863r.expiryDateInputLayout;
        } else {
            inputLayout = this.f38863r.cvvInputLayout;
        }
        inputLayout.getEditText().setImeOptions(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(View view) {
        this.f38862q.a(null);
    }

    private void a(StringBuilder sb2) {
        String a2 = a(sb2.toString());
        if (e(a2)) {
            C2694d.b().a(this.f38864s, this.f39024d.getCheckoutId(), a2, this.f39026f);
        }
        String[] a10 = C2694d.b().a(a2);
        if (a10 == null) {
            b(sb2);
        } else {
            a(Arrays.asList(a10), a10.length == 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(CharSequence charSequence) {
        StringBuilder a2 = a(charSequence);
        if (StringUtils.compareStringBuilders(a2, this.f38866v)) {
            return;
        }
        StringUtils.wipeString(this.f38866v);
        this.f38866v = a2;
        c(a2);
    }

    private void c(StringBuilder sb2) {
        if (sb2.length() >= 4) {
            if (this.f39024d.getBrandDetectionType().equals(CheckoutBrandDetectionType.REGEX)) {
                b(sb2);
                return;
            } else {
                a(sb2);
                return;
            }
        }
        if (sb2.length() > 0) {
            p();
        } else {
            N();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(View view) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(BillingAddressFragment.BILLING_ADDRESS_KEY, this.f38868x);
        androidx.fragment.app.k0 parentFragmentManager = getParentFragmentManager();
        parentFragmentManager.getClass();
        C1292a c1292a = new C1292a(parentFragmentManager);
        c1292a.f21633r = true;
        c1292a.e(R.id.container, c1292a.d(BillingAddressFragment.class, bundle), null, 1);
        c1292a.c(BillingAddressFragment.class.getName());
        int i10 = R.anim.opp_fragment_in;
        int i11 = R.anim.opp_fragment_out;
        c1292a.f21621d = i10;
        c1292a.f21622e = i11;
        c1292a.f21623f = 0;
        c1292a.f21624g = 0;
        c1292a.h();
    }

    private void b(StringBuilder sb2) {
        a(this.f39026f.getDetectedCardBrands(sb2.toString(), this.f38865t), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(View view) {
        view.postDelayed(new m0(2, this, view), 300L);
    }

    private String a(String str) {
        if (str.length() < 6 || str.length() >= 8) {
            return str.length() >= 8 ? str.substring(0, 8) : str;
        }
        return str.substring(0, 6);
    }

    private int c(int i10) {
        return (int) getResources().getDimension(i10);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.PaymentInfoFragment
    public PaymentParams b() {
        M();
        if (this.f39028h == null) {
            return j();
        }
        return k();
    }

    private void a(List<String> list, boolean z5) {
        String str;
        if (list != null && !list.isEmpty() && !z5) {
            String str2 = this.u;
            if (str2 != null && !str2.equalsIgnoreCase("CARD")) {
                str = this.u;
            } else {
                str = list.get(0);
            }
            a(list, str);
            d(str);
        } else {
            this.f38863r.cardBrandSelectionLayout.setCardBrands(new String[0], "CARD");
            this.f38863r.cardBrandSelectionLayout.setSelectedBrand("CARD");
            p();
        }
        a(z5);
    }

    private void a(boolean z5) {
        if (z5 && !this.f38863r.numberInputLayout.hasError()) {
            this.f38863r.numberInputLayout.showError(getString(R.string.checkout_error_card_number_invalid));
            d("CARD");
        } else {
            if (z5 || !this.f38863r.numberInputLayout.hasError()) {
                return;
            }
            this.f38863r.numberInputLayout.clearError();
            String str = this.u;
            if (str != null) {
                d(str);
            }
        }
    }

    private void a(List<String> list, String str) {
        boolean z5 = (list.size() != 1 || this.u == null || list.get(0).equalsIgnoreCase(this.u)) ? false : true;
        this.f38863r.cardBrandSelectionLayout.setCardBrands((String[]) list.toArray(new String[0]), this.f39027g);
        if (list.size() <= 1 && !z5) {
            p();
            return;
        }
        String str2 = this.u;
        if (str2 != null) {
            str = str2;
        }
        this.f38863r.cardBrandSelectionLayout.setSelectedBrand(str);
        W();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(TextWatcher textWatcher, View view, boolean z5) {
        if (!z5) {
            this.f38863r.countryCodeInputLayout.getEditText().removeTextChangedListener(textWatcher);
            if (this.f38863r.countryCodeInputLayout.getText().equals("+")) {
                this.f38863r.countryCodeInputLayout.setText("");
            }
            this.f38863r.countryCodeInputLayout.validate();
            this.f38863r.phoneNumberInputLayout.validate();
            return;
        }
        this.f38863r.countryCodeInputLayout.getEditText().addTextChangedListener(textWatcher);
        if (this.f38863r.countryCodeInputLayout.getText().equals("")) {
            this.f38863r.countryCodeInputLayout.setText("+");
        }
        this.f38863r.countryCodeInputLayout.clearError();
        this.f38863r.phoneNumberInputLayout.clearError();
        this.f38863r.countryCodeInputLayout.setSelectionAtTheEnd();
        d(this.f38863r.countryCodeInputLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view, boolean z5) {
        if (!z5) {
            this.f38863r.countryCodeInputLayout.validate();
            this.f38863r.phoneNumberInputLayout.validate();
        } else {
            this.f38863r.countryCodeInputLayout.clearError();
            this.f38863r.phoneNumberInputLayout.clearError();
            d(this.f38863r.phoneNumberInputLayout);
        }
    }

    private boolean a(Token token) {
        if (token.getCard() != null) {
            return CardPaymentParams.isCardExpired(token.getCard().getExpiryMonth(), token.getCard().getExpiryYear());
        }
        return false;
    }

    public void a(CreditCard creditCard) {
        String str;
        if (creditCard == null) {
            return;
        }
        String formattedCardNumber = creditCard.getFormattedCardNumber();
        if (creditCard.isExpiryValid()) {
            str = new DecimalFormat("00").format(creditCard.expiryMonth) + creditCard.expiryYear;
        } else {
            str = null;
        }
        a(formattedCardNumber, str);
    }

    public void a(CardDetails cardDetails) {
        String str;
        if (cardDetails == null) {
            return;
        }
        String pan = cardDetails.getPan();
        if (cardDetails.getExpiryMonth() == null || cardDetails.getExpiryYear() == null) {
            str = null;
        } else {
            str = cardDetails.getExpiryMonth() + cardDetails.getExpiryYear();
        }
        a(pan, str);
    }

    private void a(String str, String str2) {
        this.f38863r.numberInputLayout.setText(str);
        this.f38863r.numberInputLayout.setSelectionAtTheEnd();
        if (str2 != null) {
            this.f38863r.expiryDateInputLayout.setText("");
            this.f38863r.expiryDateInputLayout.setText(str2);
        }
        this.f38863r.numberInputLayout.post(new Q(this, 0));
    }

    private StringBuilder a(CharSequence charSequence) {
        StringBuilder sb2 = new StringBuilder(charSequence);
        StringUtils.replaceNonstandardDigits(sb2);
        StringUtils.removeSubstring(sb2, " ");
        return sb2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Bundle bundle) {
        this.f38868x = (BillingAddress) bundle.getParcelable(BillingAddressFragment.BILLING_ADDRESS_KEY);
        r();
    }
}
