package com.oppwa.mobile.connect.checkout.dialog;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.nsoftware.ipworks3ds.sdk.ThreeDS2Service;
import com.oppwa.mobile.connect.checkout.dialog.C2705o;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.checkout.meta.DisposableLiveData;
import com.oppwa.mobile.connect.checkout.meta.OnBeforeSubmitCallback;
import com.oppwa.mobile.connect.checkout.meta.PaymentDetails;
import com.oppwa.mobile.connect.checkout.meta.TransactionResultLiveData;
import com.oppwa.mobile.connect.exception.ErrorCode;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.BrandsValidation;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import com.oppwa.mobile.connect.payment.ImagesRequest;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.provider.HttpUtils;
import com.oppwa.mobile.connect.provider.ITransactionListener;
import com.oppwa.mobile.connect.provider.OppPaymentProvider;
import com.oppwa.mobile.connect.provider.ThreeDSWorkflowListener;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.threeds.v2.model.ThreeDSConfig;
import com.oppwa.mobile.connect.utils.LibraryHelper;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.Optional;
import s.C4757h;

/* loaded from: classes4.dex */
public class CheckoutViewModel extends androidx.lifecycle.f0 implements ITransactionListener {
    public static final String BRANDS_VALIDATION = "brandsValidation";
    public static final String CHECKOUT_INFO_KEY = "checkoutInfo";
    public static final String CHECKOUT_SETTINGS = "com.oppwa.mobile.connect.checkout.dialog.EXTRA_CHECKOUT_SETTINGS";
    public static final String TRANSACTION_PROCESSING_KEY = "transactionProcessing";

    /* renamed from: a, reason: collision with root package name */
    private final androidx.lifecycle.V f38875a;

    /* renamed from: b, reason: collision with root package name */
    private OppPaymentProvider f38876b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.lifecycle.J f38877c;

    /* renamed from: d, reason: collision with root package name */
    private final androidx.lifecycle.J f38878d;

    /* renamed from: e, reason: collision with root package name */
    private androidx.lifecycle.J f38879e;

    /* renamed from: f, reason: collision with root package name */
    private androidx.lifecycle.I f38880f;

    /* renamed from: g, reason: collision with root package name */
    private final androidx.lifecycle.J f38881g = new androidx.lifecycle.J();

    /* renamed from: h, reason: collision with root package name */
    private final androidx.lifecycle.J f38882h = new androidx.lifecycle.J();

    /* renamed from: i, reason: collision with root package name */
    private final DisposableLiveData<PaymentDetails> f38883i = new DisposableLiveData<>();

    /* renamed from: j, reason: collision with root package name */
    private boolean f38884j;

    /* renamed from: k, reason: collision with root package name */
    private String f38885k;

    /* renamed from: l, reason: collision with root package name */
    private final CheckoutSettings f38886l;

    public class a implements ThreeDSWorkflowListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f38887a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ThreeDSConfig f38888b;

        public a(Activity activity, ThreeDSConfig threeDSConfig) {
            this.f38887a = activity;
            this.f38888b = threeDSConfig;
        }

        @Override // com.oppwa.mobile.connect.provider.ThreeDSWorkflowListener
        public Activity onThreeDSChallengeRequired() {
            return this.f38887a;
        }

        @Override // com.oppwa.mobile.connect.provider.ThreeDSWorkflowListener
        public ThreeDSConfig onThreeDSConfigRequired() {
            return this.f38888b;
        }
    }

    public CheckoutViewModel(androidx.lifecycle.V v10) {
        this.f38875a = v10;
        this.f38884j = Boolean.TRUE.equals(v10.a(TRANSACTION_PROCESSING_KEY));
        this.f38886l = (CheckoutSettings) v10.a("com.oppwa.mobile.connect.checkout.dialog.EXTRA_CHECKOUT_SETTINGS");
        this.f38877c = v10.b("checkoutInfo");
        this.f38878d = v10.b("brandsValidation");
        if (this.f38884j) {
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(androidx.lifecycle.I i10) {
        androidx.lifecycle.H h6 = (androidx.lifecycle.H) i10.f21665c.r(TransactionResultLiveData.getInstance());
        if (h6 != null) {
            h6.f21662a.removeObserver(h6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException c() {
        return new IllegalStateException("BrandsValidation is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException d() {
        return new IllegalStateException("CheckoutInfo is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException e() {
        return new IllegalStateException("CheckoutSetting is null");
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void brandsValidationRequestFailed(PaymentError paymentError) {
        this.f38881g.postValue(paymentError);
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void brandsValidationRequestSucceeded(BrandsValidation brandsValidation) {
        brandsValidation.setBrandDetectionPriority(requireCheckoutSettings().getBrandDetectionPriority());
        this.f38878d.postValue(brandsValidation);
    }

    public androidx.lifecycle.G getAfterpayPacificResultLiveData() {
        return this.f38882h;
    }

    public BrandsValidation getBrandsValidation() {
        return (BrandsValidation) this.f38878d.getValue();
    }

    public androidx.lifecycle.G getBrandsValidationLiveData() {
        return this.f38878d;
    }

    public androidx.lifecycle.G getCheckoutInfoLiveData() {
        return this.f38877c;
    }

    public CheckoutSettings getCheckoutSettings() {
        return this.f38886l;
    }

    public androidx.lifecycle.G getImagesRequestLiveData(String[] strArr, OppPaymentProvider oppPaymentProvider) throws PaymentException {
        if (this.f38879e == null) {
            this.f38879e = new androidx.lifecycle.J();
            oppPaymentProvider.requestImages(strArr, this);
        }
        return this.f38879e;
    }

    public DisposableLiveData<PaymentDetails> getPaymentDetailsLiveData() {
        return this.f38883i;
    }

    public androidx.lifecycle.G getPaymentErrorLiveData() {
        return this.f38881g;
    }

    public androidx.lifecycle.G getTransactionResultLiveData() {
        if (this.f38880f == null) {
            androidx.lifecycle.I i10 = new androidx.lifecycle.I();
            C4757h c4757h = new C4757h();
            i10.f21665c = c4757h;
            this.f38880f = i10;
            TransactionResultLiveData transactionResultLiveData = TransactionResultLiveData.getInstance();
            C c2 = new C(2, this);
            if (transactionResultLiveData == null) {
                throw new NullPointerException("source cannot be null");
            }
            androidx.lifecycle.H h6 = new androidx.lifecycle.H(transactionResultLiveData, c2);
            androidx.lifecycle.H h10 = (androidx.lifecycle.H) c4757h.n(transactionResultLiveData, h6);
            if (h10 != null && h10.f21663b != c2) {
                throw new IllegalArgumentException("This source was already added with the different observer");
            }
            if (h10 == null && i10.hasActiveObservers()) {
                transactionResultLiveData.observeForever(h6);
            }
        }
        return this.f38880f;
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void imagesRequestFailed() {
        this.f38879e.postValue(null);
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void imagesRequestSucceeded(ImagesRequest imagesRequest) {
        this.f38879e.postValue(imagesRequest);
    }

    public void onBeforeSubmit(OnBeforeSubmitCallback onBeforeSubmitCallback, PaymentDetails paymentDetails) {
        onBeforeSubmitCallback.onBeforeSubmit(paymentDetails, new H(this));
    }

    @Override // androidx.lifecycle.f0
    public void onCleared() {
        super.onCleared();
        this.f38876b = null;
        Optional.ofNullable(this.f38880f).ifPresent(new Y());
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void paymentConfigRequestFailed(PaymentError paymentError) {
        this.f38881g.postValue(paymentError);
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void paymentConfigRequestSucceeded(CheckoutInfo checkoutInfo) {
        this.f38877c.postValue(checkoutInfo);
    }

    public void requestBrandsValidation(String str, String[] strArr, OppPaymentProvider oppPaymentProvider) {
        oppPaymentProvider.requestBrandsValidation(str, strArr, this);
    }

    public void requestCheckoutInfo(String str, OppPaymentProvider oppPaymentProvider) {
        oppPaymentProvider.requestCheckoutInfo(str, this);
    }

    public BrandsValidation requireBrandsValidation() {
        return (BrandsValidation) Optional.of(this.f38878d).map(new A(19)).orElseThrow(new G(11));
    }

    public CheckoutInfo requireCheckoutInfo() {
        return (CheckoutInfo) Optional.of(this.f38877c).map(new A(22)).orElseThrow(new G(13));
    }

    public CheckoutSettings requireCheckoutSettings() {
        return (CheckoutSettings) Optional.ofNullable(this.f38886l).orElseThrow(new G(12));
    }

    public void sendAfterpayPacificCallback(final String str, final String str2, final Transaction transaction) {
        new Thread(new Runnable() { // from class: com.oppwa.mobile.connect.checkout.dialog.X
            @Override // java.lang.Runnable
            public final void run() {
                CheckoutViewModel.this.a(str, str2, transaction);
            }
        }).start();
    }

    public void sendTransaction(Activity activity, ThreeDSConfig threeDSConfig, Transaction transaction, String str, OppPaymentProvider oppPaymentProvider) throws PaymentException {
        if (this.f38884j) {
            return;
        }
        a(true);
        a(activity, threeDSConfig, oppPaymentProvider);
        if (((Boolean) Optional.of(getCheckoutInfoLiveData()).map(new A(20)).map(new A(21)).orElse(Boolean.FALSE)).booleanValue() && LibraryHelper.isIovationAvailable) {
            a(activity.getApplicationContext(), transaction, str, oppPaymentProvider);
        } else {
            oppPaymentProvider.sendTransaction(transaction, str, this);
        }
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void transactionCompleted(Transaction transaction) {
        a(false);
        a(transaction, (PaymentError) null);
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void transactionFailed(Transaction transaction, PaymentError paymentError) {
        a(false);
        a(transaction, paymentError);
    }

    public String b() {
        return this.f38885k;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(String str, String str2, Transaction transaction) {
        this.f38882h.postValue(new TransactionResult(transaction, !HttpUtils.sendCallbackRequestToPaypipe(str, str2).booleanValue() ? new PaymentError(ErrorCode.ERROR_CODE_AFTERPAY_PACIFIC, Rh.C.p("Error sending request to: ", str2)) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(TransactionResult transactionResult) {
        this.f38880f.postValue(transactionResult);
    }

    private void a(Activity activity, ThreeDSConfig threeDSConfig, OppPaymentProvider oppPaymentProvider) {
        oppPaymentProvider.setThreeDSWorkflowListener(new a(activity, threeDSConfig));
    }

    private void a(Context context, final Transaction transaction, final String str, final OppPaymentProvider oppPaymentProvider) {
        new C2705o(context).a(new C2705o.a() { // from class: com.oppwa.mobile.connect.checkout.dialog.W
            @Override // com.oppwa.mobile.connect.checkout.dialog.C2705o.a
            public final void a(String str2) {
                CheckoutViewModel.this.a(transaction, oppPaymentProvider, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Transaction transaction, OppPaymentProvider oppPaymentProvider, String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            transaction.getPaymentParams().addParam("customer.browserFingerprint.value", str2);
        }
        oppPaymentProvider.sendTransaction(transaction, str, this);
    }

    private void a(Transaction transaction, PaymentError paymentError) {
        TransactionResult transactionResult = new TransactionResult(transaction, paymentError);
        androidx.lifecycle.I i10 = this.f38880f;
        if (i10 != null && i10.hasObservers()) {
            this.f38880f.postValue(transactionResult);
        } else {
            Logger.info("CheckoutActivity was destroyed in the background.");
            TransactionResultLiveData.getInstance().postValue(transactionResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(PaymentDetails paymentDetails) {
        this.f38883i.postValue(paymentDetails);
    }

    public void a(String str) {
        this.f38885k = str;
    }

    public OppPaymentProvider a(Context context, Connect.ProviderMode providerMode) {
        if (this.f38876b == null) {
            this.f38876b = new OppPaymentProvider(context, providerMode);
        }
        return this.f38876b;
    }

    private void a(boolean z5) {
        this.f38884j = z5;
        this.f38875a.d(TRANSACTION_PROCESSING_KEY, Boolean.valueOf(z5));
    }

    private void a() {
        if (LibraryHelper.isThreeDS2Available && ThreeDS2Service.wasTransactionKilled()) {
            this.f38881g.postValue(PaymentError.getThreeDS2Error("Failed to restore 3DS transaction state."));
        }
    }
}
