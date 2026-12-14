package com.oppwa.mobile.connect.checkout.dialog;

import Rj.InterfaceC0848d;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wallet.PaymentData;
import com.google.android.gms.wallet.PaymentDataRequest;
import com.google.android.gms.wallet.PaymentsClient;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.nsoftware.ipworks3ds.sdk.Warning;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay.CopyAndPayFragment;
import com.oppwa.mobile.connect.checkout.meta.AfterpayPacificActivityResultContract;
import com.oppwa.mobile.connect.checkout.meta.CheckoutMsdkUi;
import com.oppwa.mobile.connect.checkout.meta.OnBeforeSubmitCallback;
import com.oppwa.mobile.connect.checkout.meta.PaymentDetails;
import com.oppwa.mobile.connect.checkout.meta.PaymentMethod;
import com.oppwa.mobile.connect.checkout.meta.SamsungPayConfig;
import com.oppwa.mobile.connect.checkout.meta.WpwlOptions;
import com.oppwa.mobile.connect.checkout.uicomponent.PaymentDetailsUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.meta.UiComponentType;
import com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentContainer;
import com.oppwa.mobile.connect.exception.ErrorCode;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.affirm.AffirmPaymentParams;
import com.oppwa.mobile.connect.payment.afterpaypacific.AfterpayPacificPaymentParams;
import com.oppwa.mobile.connect.payment.afterpaypacific.CashAppPayPaymentParams;
import com.oppwa.mobile.connect.payment.afterpaypacific.ClearpayPaymentParams;
import com.oppwa.mobile.connect.payment.bankaccount.BankAccountPaymentParams;
import com.oppwa.mobile.connect.payment.bankaccount.IdealPaymentParams;
import com.oppwa.mobile.connect.payment.card.BaseCardPaymentParams;
import com.oppwa.mobile.connect.payment.googlepay.GooglePayPaymentData;
import com.oppwa.mobile.connect.payment.googlepay.GooglePayPaymentParams;
import com.oppwa.mobile.connect.payment.inicis.InicisPaymentParams;
import com.oppwa.mobile.connect.payment.klarna.KlarnaInlinePaymentParams;
import com.oppwa.mobile.connect.payment.processor.ProcessorActivityResult;
import com.oppwa.mobile.connect.payment.processor.affirm.AffirmProcessorResultContract;
import com.oppwa.mobile.connect.payment.processor.cashapppay.CashAppPayConfig;
import com.oppwa.mobile.connect.payment.processor.cashapppay.CashAppPayProcessorActivityResultContract;
import com.oppwa.mobile.connect.payment.samsungpay.SamsungPayPaymentParams;
import com.oppwa.mobile.connect.payment.token.Token;
import com.oppwa.mobile.connect.payment.token.TokenPaymentParams;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.provider.OppPaymentProvider;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.utils.FeatureSwitch;
import com.oppwa.mobile.connect.utils.LibraryHelper;
import com.oppwa.mobile.connect.utils.Logger;
import com.samsung.android.sdk.samsungpay.v2.SamsungPay;
import com.samsung.android.sdk.samsungpay.v2.StatusListener;
import com.samsung.android.sdk.samsungpay.v2.payment.CardInfo;
import com.samsung.android.sdk.samsungpay.v2.payment.CustomSheetPaymentInfo;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.samsung.android.sdk.samsungpay.v2.payment.sheet.CustomSheet;
import i.AbstractC3615b;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.jvm.internal.Intrinsics;
import l.AbstractActivityC4104k;
import t2.AbstractC4845c;
import uc.AbstractC4918a;

/* loaded from: classes4.dex */
public abstract class BaseActivity extends AbstractActivityC4104k {

    /* renamed from: a, reason: collision with root package name */
    protected OppPaymentProvider f38790a;

    /* renamed from: b, reason: collision with root package name */
    protected CheckoutViewModel f38791b;

    /* renamed from: c, reason: collision with root package name */
    protected C2696f f38792c;

    /* renamed from: d, reason: collision with root package name */
    protected r f38793d;

    /* renamed from: g, reason: collision with root package name */
    protected ComponentName f38796g;

    /* renamed from: h, reason: collision with root package name */
    protected String f38797h;

    /* renamed from: i, reason: collision with root package name */
    protected C2714y f38798i;

    /* renamed from: j, reason: collision with root package name */
    protected PaymentsClient f38799j;

    /* renamed from: k, reason: collision with root package name */
    protected PaymentParams f38800k;

    /* renamed from: l, reason: collision with root package name */
    protected b0 f38801l;
    protected PaymentError n;

    /* renamed from: o, reason: collision with root package name */
    protected int f38802o;

    /* renamed from: p, reason: collision with root package name */
    private e.y f38803p;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f38794e = true;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f38795f = false;
    protected GooglePayHelper m = new GooglePayHelper();

    /* renamed from: q, reason: collision with root package name */
    protected final AbstractC3615b f38804q = registerForActivityResult(new AfterpayPacificActivityResultContract(), new E(this, 1));

    /* renamed from: r, reason: collision with root package name */
    protected final AbstractC3615b f38805r = registerForActivityResult(new CashAppPayProcessorActivityResultContract(), new E(this, 2));

    /* renamed from: s, reason: collision with root package name */
    protected final AbstractC3615b f38806s = registerForActivityResult(new AffirmProcessorResultContract(), new E(this, 3));

    public class a extends e.y {
        public a(boolean z5) {
            super(z5);
        }

        @Override // e.y
        public void handleOnBackPressed() {
            BaseActivity baseActivity = BaseActivity.this;
            if (baseActivity.f38794e) {
                if (!baseActivity.f38792c.j()) {
                    BaseActivity baseActivity2 = BaseActivity.this;
                    if (baseActivity2.f38795f) {
                        baseActivity2.f38792c.f();
                        return;
                    }
                }
                BaseActivity.this.n();
            }
        }
    }

    public class b implements StatusListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ SamsungPay f38808a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f38809b;

        public b(SamsungPay samsungPay, String str) {
            this.f38808a = samsungPay;
            this.f38809b = str;
        }

        public void onFail(int i10, Bundle bundle) {
            BaseActivity.this.a((Transaction) null, new PaymentException(PaymentError.getSamsungPayCheckStatusError(i10, bundle)));
        }

        public void onSuccess(int i10, Bundle bundle) {
            if (i10 == 0) {
                BaseActivity.this.a((Transaction) null, new PaymentException(PaymentError.getSamsungPayCheckStatusError(i10, bundle)));
                return;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
                BaseActivity.this.h(this.f38809b);
                return;
            }
            int i11 = bundle.getInt(HiAnalyticsConstant.HaKey.BI_KEY_ERRORREASON);
            if (i11 == -356) {
                this.f38808a.activateSamsungPay();
            } else if (i11 == -357) {
                this.f38808a.goToUpdatePage();
            }
        }
    }

    public class c implements PaymentManager.CustomSheetTransactionInfoListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ PaymentManager f38811a;

        public c(PaymentManager paymentManager) {
            this.f38811a = paymentManager;
        }

        public void onCardInfoUpdated(CardInfo cardInfo, CustomSheet customSheet) {
            BaseActivity.this.a(this.f38811a, cardInfo, customSheet);
        }

        public void onFailure(int i10, Bundle bundle) {
            BaseActivity.this.a(i10, bundle);
        }

        public void onSuccess(CustomSheetPaymentInfo customSheetPaymentInfo, String str, Bundle bundle) {
            BaseActivity.this.a(customSheetPaymentInfo, str);
        }
    }

    private void b(PaymentData paymentData) {
        String str;
        String str2 = paymentData.f30997g;
        if (str2 == null) {
            str = paymentData.f30992b.f30929b;
        } else {
            str = null;
            try {
                str = (String) Optional.ofNullable((GooglePayPaymentData) new com.google.gson.i().c(str2, GooglePayPaymentData.class)).map(new A(4)).map(new A(5)).map(new A(6)).orElse(null);
            } catch (com.google.gson.r e10) {
                Logger.error(e10.getMessage() != null ? e10.getMessage() : "Failed to parse Google Pay response json.");
            }
        }
        if ("MASTERCARD".equals(str)) {
            str = "MASTER";
        }
        this.f38791b.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str, Bundle bundle) {
        o();
        try {
            w();
        } catch (Exception e10) {
            a((Transaction) null, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str, Bundle bundle) {
        Optional.ofNullable(bundle.getParcelable("PAYMENT_PARAMS_RESULT_KEY")).ifPresent(new F(1, this, bundle));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(String str, Bundle bundle) {
        Optional.ofNullable(bundle.getString("PAYMENT_METHOD_RESULT_KEY")).ifPresent(new F(0, this, bundle));
    }

    private boolean i() {
        return this.f38792c.g() && (this.f38792c.b() instanceof BlikPaymentInfoFragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException j() {
        return new PaymentException(PaymentError.getAfterpayPacificError("Missing transaction."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException k() {
        return new PaymentException(PaymentError.getAfterpayPacificError("Missing callback url."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException l() {
        return new PaymentException(PaymentError.getCashAppPayError("The Cash App Pay configuration is missing."));
    }

    private void r() {
        androidx.fragment.app.I b7 = this.f38792c.b();
        if (this.f38793d != r.PAYMENT_BUTTON || this.f38792c.k() || (b7 instanceof PaymentMethodSelectionFragment)) {
            return;
        }
        q();
    }

    private void s() {
        UiComponentType uiComponentType = UiComponentType.PROCESSING;
        String a2 = c0.a(uiComponentType, this.f38791b.requireCheckoutSettings());
        if (a2 != null) {
            this.f38792c.a(uiComponentType.getContainerClass(), b(a2));
        } else {
            this.f38792c.a(new ProcessingFragment());
        }
    }

    private void v() {
        Connect.ProviderMode providerMode = this.f38791b.requireCheckoutSettings().getProviderMode();
        String g8 = g();
        if (g8 != null) {
            SamsungPay samsungPay = SamsungPayHelper.getSamsungPay(this, g());
            samsungPay.getSamsungPayStatus(new b(samsungPay, g8));
        } else if (providerMode == Connect.ProviderMode.TEST) {
            a((Transaction) null, new PaymentException(PaymentError.getSamsungPayServiceIdError()));
        }
    }

    public abstract Intent a(Transaction transaction, PaymentError paymentError);

    public void d(String str, Bundle bundle) {
        Optional.ofNullable((PaymentParams) bundle.getParcelable(PaymentDetailsUiComponentContainer.RESULT_PAYMENT_PARAMS)).ifPresent(new F(2, this, bundle));
    }

    public abstract Connect.ProviderMode f();

    public void g(String str, Bundle bundle) {
        Optional.ofNullable((PaymentMethod) bundle.getParcelable(PaymentMethodSelectionUiComponentContainer.RESULT_PAYMENT_METHOD)).ifPresent(new B(this, 1));
    }

    public void h(String str, Bundle bundle) {
        if (bundle.containsKey(UiComponentContainer.RESULT_CANCELLED)) {
            n();
        } else {
            Optional.ofNullable((PaymentError) bundle.getParcelable(UiComponentContainer.RESULT_ERROR)).ifPresent(new B(this, 0));
        }
    }

    public void m() {
        a((PaymentData) null, (CustomSheetPaymentInfo) null);
    }

    public void n() {
        Logger.warning("Checkout was canceled");
        Logger.sendLogs();
        a(101, (Transaction) null, (PaymentError) null);
    }

    public void o() {
        s();
    }

    @Override // androidx.fragment.app.N, e.n, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 700) {
            a(i11 == -1);
        } else {
            if (i10 != 777) {
                return;
            }
            try {
                a(i11, intent);
            } catch (Exception e10) {
                a((Transaction) null, e10);
            }
        }
    }

    @Override // androidx.fragment.app.N, e.n, E1.AbstractActivityC0268h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.lifecycle.m0 store = getViewModelStore();
        androidx.lifecycle.i0 factory = getDefaultViewModelProviderFactory();
        AbstractC4845c defaultCreationExtras = getDefaultViewModelCreationExtras();
        Intrinsics.d(store, "store");
        Intrinsics.d(factory, "factory");
        Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
        Em.X x10 = new Em.X(store, factory, defaultCreationExtras);
        InterfaceC0848d D10 = A2.k.D(CheckoutViewModel.class);
        String u = D10.u();
        if (u == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        CheckoutViewModel checkoutViewModel = (CheckoutViewModel) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        this.f38791b = checkoutViewModel;
        if (checkoutViewModel.getCheckoutSettings() != null) {
            a();
        } else {
            Logger.error("checkout setting is null");
            b((Transaction) null, PaymentError.getCheckoutSettingsMissedError());
        }
    }

    @Override // l.AbstractActivityC4104k, androidx.fragment.app.N, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f38803p = new a(true);
        this.f38791b.getPaymentDetailsLiveData().observe(this, new C(0, this));
        getOnBackPressedDispatcher().a(this, this.f38803p);
    }

    @Override // l.AbstractActivityC4104k, androidx.fragment.app.N, android.app.Activity
    public void onStop() {
        super.onStop();
        this.f38803p.remove();
    }

    public void p() {
        s();
    }

    public void q() {
        UiComponentType uiComponentType = UiComponentType.PAYMENT_METHOD_SELECTION;
        String a2 = c0.a(uiComponentType, this.f38791b.requireCheckoutSettings());
        if (a2 == null) {
            this.f38792c.a(PaymentMethodSelectionFragment.newInstance(this.f38798i));
        } else {
            Bundle b7 = b(a2);
            b7.putParcelableArray(PaymentMethodSelectionUiComponentContainer.ARG_PAYMENT_METHODS, e());
            this.f38792c.a(uiComponentType.getContainerClass(), b7);
        }
    }

    public void t() {
        try {
            this.f38806s.a(new Transaction(this.f38800k));
        } catch (PaymentException e10) {
            Logger.error(e10);
            b((Transaction) null, e10.getError());
        }
    }

    public void u() throws PaymentException {
        if (this.f38799j == null) {
            this.f38799j = GooglePayHelper.getPaymentsClient(this, this.f38791b.requireCheckoutSettings().getProviderMode());
        }
        String googlePayPaymentDataRequestJson = this.f38791b.requireCheckoutSettings().getGooglePayPaymentDataRequestJson();
        PaymentDataRequest f6 = googlePayPaymentDataRequestJson != null ? PaymentDataRequest.f(googlePayPaymentDataRequestJson) : null;
        if (f6 == null) {
            throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_GOOGLEPAY, "Payment data request is invalid."));
        }
        AbstractC4918a.b(this.f38799j.d(f6), this, 777);
    }

    public abstract void w() throws PaymentException;

    private PaymentError d() {
        return new PaymentError(ErrorCode.ERROR_CODE_GOOGLEPAY, "Google Pay payment data is empty.");
    }

    private PaymentMethod[] e() {
        Token[] d7 = this.f38798i.d();
        String[] strArr = (String[]) this.f38798i.b().toArray(new String[0]);
        LinkedList linkedList = new LinkedList();
        Bundle labels = this.f38791b.requireBrandsValidation().getLabels();
        if (d7 != null) {
            for (Token token : d7) {
                linkedList.add(a(token.getPaymentBrand(), token, labels));
            }
        }
        for (String str : strArr) {
            linkedList.add(a(str, (Token) null, labels));
        }
        return (PaymentMethod[]) linkedList.toArray(new PaymentMethod[0]);
    }

    public void g(String str) {
        Utils.showCustomTabs(this, str);
    }

    public boolean c(String str) {
        if (str == null) {
            return false;
        }
        return Optional.ofNullable(this.f38791b.requireCheckoutSettings().getWpwlOptions()).map(new s0(str, 1)).isPresent();
    }

    public boolean d(String str) {
        return this.f38791b.requireBrandsValidation().isCardBrand(str);
    }

    public boolean f(String str) {
        if (CheckoutConstants.PaymentBrands.RATEPAY_INVOICE.equals(str) && !this.f38791b.requireCheckoutSettings().isShowBirthDate()) {
            return true;
        }
        if (CheckoutConstants.PaymentBrands.ACI_INSTANTPAY.equals(str)) {
            return !CheckoutConstants.DEFAULT_ACI_INSTANT_PAY_COUNTRY.equals((String) Optional.ofNullable(this.f38791b.requireCheckoutInfo().getCountryCode()).orElse(this.f38791b.requireCheckoutSettings().getAciInstantPayCountry()));
        }
        if (CheckoutConstants.PaymentBrands.BLIK.equals(str) && !this.f38791b.requireCheckoutSettings().isShowOtpEnabled()) {
            return true;
        }
        if (!CheckoutConstants.PaymentBrands.IDEAL.equals(str) || TextUtils.isEmpty(this.f38791b.requireCheckoutSettings().getIdealBankAccountCountry())) {
            return CheckoutConstants.PaymentBrands.b(str);
        }
        return true;
    }

    public String g() {
        return (String) Optional.ofNullable(this.f38791b.requireCheckoutSettings().getSamsungPayConfig()).map(new A(2)).orElse(null);
    }

    private void a() {
        androidx.fragment.app.k0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.b0(BaseFragment.class.getName(), this, new E(this, 7));
        supportFragmentManager.b0(PaymentMethodSelectionFragment.class.getName(), this, new E(this, 8));
        supportFragmentManager.b0(OrderSummaryFragment.class.getName(), this, new E(this, 9));
        supportFragmentManager.b0(PaymentInfoFragment.class.getName(), this, new E(this, 10));
        if (this.f38791b.requireCheckoutSettings().getUiComponentsConfig() != null || FeatureSwitch.isActivated(FeatureSwitch.DEFAULT_UI_COMPONENTS)) {
            a(supportFragmentManager);
        }
    }

    private boolean h() {
        return ((Boolean) Optional.ofNullable(this.f38800k).map(new A(0)).map(new A(3)).orElse(Boolean.FALSE)).booleanValue();
    }

    public void d(String str, Token token) {
        r();
        this.f38792c.a(CopyAndPayFragment.class, a(str, token != null));
    }

    private CustomSheetPaymentInfo c() {
        return (CustomSheetPaymentInfo) Optional.ofNullable(this.f38791b.requireCheckoutSettings().getSamsungPayConfig()).map(new A(7)).orElse(null);
    }

    private void c(String str, Token token) throws PaymentException {
        PaymentParams b7;
        String checkoutId = this.f38791b.requireCheckoutSettings().getCheckoutId();
        if (token != null) {
            b7 = new TokenPaymentParams(checkoutId, token.getTokenId(), str);
        } else {
            b7 = b(checkoutId, str);
        }
        a(b7, token != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(String str) {
        PaymentManager paymentManager = SamsungPayHelper.getPaymentManager(this, str);
        CustomSheetPaymentInfo c2 = c();
        if (c2 == null) {
            b((Transaction) null, PaymentError.getSamsungPayCustomSheetPaymentInfoError());
        } else {
            paymentManager.startInAppPayWithCustomSheet(c2, new c(paymentManager));
        }
    }

    private void e(String str) throws PaymentException {
        c(str, (Token) null);
    }

    private void a(androidx.fragment.app.k0 k0Var) {
        k0Var.b0(UiComponentContainer.getRequestKey(), this, new E(this, 4));
        k0Var.b0(PaymentMethodSelectionUiComponentContainer.getRequestKey(), this, new E(this, 5));
        k0Var.b0(PaymentDetailsUiComponentContainer.getRequestKey(), this, new E(this, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, Bundle bundle) {
        Transaction transaction = (Transaction) bundle.getParcelable(BaseFragment.TRANSACTION_RESULT_KEY);
        PaymentError paymentError = (PaymentError) bundle.getParcelable(BaseFragment.PAYMENT_ERROR_RESULT_KEY);
        if (paymentError != null) {
            b(transaction, paymentError);
        } else if (transaction != null) {
            a(transaction);
        } else {
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Bundle bundle, String str) {
        a(str, (Token) bundle.getParcelable("TOKEN_RESULT_KEY"));
    }

    public void b(Transaction transaction, PaymentError paymentError) {
        this.n = paymentError;
        if (this.f38791b.getCheckoutSettings() != null) {
            Logger.error(paymentError.getErrorCode() + " - " + paymentError.getErrorMessage());
            Logger.sendLogs();
        }
        a(102, transaction, paymentError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Bundle bundle, Object obj) {
        a((PaymentParams) obj, bundle.getBoolean("TOKENIZED_RESULT_KEY", false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PaymentError paymentError) {
        b((Transaction) null, paymentError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Bundle bundle, PaymentParams paymentParams) {
        a(paymentParams, bundle.containsKey(PaymentDetailsUiComponentContainer.RESULT_TOKENIZED));
    }

    public void b(ProcessorActivityResult processorActivityResult) {
        Transaction transaction = processorActivityResult.getTransaction();
        if (processorActivityResult.getPaymentError() != null) {
            b(processorActivityResult.getTransaction(), processorActivityResult.getPaymentError());
        } else if (transaction == null) {
            b((Transaction) null, PaymentError.getCashAppPayError("Transaction is null"));
        } else {
            a(transaction);
        }
    }

    public void a(Transaction transaction) {
        Logger.sendLogs();
        a(100, transaction, (PaymentError) null);
    }

    public void a(PaymentParams paymentParams, boolean z5) {
        this.f38800k = paymentParams;
        String paymentBrand = paymentParams.getPaymentBrand();
        if (this.f38792c.b() instanceof KlarnaInlinePaymentInfoFragment) {
            try {
                w();
                return;
            } catch (Exception e10) {
                a((Transaction) null, e10);
                return;
            }
        }
        if (this.f38801l.a(paymentBrand, z5)) {
            this.f38801l.a(this, new E(this, 0));
            return;
        }
        if (!i()) {
            o();
        }
        m();
    }

    private Bundle b(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(UiComponentContainer.ARG_UI_COMPONENT_CLASS_NAME, str);
        bundle.putParcelable("checkoutSettings", this.f38791b.requireCheckoutSettings());
        Optional.ofNullable((CheckoutInfo) this.f38791b.getCheckoutInfoLiveData().getValue()).ifPresent(new D(0, bundle));
        return bundle;
    }

    public void a(PaymentMethod paymentMethod) {
        a(paymentMethod.getBrand(), paymentMethod.getToken());
    }

    private Optional<SamsungPayConfig.CardInfoUpdateListener> b() {
        return Optional.ofNullable(this.f38791b.requireCheckoutSettings().getSamsungPayConfig()).map(new A(1));
    }

    public void a(String str, Token token) {
        try {
            if (CheckoutMsdkUi.HYBRID.equals(this.f38791b.requireCheckoutInfo().getMsdkUi()) && d(str)) {
                d(str, token);
                return;
            }
            if (CheckoutConstants.PaymentBrands.GOOGLEPAY.equals(str)) {
                u();
                return;
            }
            if (CheckoutConstants.PaymentBrands.SAMSUNGPAY.equals(str)) {
                v();
                return;
            }
            if (c(str)) {
                e(str);
                return;
            }
            if (f(str)) {
                b(str, token);
                return;
            }
            UiComponentType a2 = c0.a(str, token, d(str));
            String str2 = (String) Optional.ofNullable(a2).map(new o0(1, this)).orElse(null);
            if (str2 != null) {
                a(a2.getContainerClass(), str2, str, token);
                return;
            }
            PaymentInfoFragment a10 = C2713x.a(str, d(str));
            if (a10 != null) {
                a(a10, str, token, (Transaction) null);
            } else {
                b(str, token);
            }
        } catch (Exception e10) {
            a((Transaction) null, e10);
        }
    }

    private void b(String str, Token token) throws PaymentException {
        c(str, token);
    }

    private PaymentParams b(String str, String str2) throws PaymentException {
        if (CheckoutConstants.PaymentBrands.PAYTRAIL.equals(str2)) {
            return BankAccountPaymentParams.createPaytrailPaymentParams(str);
        }
        if (CheckoutConstants.PaymentBrands.b(str2) && LibraryHelper.isKlarnaAvailable) {
            return new KlarnaInlinePaymentParams(str, str2);
        }
        if (CheckoutConstants.PaymentBrands.INICIS.equals(str2)) {
            return new InicisPaymentParams(str, str2);
        }
        if (CheckoutConstants.PaymentBrands.a(str2) && LibraryHelper.isAfterpayPacificAvailable) {
            if (CheckoutConstants.PaymentBrands.CLEARPAY.equals(str2)) {
                return new ClearpayPaymentParams(str);
            }
            return new AfterpayPacificPaymentParams(str);
        }
        if (CheckoutConstants.PaymentBrands.CASH_APP_PAY.equals(str2)) {
            return new CashAppPayPaymentParams(str, (CashAppPayConfig) Optional.ofNullable(this.f38791b.requireCheckoutSettings().getBrandConfig()).map(new A(9)).orElseThrow(new G(2)));
        }
        if (CheckoutConstants.PaymentBrands.IDEAL.equals(str2)) {
            return BankAccountPaymentParams.createIdealTwoPaymentParams(str, (String) Optional.ofNullable(this.f38791b.requireCheckoutSettings().getIdealBankAccountCountry()).orElse(IdealPaymentParams.DEFAULT_COUNTRY));
        }
        if (CheckoutConstants.PaymentBrands.AFFIRM.equals(str2)) {
            return new AffirmPaymentParams(str, this.f38791b.requireCheckoutSettings().getProviderMode());
        }
        return new PaymentParams(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String a(UiComponentType uiComponentType) {
        return c0.a(uiComponentType, this.f38791b.requireCheckoutSettings());
    }

    public void a(boolean z5) {
        if (z5) {
            C2715z c2715z = new C2715z(this.f38800k);
            c2715z.a();
            this.f38800k = c2715z.b();
            if (!i()) {
                o();
            }
            m();
            return;
        }
        if (this.f38792c.g()) {
            return;
        }
        n();
    }

    public void a(PaymentData paymentData) {
        a(paymentData, (CustomSheetPaymentInfo) null);
    }

    public void a(CustomSheetPaymentInfo customSheetPaymentInfo) {
        a((PaymentData) null, customSheetPaymentInfo);
    }

    private void a(PaymentData paymentData, CustomSheetPaymentInfo customSheetPaymentInfo) {
        this.f38794e = false;
        List<Warning> a2 = a(this.f38800k);
        OnBeforeSubmitCallback onBeforeSubmitCallback = this.f38791b.requireCheckoutSettings().getOnBeforeSubmitCallback();
        if (onBeforeSubmitCallback != null) {
            a(onBeforeSubmitCallback, paymentData, customSheetPaymentInfo, a2);
            return;
        }
        if (this.f38796g != null) {
            a(paymentData, customSheetPaymentInfo, a2);
            return;
        }
        if (h()) {
            t();
            return;
        }
        try {
            w();
        } catch (Exception e10) {
            a((Transaction) null, e10);
        }
    }

    public void a(PaymentDetails paymentDetails) {
        try {
            if (!paymentDetails.isCanceled()) {
                String checkoutId = paymentDetails.getCheckoutId();
                if (!TextUtils.isEmpty(checkoutId)) {
                    Logger.setCurrentCheckoutId(checkoutId);
                    a(checkoutId);
                }
                OrderSummary orderSummary = paymentDetails.getOrderSummary();
                String currencyCode = this.f38791b.requireCheckoutInfo().getCurrencyCode();
                if (CheckoutConstants.PaymentBrands.GOOGLEPAY.equals(this.f38800k.getPaymentBrand()) && orderSummary != null && currencyCode != null) {
                    this.f38794e = true;
                    a(orderSummary, currencyCode);
                    return;
                } else {
                    if (CheckoutConstants.PaymentBrands.AFFIRM.equals(this.f38800k.getPaymentBrand())) {
                        t();
                        return;
                    }
                    if (c(this.f38800k.getPaymentBrand()) && (CheckoutConstants.PaymentBrands.AFTERPAY_PACIFIC.equals(this.f38800k.getPaymentBrand()) || CheckoutConstants.PaymentBrands.ONEY.equals(this.f38800k.getPaymentBrand()))) {
                        this.f38794e = true;
                        d(this.f38800k.getPaymentBrand(), (Token) null);
                        return;
                    } else {
                        w();
                        return;
                    }
                }
            }
            throw new PaymentException(PaymentError.getTransactionAbortedError());
        } catch (Exception e10) {
            a((Transaction) null, e10);
        }
    }

    public List<Warning> a(PaymentParams paymentParams) {
        if (!LibraryHelper.isThreeDS2Available) {
            return null;
        }
        if (!(paymentParams instanceof BaseCardPaymentParams) && !(paymentParams instanceof GooglePayPaymentParams)) {
            return null;
        }
        try {
            return this.f38790a.getThreeDS2Warnings();
        } catch (PaymentException e10) {
            Logger.error("CheckoutUI", "Failed to get ThreeDS warnings.", e10);
            return null;
        }
    }

    private void a(int i10, Intent intent) throws PaymentException {
        if (i10 != -1) {
            if (i10 == 0) {
                n();
                return;
            } else {
                if (i10 == 1) {
                    throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_GOOGLEPAY, a(intent)));
                }
                return;
            }
        }
        if (intent != null) {
            PaymentData f6 = PaymentData.f(intent);
            if (f6 != null) {
                o();
                b(f6);
                this.f38800k = CheckoutHelper.a(this.f38791b.requireCheckoutSettings().getCheckoutId(), f6, this.f38791b.b(), this.f38791b.requireCheckoutSettings().getGooglePaySubmit());
                a(f6);
                return;
            }
            throw new PaymentException(d());
        }
        throw new PaymentException(d());
    }

    private String a(Intent intent) {
        String str;
        Status a2 = AbstractC4918a.a(intent);
        return (a2 == null || (str = a2.f28744b) == null) ? "Google Pay error with no status message" : str;
    }

    public void a(int i10) {
        Transaction transaction;
        String str;
        Logger.info("AfterpayPacific result code: " + i10);
        Transaction transaction2 = null;
        try {
            transaction = (Transaction) Optional.ofNullable((TransactionResult) this.f38791b.getTransactionResultLiveData().getValue()).map(new A(8)).orElseThrow(new G(0));
        } catch (PaymentException e10) {
            e = e10;
        }
        try {
            if (i10 == -1) {
                str = transaction.getBrandSpecificInfo().get("callbackUrl");
            } else {
                str = transaction.getBrandSpecificInfo().get("failureCallbackUrl");
            }
            this.f38791b.sendAfterpayPacificCallback((String) Optional.ofNullable(str).orElseThrow(new G(1)), CheckoutHelper.getShopperResultUrl(), transaction);
        } catch (PaymentException e11) {
            e = e11;
            transaction2 = transaction;
            b(transaction2, e.getError());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(PaymentManager paymentManager, CardInfo cardInfo, CustomSheet customSheet) {
        try {
            b().ifPresent(new F(3, cardInfo, customSheet));
            paymentManager.updateSheet(customSheet);
        } catch (Exception e10) {
            a((Transaction) null, new PaymentException(PaymentError.getSamsungPayCardInfoUpdatedError(e10)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CustomSheetPaymentInfo customSheetPaymentInfo, String str) {
        try {
            Logger.info("SamsungPay", "PaymentCredential: " + str);
            o();
            this.f38800k = new SamsungPayPaymentParams(this.f38791b.requireCheckoutSettings().getCheckoutId(), str);
            a(customSheetPaymentInfo);
        } catch (Exception unused) {
            a((Transaction) null, new PaymentException(PaymentError.getSamsungPayCustomSheetPaymentInfoError()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, Bundle bundle) {
        if (i10 == -7) {
            n();
        } else {
            a((Transaction) null, new PaymentException(PaymentError.getSamsungPayTokenError(i10, bundle)));
        }
    }

    public void a(ProcessorActivityResult processorActivityResult) {
        if (processorActivityResult.getPaymentError() != null) {
            b(processorActivityResult.getTransaction(), processorActivityResult.getPaymentError());
            return;
        }
        Transaction transaction = processorActivityResult.getTransaction();
        if (transaction == null) {
            b((Transaction) null, PaymentError.getAffirmError("Transaction is null."));
            return;
        }
        this.f38800k = transaction.getPaymentParams();
        try {
            w();
        } catch (PaymentException e10) {
            Logger.error(e10);
            b(transaction, e10.getError());
        }
    }

    private PaymentMethod a(String str, Token token, Bundle bundle) {
        return new PaymentMethod.Builder(str, a(str, bundle)).setToken(token).setCard(this.f38791b.requireBrandsValidation().isCardBrand(str)).build();
    }

    private String a(String str, Bundle bundle) {
        int c2 = C2697g.c(this, str);
        if (c2 != 0) {
            return getString(c2);
        }
        String string = bundle.getString(str);
        return TextUtils.isEmpty(string) ? Utils.formatPaymentBrandString(str) : string;
    }

    public void a(androidx.fragment.app.I i10, String str, Token token, Transaction transaction) {
        r();
        i10.setArguments(a(str, token, transaction, f()));
        this.f38792c.a(i10);
    }

    private void a(Class<? extends androidx.fragment.app.I> cls, String str, String str2, Token token) {
        r();
        this.f38792c.a(cls, a(str, str2, token));
    }

    private Bundle a(String str, String str2, Token token) {
        Bundle b7 = b(str);
        b7.putParcelable("brandsValidation", this.f38791b.requireBrandsValidation());
        b7.putString(PaymentDetailsUiComponentContainer.ARG_PAYMENT_BRAND, str2);
        b7.putParcelable(PaymentDetailsUiComponentContainer.ARG_PAYMENT_TOKEN, token);
        b7.putBoolean(PaymentDetailsUiComponentContainer.ARG_SKIP_PAYMENT_METHOD_SELECTION, this.f38792c.k());
        return b7;
    }

    public void a(OrderSummary orderSummary, String str) {
        this.f38792c.a(OrderSummaryFragment.newInstance(orderSummary, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WpwlOptions a(String str, Map map) {
        return (WpwlOptions) map.get(str);
    }

    public void a(Transaction transaction, Exception exc) {
        PaymentError unexpectedExceptionError;
        if (exc instanceof PaymentException) {
            unexpectedExceptionError = ((PaymentException) exc).getError();
        } else {
            unexpectedExceptionError = PaymentError.getUnexpectedExceptionError(exc);
        }
        b(transaction, unexpectedExceptionError);
    }

    private void a(OnBeforeSubmitCallback onBeforeSubmitCallback, PaymentData paymentData, CustomSheetPaymentInfo customSheetPaymentInfo, List<Warning> list) {
        this.f38791b.onBeforeSubmit(onBeforeSubmitCallback, CheckoutHelper.a(this.f38800k.getCheckoutId(), this.f38800k.getPaymentBrand(), paymentData, customSheetPaymentInfo, list));
    }

    private void a(PaymentData paymentData, CustomSheetPaymentInfo customSheetPaymentInfo, List<Warning> list) {
        sendBroadcast(CheckoutHelper.a(this, this.f38796g, this.f38800k, paymentData, customSheetPaymentInfo, list));
    }

    public void a(String str) {
        String checkoutId = this.f38800k.getCheckoutId();
        String resourcePath = this.f38791b.requireCheckoutInfo().getResourcePath();
        if (str.equals(checkoutId)) {
            return;
        }
        this.f38800k.setCheckoutId(str);
        this.f38791b.requireCheckoutSettings().setCheckoutId(str);
        if (resourcePath != null) {
            this.f38791b.requireCheckoutInfo().setResourcePath(resourcePath.replace(checkoutId, str));
        }
        a(checkoutId, str);
    }

    private static void a(String str, String str2) {
        Logger.info("Checkout id was changed:\nNew checkout id: " + str2 + "\nOld checkout id: " + str);
    }

    private Bundle a(String str, Token token, Transaction transaction, Connect.ProviderMode providerMode) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.oppwa.mobile.connect.checkout.dialog.EXTRA_CHECKOUT_SETTINGS", this.f38791b.requireCheckoutSettings());
        bundle.putParcelable("com.oppwa.mobile.connect.checkout.dialog.EXTRA_CHECKOUT_INFO", this.f38791b.requireCheckoutInfo());
        bundle.putParcelable("com.oppwa.mobile.connect.checkout.dialog.EXTRA_BRANDS_VALIDATION", this.f38791b.requireBrandsValidation());
        bundle.putString(CheckoutActivity.EXTRA_PAYMENT_BRAND, str);
        bundle.putParcelable("com.oppwa.mobile.connect.checkout.dialog.EXTRA_TOKEN", token);
        bundle.putBoolean("com.oppwa.mobile.connect.checkout.dialog.EXTRA_SKIP_PAYMENT_METHOD_SELECTION_SCREEN", this.f38792c.k());
        if (providerMode != null) {
            bundle.putString("com.oppwa.mobile.connect.checkout.dialog.EXTRA_PROVIDER_MODE", providerMode.name());
        }
        if (transaction != null) {
            bundle.putParcelable("com.oppwa.mobile.connect.checkout.dialog.EXTRA_TRANSACTION", transaction);
        }
        return bundle;
    }

    private Bundle a(String str, boolean z5) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("checkoutSettings", this.f38791b.requireCheckoutSettings());
        bundle.putString(CopyAndPayFragment.BRAND_KEY, str);
        bundle.putBoolean(CopyAndPayFragment.IS_PAYMENT_SELECTION_SKIPPED_KEY, this.f38792c.k());
        if (d(str)) {
            bundle.putParcelable("brandsValidation", this.f38791b.requireBrandsValidation());
            bundle.putStringArray(CopyAndPayFragment.CARD_BRANDS_KEY, this.f38798i.b(this.f38791b.requireBrandsValidation()));
            bundle.putBoolean(CopyAndPayFragment.IS_TOKEN_KEY, z5);
        }
        return bundle;
    }

    private void a(int i10, Transaction transaction, PaymentError paymentError) {
        this.f38802o = i10;
        setResult(i10, a(transaction, paymentError));
        C2696f c2696f = this.f38792c;
        if (c2696f != null) {
            c2696f.a();
        } else {
            finish();
        }
    }
}
