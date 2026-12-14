package com.oppwa.mobile.connect.checkout.uicomponent.card;

import A2.k;
import Em.X;
import Rj.InterfaceC0848d;
import android.text.TextUtils;
import android.widget.EditText;
import androidx.lifecycle.m0;
import com.oppwa.mobile.connect.checkout.meta.CardIOActivityResultContract;
import com.oppwa.mobile.connect.checkout.meta.CheckoutBrandDetectionType;
import com.oppwa.mobile.connect.checkout.meta.CheckoutStorePaymentDetailsMode;
import com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.card.CardUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.card.CardUiViewModel;
import com.oppwa.mobile.connect.checkout.uicomponent.util.InputFormatter;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.CardExpiryDateValidator;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.CardHolderValidator;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.CardNumberValidator;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.CardSecurityCodeValidator;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.PhoneCountryCodeValidator;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.PhoneNumberValidator;
import com.oppwa.mobile.connect.checkout.uicomponent.util.view.CardSecurityCodeEditTextWrapper;
import com.oppwa.mobile.connect.checkout.uicomponent.util.view.EditTextWrapper;
import com.oppwa.mobile.connect.core.nfc.NfcUtils;
import com.oppwa.mobile.connect.core.nfc.model.CardDetails;
import com.oppwa.mobile.connect.core.nfc.ui.NfcCardReaderActivityResultContract;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.CVVMode;
import com.oppwa.mobile.connect.payment.CardBrandInfo;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.card.CardPaymentParams;
import com.oppwa.mobile.connect.utils.LibraryHelper;
import com.shakebugs.shake.internal.M2;
import i.AbstractC3615b;
import i.InterfaceC3614a;
import io.card.payment.CreditCard;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;
import xg.C5204b;
import zg.C5422a;
import zg.C5423b;

/* loaded from: classes4.dex */
public class CardUiComponentContainer extends PaymentDetailsUiComponentContainer<CardUiComponent> implements CardUiComponentInteraction {

    /* renamed from: l, reason: collision with root package name */
    private CardUiViewModel f39391l;
    private EditTextWrapper m;
    private EditTextWrapper n;

    /* renamed from: o, reason: collision with root package name */
    private EditTextWrapper f39392o;

    /* renamed from: p, reason: collision with root package name */
    private EditTextWrapper f39393p;

    /* renamed from: q, reason: collision with root package name */
    private EditTextWrapper f39394q;

    /* renamed from: r, reason: collision with root package name */
    private EditTextWrapper f39395r;

    /* renamed from: s, reason: collision with root package name */
    private String f39396s;

    /* renamed from: t, reason: collision with root package name */
    private Integer f39397t;

    /* renamed from: v, reason: collision with root package name */
    private boolean f39398v;

    /* renamed from: i, reason: collision with root package name */
    private final AbstractC3615b f39388i = registerForActivityResult(new CardIOActivityResultContract(), new InterfaceC3614a() { // from class: zg.c
        @Override // i.InterfaceC3614a
        public final void a(Object obj) {
            CardUiComponentContainer.this.b((CreditCard) obj);
        }
    });

    /* renamed from: j, reason: collision with root package name */
    private final AbstractC3615b f39389j = registerForActivityResult(new NfcCardReaderActivityResultContract(), new C5423b(this));

    /* renamed from: k, reason: collision with root package name */
    private final List<EditTextWrapper> f39390k = new ArrayList();
    private CardBrandInfo u = new CardBrandInfo();

    private String A() {
        EditTextWrapper editTextWrapper = this.f39394q;
        if (editTextWrapper != null) {
            return a(editTextWrapper);
        }
        return null;
    }

    private String B() {
        EditTextWrapper editTextWrapper = this.f39395r;
        if (editTextWrapper != null) {
            return a(editTextWrapper);
        }
        return null;
    }

    private boolean C() {
        boolean z5 = true;
        for (EditTextWrapper editTextWrapper : this.f39390k) {
            editTextWrapper.validateInput();
            if (!editTextWrapper.isInputValid()) {
                z5 = false;
            }
        }
        return z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException E() {
        return new PaymentException(PaymentError.getUiComponentError("Missing card number."));
    }

    private String F() throws PaymentException {
        return (String) Optional.ofNullable(this.m.getInput()).orElseThrow(new C5204b(2));
    }

    private void G() {
        EditText cardExpiryDateEditText = ((CardUiComponent) j()).getCardExpiryDateEditText();
        if (this.f39392o == null) {
            this.f39392o = new EditTextWrapper(cardExpiryDateEditText, 524290).setInputMask(InputFormatter.CARD_EXPIRY_DATE_MASK).setMaxLength(9);
        }
        this.f39392o.setInputValidator(new CardExpiryDateValidator(requireContext(), new C5422a(this, cardExpiryDateEditText, 3), this.u.isExpiryDateOptional(), getCheckoutSettings().isCardExpiryDateValidationDisabled())).applyChanges();
        this.f39390k.add(this.f39392o);
    }

    private void H() {
        EditText cardHolderEditText = ((CardUiComponent) j()).getCardHolderEditText();
        if (this.n == null) {
            this.n = new EditTextWrapper(cardHolderEditText, 524289);
        }
        if (!getCheckoutSettings().isCardHolderVisible()) {
            ((CardUiComponent) j()).onViewVisibilityChange(cardHolderEditText, 8);
        } else {
            this.n.setMaxLength(128).setInputValidator(new CardHolderValidator(requireContext(), new C5422a(this, cardHolderEditText, 1)));
            this.f39390k.add(this.n);
        }
    }

    private void I() {
        EditText cardNumberEditText = ((CardUiComponent) j()).getCardNumberEditText();
        if (this.m == null) {
            this.m = new EditTextWrapper(cardNumberEditText, 524290).setMaxLength(40).setInputWatcher(new C5423b(this));
        }
        this.m.setInputMask(y()).setInputValidator(new CardNumberValidator(requireContext(), new C5422a(this, cardNumberEditText, 4), this.u.getValidation(), this.u.isLuhnCheckRequired())).applyChanges();
        this.f39390k.add(this.m);
    }

    private void J() {
        EditText cardSecurityCodeEditText = ((CardUiComponent) j()).getCardSecurityCodeEditText();
        if (this.f39393p == null) {
            this.f39393p = new CardSecurityCodeEditTextWrapper(cardSecurityCodeEditText);
        }
        if (this.u.getCvvMode() == CVVMode.NONE) {
            ((CardUiComponent) j()).onViewVisibilityChange(cardSecurityCodeEditText, 8);
            return;
        }
        this.f39393p.setInputValidator(new CardSecurityCodeValidator(requireContext(), new C5422a(this, cardSecurityCodeEditText, 2), this.u.getCvvLength(), this.u.getCvvMode() == CVVMode.OPTIONAL)).applyChanges();
        this.f39390k.add(this.f39393p);
        ((CardUiComponent) j()).onViewVisibilityChange(cardSecurityCodeEditText, 0);
    }

    private void K() {
        this.f39390k.clear();
        I();
        H();
        G();
        J();
        EditText phoneCountryCodeEditText = ((CardUiComponent) j()).getPhoneCountryCodeEditText();
        EditText phoneNumberEditText = ((CardUiComponent) j()).getPhoneNumberEditText();
        if (phoneCountryCodeEditText == null || phoneNumberEditText == null) {
            return;
        }
        a(phoneCountryCodeEditText);
        b(phoneNumberEditText);
    }

    private void L() {
        CardUiViewModel.Factory factory = new CardUiViewModel.Factory(requireContext().getApplicationContext(), getCheckoutSettings(), r());
        m0 store = getViewModelStore();
        AbstractC4845c defaultCreationExtras = getDefaultViewModelCreationExtras();
        Intrinsics.d(store, "store");
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        X x10 = new X(store, factory, defaultCreationExtras);
        InterfaceC0848d D10 = k.D(CardUiViewModel.class);
        String u = D10.u();
        if (u == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        CardUiViewModel cardUiViewModel = (CardUiViewModel) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        this.f39391l = cardUiViewModel;
        cardUiViewModel.getDetectedCardBrandsLiveData().observe(this, new M2(18, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(EditText editText, String str) {
        ((CardUiComponent) j()).onInputValidation(editText, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(EditText editText, String str) {
        ((CardUiComponent) j()).onInputValidation(editText, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(EditText editText, String str) {
        ((CardUiComponent) j()).onInputValidation(editText, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(EditText editText, String str) {
        ((CardUiComponent) j()).onInputValidation(editText, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(EditText editText, String str) {
        ((CardUiComponent) j()).onInputValidation(editText, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(EditText editText, String str) {
        ((CardUiComponent) j()).onInputValidation(editText, str);
    }

    private CardPaymentParams u() throws PaymentException {
        CardPaymentParams cardPaymentParams = new CardPaymentParams(getCheckoutSettings().getCheckoutId(), this.f39396s, F(), x(), v(), w(), z());
        cardPaymentParams.setTokenizationEnabled(D());
        cardPaymentParams.setBillingAddress(getCheckoutSettings().getBillingAddress());
        cardPaymentParams.setCountryCode(A());
        cardPaymentParams.setMobilePhone(B());
        if (getCheckoutSettings().isInstallmentEnabled()) {
            cardPaymentParams.setNumberOfInstallments(this.f39397t);
        }
        return cardPaymentParams;
    }

    private String v() {
        return CardExpiryDateValidator.extractMonth(this.f39392o.getInput());
    }

    private String w() {
        return CardExpiryDateValidator.extractYear(this.f39392o.getInput());
    }

    private String x() {
        return a(this.n);
    }

    private String y() {
        return a(this.f39396s).getPattern();
    }

    private String z() {
        return a(this.f39393p);
    }

    public boolean D() {
        if (isRegistrationOnly() || getCheckoutSettings().getStorePaymentDetailsMode() != CheckoutStorePaymentDetailsMode.ALWAYS) {
            return this.f39398v;
        }
        return true;
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.card.CardUiComponentInteraction
    public String getCardBrand() {
        return this.f39396s;
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer
    public void i() {
        L();
        String s6 = s();
        this.f39396s = s6;
        if ("CARD".equals(s6)) {
            this.f39396s = null;
        }
        c(this.f39396s);
        ((CardUiComponent) j()).onUiComponentCreated(this);
        ((CardUiComponent) j()).onCardBrandChange(this.f39396s);
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.card.CardUiComponentInteraction
    public boolean isCardScanningAvailable() {
        return NfcUtils.isNfcAvailable(requireContext()) || LibraryHelper.isCardIOAvailable;
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer
    public PaymentParams m() throws PaymentException {
        return u();
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer
    public boolean n() {
        return C();
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.card.CardUiComponentInteraction
    public void scanCard() {
        if (NfcUtils.isNfcAvailable(requireContext())) {
            this.f39389j.a(null);
        } else if (LibraryHelper.isCardIOAvailable) {
            this.f39388i.a(null);
        }
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.card.CardUiComponentInteraction
    public void setCardBrand(String str) {
        if (TextUtils.equals(this.f39396s, str)) {
            return;
        }
        this.f39396s = str;
        c(str);
        requireArguments().putString(PaymentDetailsUiComponentContainer.ARG_PAYMENT_BRAND, str);
        ((CardUiComponent) j()).onCardBrandChange(str);
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.card.CardUiComponentInteraction
    public void setNumberOfInstallments(int i10) {
        this.f39397t = Integer.valueOf(i10);
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.card.CardUiComponentInteraction
    public void setTokenizationEnabled(boolean z5) {
        this.f39398v = z5;
    }

    private void a(EditText editText) {
        if (this.f39394q == null) {
            this.f39394q = new EditTextWrapper(editText, 524290).setInputMask(InputFormatter.PHONE_COUNTRY_CODE_MASK).setInputValidator(new PhoneCountryCodeValidator(requireContext(), new C5422a(this, editText, 0))).setMaxLength(6);
        }
        if (!this.u.isMobilePhoneRequired()) {
            ((CardUiComponent) j()).onViewVisibilityChange(editText, 8);
        } else {
            this.f39390k.add(this.f39394q);
            ((CardUiComponent) j()).onViewVisibilityChange(editText, 0);
        }
    }

    private void b(EditText editText) {
        if (this.f39395r == null) {
            this.f39395r = new EditTextWrapper(editText, 524290).setInputMask(InputFormatter.PHONE_NUMBER_MASK).setInputValidator(new PhoneNumberValidator(requireContext(), new C5422a(this, editText, 5))).setMaxLength(25);
        }
        if (!this.u.isMobilePhoneRequired()) {
            ((CardUiComponent) j()).onViewVisibilityChange(editText, 8);
        } else {
            this.f39390k.add(this.f39395r);
            ((CardUiComponent) j()).onViewVisibilityChange(editText, 0);
        }
    }

    private void c(String str) {
        this.u = a(str);
        K();
    }

    private String a(EditTextWrapper editTextWrapper) {
        if (this.f39390k.contains(editTextWrapper)) {
            return editTextWrapper.getInput();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        if (getCheckoutSettings().getBrandDetectionType() == CheckoutBrandDetectionType.BINLIST) {
            if (str.length() >= 8) {
                this.f39391l.detectCardBrandsByBin(str.substring(0, 8));
                return;
            }
            return;
        }
        this.f39391l.detectCardBrandsByRegex(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Set<String> set) {
        if (!set.isEmpty()) {
            if (!set.contains(this.f39396s)) {
                setCardBrand(set.iterator().next());
            }
        } else {
            setCardBrand(null);
        }
        ((CardUiComponent) j()).onCardBrandDetection(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(CreditCard creditCard) {
        if (creditCard == null) {
            return;
        }
        ((CardUiComponent) j()).getCardNumberEditText().setText(creditCard.getFormattedCardNumber());
        ((CardUiComponent) j()).getCardExpiryDateEditText().setText(a(creditCard));
    }

    private String a(CreditCard creditCard) {
        if (creditCard.isExpiryValid()) {
            return new DecimalFormat("00").format(creditCard.expiryMonth) + creditCard.expiryYear;
        }
        return "";
    }

    private String a(CardDetails cardDetails) {
        String expiryMonth = cardDetails.getExpiryMonth();
        String expiryYear = cardDetails.getExpiryYear();
        if (expiryMonth != null && expiryYear != null) {
            return expiryMonth.concat(expiryYear);
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(CardDetails cardDetails) {
        if (cardDetails == null) {
            return;
        }
        ((CardUiComponent) j()).getCardNumberEditText().setText(cardDetails.getPan());
        ((CardUiComponent) j()).getCardExpiryDateEditText().setText(a(cardDetails));
    }

    private CardBrandInfo a(String str) {
        if (str != null) {
            return r().getCardBrandInfo(str);
        }
        return new CardBrandInfo();
    }
}
