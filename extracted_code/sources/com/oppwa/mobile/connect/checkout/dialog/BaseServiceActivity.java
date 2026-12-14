package com.oppwa.mobile.connect.checkout.dialog;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.afterpay.android.Afterpay;
import com.afterpay.android.AfterpayEnvironment;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.wallet.IsReadyToPayRequest;
import com.google.android.gms.wallet.PaymentsClient;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.checkout.meta.AfterpayPacificConfig;
import com.oppwa.mobile.connect.checkout.meta.CheckoutCardBrandsDisplayMode;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.exception.ErrorCode;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.BrandsValidation;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import com.oppwa.mobile.connect.payment.ImagesRequest;
import com.oppwa.mobile.connect.payment.token.Token;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.provider.OppPaymentProvider;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.TransactionType;
import com.oppwa.mobile.connect.provider.threeds.v2.model.ThreeDSConfig;
import com.oppwa.mobile.connect.utils.LibraryHelper;
import com.oppwa.mobile.connect.utils.Logger;
import com.samsung.android.sdk.samsungpay.v2.StatusListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import tc.InterfaceC4870f;

/* loaded from: classes4.dex */
public abstract class BaseServiceActivity extends BaseActivity {

    /* renamed from: t, reason: collision with root package name */
    protected Transaction f38819t;

    public class a implements StatusListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f38820a;

        public a(CountDownLatch countDownLatch) {
            this.f38820a = countDownLatch;
        }

        public void onFail(int i10, Bundle bundle) {
            BaseServiceActivity.this.f38798i.b().remove(CheckoutConstants.PaymentBrands.SAMSUNGPAY);
            this.f38820a.countDown();
        }

        public void onSuccess(int i10, Bundle bundle) {
            int i11;
            if (i10 == 0) {
                BaseServiceActivity.this.f38798i.b().remove(CheckoutConstants.PaymentBrands.SAMSUNGPAY);
            } else if (i10 == 1 && (i11 = bundle.getInt(HiAnalyticsConstant.HaKey.BI_KEY_ERRORREASON)) != -356 && i11 != -357) {
                BaseServiceActivity.this.f38798i.b().remove(CheckoutConstants.PaymentBrands.SAMSUNGPAY);
            }
            this.f38820a.countDown();
        }
    }

    private Transaction A() throws PaymentException {
        C2715z c2715z = new C2715z(this.f38800k);
        c2715z.a(this.f38793d);
        c2715z.a(CheckoutHelper.getShopperResultUrl());
        return new Transaction(c2715z.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException E() {
        return new PaymentException(PaymentError.getAfterpayPacificError("AfterpayPacificConfig is not set."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F() {
        try {
            N();
        } catch (PaymentException e10) {
            a((Transaction) null, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        runOnUiThread(new K(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException H() {
        return new PaymentException(PaymentError.getPaymentProviderInternalError("Transaction is null."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException I() {
        return new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_PAYMENT_BRAND_INVALID, "Missing payment brand for Klarna inline flow"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException J() {
        return new PaymentException(PaymentError.getPaymentProviderInternalError("Klarna inline fragment is null"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException K() {
        return new PaymentException(PaymentError.getAfterpayPacificError("Currency is null."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException L() {
        return new PaymentException(PaymentError.getPaymentProviderInternalError("Endpoint can't be null"));
    }

    private void R() throws PaymentException {
        C2714y c2714y = this.f38798i;
        if (c2714y == null || c2714y.b().isEmpty()) {
            throw new PaymentException(this.f38793d == r.CHECKOUT_UI ? PaymentError.getNoAvailablePaymentMethodsError() : PaymentError.getPaymentMethodNotAvailableError());
        }
    }

    private void d(Transaction transaction) throws PaymentException {
        androidx.fragment.app.I b7 = this.f38792c.b();
        if (!(b7 instanceof BlikPaymentInfoFragment)) {
            throw new PaymentException(PaymentError.getBlikError("The Blik fragment is not presented."));
        }
        ((BlikPaymentInfoFragment) b7).continueWithPayment(transaction);
        this.f38794e = true;
    }

    private void e(Transaction transaction) {
        this.f38805r.a(transaction);
    }

    public void B() throws PaymentException {
        Transaction transaction = (Transaction) Optional.ofNullable(this.f38819t).orElseThrow(new G(4));
        transaction.setTransactionType(TransactionType.SYNC);
        this.f38819t = null;
        a(transaction);
    }

    public boolean C() {
        return this.f38798i.b().contains(CheckoutConstants.PaymentBrands.GOOGLEPAY) && LibraryHelper.isPlayServicesWalletAvailable;
    }

    public boolean D() {
        return this.f38798i.b().contains(CheckoutConstants.PaymentBrands.SAMSUNGPAY) && LibraryHelper.isSamsungPayAvailable;
    }

    public ThreeDSConfig M() {
        ThreeDSConfig threeDSConfig = (ThreeDSConfig) Optional.ofNullable(this.f38791b.requireCheckoutSettings().getThreeDS2Config()).orElse(new ThreeDSConfig.Builder().build());
        if (threeDSConfig.getLocale() != null || TextUtils.isEmpty(this.f38791b.requireCheckoutSettings().getLocale())) {
            return threeDSConfig;
        }
        ThreeDSConfig.Builder builder = new ThreeDSConfig.Builder(threeDSConfig);
        builder.setLocale(this.f38791b.requireCheckoutSettings().getLocale());
        return builder.build();
    }

    public void N() throws PaymentException {
        R();
        this.f38791b.getBrandsValidationLiveData().observe(this, new J(this, 5));
        CheckoutViewModel checkoutViewModel = this.f38791b;
        checkoutViewModel.requestBrandsValidation(checkoutViewModel.requireCheckoutSettings().getCheckoutId(), this.f38798i.c(), this.f38790a);
    }

    public void O() {
        this.f38791b.getCheckoutInfoLiveData().observe(this, new J(this, 4));
        CheckoutViewModel checkoutViewModel = this.f38791b;
        checkoutViewModel.requestCheckoutInfo(checkoutViewModel.requireCheckoutSettings().getCheckoutId(), this.f38790a);
    }

    public void P() throws PaymentException {
        this.f38791b.getImagesRequestLiveData(this.f38798i.c(), this.f38790a).observe(this, new J(this, 0));
    }

    public abstract void Q();

    public void a(CheckoutInfo checkoutInfo) {
        try {
            if (checkoutInfo == null) {
                throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PROVIDER_INTERNAL_ERROR, "CheckoutInfo is null"));
            }
            CheckoutSettings requireCheckoutSettings = this.f38791b.requireCheckoutSettings();
            Connect.ProviderMode providerMode = requireCheckoutSettings.getProviderMode();
            C2714y c2714y = new C2714y(requireCheckoutSettings.getPaymentBrands(), checkoutInfo.getTokens());
            this.f38798i = c2714y;
            c2714y.a(checkoutInfo, requireCheckoutSettings.isPaymentBrandsOrderUsedForTokens());
            this.f38798i.a(requireCheckoutSettings, this.f38801l.d());
            this.f38798i.a(requireCheckoutSettings.getKlarnaCountry(), providerMode);
            this.f38798i.a(providerMode, CheckoutHelper.getShopperResultUrl());
            String str = this.f38797h;
            if (str != null && !"CARD".equals(str)) {
                this.f38798i.b().add(this.f38797h);
            }
            this.f38798i.a(requireCheckoutSettings.getWpwlOptions(), requireCheckoutSettings.getAfterpayPacificConfig(), providerMode);
            this.f38798i.b(requireCheckoutSettings);
            this.f38798i.a(requireCheckoutSettings.getProviderMode());
            CompletableFuture.allOf((CompletableFuture[]) y().toArray(new CompletableFuture[0])).thenRun((Runnable) new K(this, 3));
        } catch (Exception e10) {
            a((Transaction) null, e10);
        }
    }

    public void b(PaymentError paymentError) {
        b((Transaction) null, paymentError);
    }

    public void c(Transaction transaction, PaymentError paymentError) throws PaymentException {
        if (this.f38792c.b() instanceof KlarnaInlinePaymentInfoFragment) {
            ((KlarnaInlinePaymentInfoFragment) this.f38792c.b()).continueWithPayment(transaction, paymentError);
            return;
        }
        if (TextUtils.isEmpty(transaction.getBrandSpecificInfo().get("clientToken")) || TextUtils.isEmpty(transaction.getBrandSpecificInfo().get("callbackUrl")) || TextUtils.isEmpty(transaction.getBrandSpecificInfo().get("failureCallbackUrl")) || TextUtils.isEmpty(transaction.getBrandSpecificInfo().get(Transaction.KLARNA_INLINE_INITIAL_TRANSACTION_ID))) {
            throw new PaymentException(PaymentError.getPaymentProviderInternalError("Klarna inline payments params are invalid"));
        }
        this.f38794e = true;
        String str = (String) Optional.ofNullable(transaction.getPaymentParams().getPaymentBrand()).orElseThrow(new G(7));
        a((androidx.fragment.app.I) Optional.ofNullable(C2713x.a(str, false)).orElseThrow(new G(8)), str, (Token) null, transaction);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseActivity
    public Connect.ProviderMode f() {
        OppPaymentProvider oppPaymentProvider = this.f38790a;
        if (oppPaymentProvider != null) {
            return oppPaymentProvider.getProviderMode();
        }
        return null;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseActivity, androidx.fragment.app.N, e.n, E1.AbstractActivityC0268h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f38791b.getCheckoutSettings() != null) {
            CheckoutSettings requireCheckoutSettings = this.f38791b.requireCheckoutSettings();
            Logger.setProviderMode(requireCheckoutSettings.getProviderMode());
            Logger.setCurrentCheckoutId(requireCheckoutSettings.getCheckoutId());
            this.f38790a = this.f38791b.a(getApplicationContext(), requireCheckoutSettings.getProviderMode());
        }
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseActivity, l.AbstractActivityC4104k, androidx.fragment.app.N, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f38791b.getPaymentErrorLiveData().observe(this, new J(this, 1));
        try {
            O();
        } catch (Exception e10) {
            a((Transaction) null, e10);
        }
        this.f38791b.getTransactionResultLiveData().observe(this, new J(this, 2));
        this.f38791b.getAfterpayPacificResultLiveData().observe(this, new J(this, 3));
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseActivity
    public void w() throws PaymentException {
        this.f38794e = false;
        this.f38791b.sendTransaction(this, M(), A(), (String) Optional.ofNullable(this.f38791b.requireCheckoutInfo().getEndpoint()).orElseThrow(new G(6)), this.f38790a);
        this.f38800k = null;
    }

    public void x() {
        Connect.ProviderMode f6 = f();
        this.f38799j = GooglePayHelper.getPaymentsClient(this, this.f38791b.requireCheckoutSettings().getProviderMode());
        H h6 = new H(this);
        String googlePayPaymentDataRequestJson = this.f38791b.requireCheckoutSettings().getGooglePayPaymentDataRequestJson();
        if (googlePayPaymentDataRequestJson == null) {
            if (f6 == Connect.ProviderMode.LIVE) {
                this.f38798i.b().remove(CheckoutConstants.PaymentBrands.GOOGLEPAY);
                return;
            } else {
                a((Transaction) null, new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_GOOGLEPAY, "GooglePayPaymentDataRequestJson is not set.")));
                return;
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            a(this.f38799j, googlePayPaymentDataRequestJson, h6);
            countDownLatch.countDown();
        } catch (PaymentException e10) {
            if (f6 == Connect.ProviderMode.LIVE) {
                this.f38798i.b().remove(CheckoutConstants.PaymentBrands.GOOGLEPAY);
            } else {
                a((Transaction) null, e10);
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            a((Transaction) null, e11);
        }
    }

    public List<CompletableFuture<Void>> y() {
        ArrayList arrayList = new ArrayList();
        if (C()) {
            arrayList.add(CompletableFuture.runAsync(new K(this, 1)));
        } else {
            this.f38798i.b().remove(CheckoutConstants.PaymentBrands.GOOGLEPAY);
        }
        if (D()) {
            arrayList.add(CompletableFuture.runAsync(new K(this, 2)));
            return arrayList;
        }
        this.f38798i.b().remove(CheckoutConstants.PaymentBrands.SAMSUNGPAY);
        return arrayList;
    }

    public void z() {
        Connect.ProviderMode f6 = f();
        if (g() == null) {
            if (f6 == Connect.ProviderMode.LIVE) {
                this.f38798i.b().remove(CheckoutConstants.PaymentBrands.SAMSUNGPAY);
                return;
            } else {
                a((Transaction) null, new PaymentException(PaymentError.getSamsungPayServiceIdError()));
                return;
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        SamsungPayHelper.getSamsungPay(this, g()).getSamsungPayStatus(new a(countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException e10) {
            a((Transaction) null, e10);
        }
    }

    private void f(Transaction transaction) throws PaymentException {
        String paymentBrand = transaction.getPaymentParams().getPaymentBrand();
        if (paymentBrand != null) {
            if (CheckoutConstants.PaymentBrands.b(paymentBrand) && LibraryHelper.isKlarnaAvailable) {
                c(transaction, (PaymentError) null);
                return;
            }
            if (paymentBrand.equals(CheckoutConstants.PaymentBrands.BANCONTACT_LINK)) {
                c(transaction);
                return;
            }
            if (CheckoutConstants.PaymentBrands.a(paymentBrand) && LibraryHelper.isAfterpayPacificAvailable) {
                b(transaction);
                return;
            } else if (paymentBrand.equals(CheckoutConstants.PaymentBrands.CASH_APP_PAY)) {
                e(transaction);
                return;
            } else if (paymentBrand.equals(CheckoutConstants.PaymentBrands.BLIK) && this.f38791b.requireCheckoutSettings().isShowOtpEnabled()) {
                d(transaction);
                return;
            }
        }
        if (transaction.getTransactionType() != TransactionType.ASYNC) {
            a(transaction);
            return;
        }
        String redirectUrl = transaction.getRedirectUrl();
        CheckoutHelper.b(redirectUrl);
        g(redirectUrl);
        this.f38819t = transaction;
    }

    public void b(TransactionResult transactionResult) {
        if (transactionResult.isHandled()) {
            return;
        }
        transactionResult.setHandled(true);
        Transaction transaction = transactionResult.getTransaction();
        PaymentError error = transactionResult.getError();
        try {
            if (error == null) {
                f(transaction);
            } else if (error.getErrorCode() == ErrorCode.ERROR_CODE_THREEDS2_CANCELED) {
                n();
            } else {
                d(transaction, error);
            }
        } catch (Exception e10) {
            a(transaction, e10);
        }
    }

    private void d(Transaction transaction, PaymentError paymentError) throws PaymentException {
        String paymentBrand = transaction.getPaymentParams().getPaymentBrand();
        if (CheckoutConstants.PaymentBrands.b(paymentBrand) && LibraryHelper.isKlarnaAvailable) {
            c(transaction, paymentError);
            return;
        }
        if (CheckoutConstants.PaymentBrands.a(paymentBrand) && LibraryHelper.isAfterpayPacificAvailable) {
            b(transaction);
        } else if (CheckoutConstants.PaymentBrands.BLIK.equals(paymentBrand) && this.f38791b.requireCheckoutSettings().isShowOtpEnabled()) {
            d(transaction);
        } else {
            b(transaction, paymentError);
        }
    }

    public void b(Transaction transaction) throws PaymentException {
        if (!TextUtils.isEmpty(transaction.getBrandSpecificInfo().get(Transaction.AFTERPAY_PACIFIC_REDIRECT_URL)) && !TextUtils.isEmpty(transaction.getBrandSpecificInfo().get("callbackUrl")) && !TextUtils.isEmpty(transaction.getBrandSpecificInfo().get("failureCallbackUrl"))) {
            a((AfterpayPacificConfig) Optional.ofNullable(this.f38791b.requireCheckoutSettings().getAfterpayPacificConfig()).orElseThrow(new G(3)));
            this.f38804q.a(transaction.getBrandSpecificInfo().get(Transaction.AFTERPAY_PACIFIC_REDIRECT_URL));
            return;
        }
        throw new PaymentException(PaymentError.getAfterpayPacificError("AfterpayPacific payments params are invalid."));
    }

    private void c(Transaction transaction) {
        String str = transaction.getBrandSpecificInfo().get(Transaction.BANCONTACT_LINK_APP_SCHEME_URL_KEY);
        if (TextUtils.isEmpty(str)) {
            b(transaction, PaymentError.getBancontactLinkAppSchemeUrlMissingError());
            return;
        }
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            this.f38819t = transaction;
        } catch (ActivityNotFoundException unused) {
            b(transaction, PaymentError.getBancontactLinkAppNotInstalledError());
        }
    }

    public void a(BrandsValidation brandsValidation) {
        try {
            if (brandsValidation != null) {
                this.f38798i.a(brandsValidation);
                R();
                this.f38792c.a(a(this.f38798i, brandsValidation));
                P();
                return;
            }
            throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PROVIDER_INTERNAL_ERROR, "BrandsValidation is null"));
        } catch (Exception e10) {
            a((Transaction) null, e10);
        }
    }

    public boolean a(C2714y c2714y, BrandsValidation brandsValidation) {
        if (this.f38793d == r.PAYMENT_BUTTON && !this.f38791b.requireCheckoutSettings().isBackButtonAvailable()) {
            return true;
        }
        if (c2714y.d() == null || c2714y.d().length <= 0) {
            return (c2714y.b().size() == 1 && this.f38797h != null) || (this.f38791b.requireCheckoutSettings().getCardBrandsDisplayMode() == CheckoutCardBrandsDisplayMode.GROUPED && c2714y.c(brandsValidation));
        }
        return false;
    }

    public void a(ImagesRequest imagesRequest) {
        ImageLoader.getInstance(this).a(imagesRequest);
        Q();
    }

    private void a(AfterpayPacificConfig afterpayPacificConfig) throws PaymentException {
        AfterpayEnvironment afterpayEnvironment;
        if (this.f38791b.requireCheckoutSettings().getProviderMode() == Connect.ProviderMode.LIVE) {
            afterpayEnvironment = AfterpayEnvironment.PRODUCTION;
        } else {
            afterpayEnvironment = AfterpayEnvironment.SANDBOX;
        }
        AfterpayEnvironment afterpayEnvironment2 = afterpayEnvironment;
        try {
            Afterpay.setConfiguration(afterpayPacificConfig.getMinimumAmount(), afterpayPacificConfig.getMaximumAmount(), (String) Optional.ofNullable(this.f38791b.requireCheckoutInfo().getCurrencyCode()).orElseThrow(new G(5)), afterpayPacificConfig.getLocale(), afterpayEnvironment2, afterpayPacificConfig.getConsumerLocale());
        } catch (Exception e10) {
            throw new PaymentException(PaymentError.getUnexpectedExceptionError(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(TransactionResult transactionResult) {
        if (transactionResult != null) {
            Transaction transaction = transactionResult.getTransaction();
            PaymentError error = transactionResult.getError();
            if (error != null) {
                b(transaction, error);
            } else {
                a(transaction);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Task task) {
        try {
            this.f38798i.a(task, this.f38791b.requireCheckoutSettings().getProviderMode());
        } catch (Exception e10) {
            a((Transaction) null, e10);
        }
    }

    public void a(PaymentsClient paymentsClient, String str, InterfaceC4870f interfaceC4870f) throws PaymentException {
        GooglePayHelper.a(paymentsClient, IsReadyToPayRequest.f(GooglePayHelper.a(str).toString()), interfaceC4870f);
    }
}
