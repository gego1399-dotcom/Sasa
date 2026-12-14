package com.oppwa.mobile.connect.provider;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.nsoftware.ipworks3ds.sdk.ThreeDS2Service;
import com.nsoftware.ipworks3ds.sdk.Warning;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.exception.ErrorCode;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.CheckoutData;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.provider.ThreeDS2Info;
import com.oppwa.mobile.connect.provider.listener.BinInfoListener;
import com.oppwa.mobile.connect.provider.listener.ResponseListener;
import com.oppwa.mobile.connect.provider.model.BinInfo;
import com.oppwa.mobile.connect.provider.threeds.v2.ThreeDS2TransactionManager;
import com.oppwa.mobile.connect.provider.threeds.v2.model.ThreeDSConfig;
import com.oppwa.mobile.connect.utils.FeatureSwitch;
import com.oppwa.mobile.connect.utils.LibraryHelper;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes4.dex */
public class OppPaymentProvider extends c {

    /* renamed from: c, reason: collision with root package name */
    private a f39817c;

    /* renamed from: d, reason: collision with root package name */
    private ThreeDSWorkflowListener f39818d;

    /* renamed from: e, reason: collision with root package name */
    private PaymentError f39819e;

    /* renamed from: f, reason: collision with root package name */
    private CountDownLatch f39820f;

    public OppPaymentProvider(Context context, Connect.ProviderMode providerMode) {
        super(context, providerMode);
        this.f39817c = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String[] strArr, ITransactionListener iTransactionListener) {
        try {
            iTransactionListener.brandsValidationRequestSucceeded(this.f39817c.a(this.f39853a, str, strArr));
        } catch (PaymentException e10) {
            iTransactionListener.brandsValidationRequestFailed(e10.getError());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ThreeDSConfig b() {
        return new ThreeDSConfig.Builder().build();
    }

    public void c(Transaction transaction) throws PaymentException {
        if (transaction.getRedirectUrl() != null) {
            a(transaction.getRedirectUrl(), (String) null, transaction.getPaymentParams().getCheckoutId());
        }
    }

    public boolean d(Transaction transaction) {
        return transaction.getThreeDS2Info() != null;
    }

    public void e(Transaction transaction) throws PaymentException {
        ThreeDS2Info.ThreeDSFlow requireThreeDSFlow = transaction.requireThreeDS2Info().requireThreeDSFlow();
        Logger.info("ThreeDSFlow: " + requireThreeDSFlow);
        if (requireThreeDSFlow == ThreeDS2Info.ThreeDSFlow.APP || requireThreeDSFlow == ThreeDS2Info.ThreeDSFlow.APPONLY) {
            a();
            a(transaction, requireThreeDSFlow == ThreeDS2Info.ThreeDSFlow.APPONLY);
        } else if (requireThreeDSFlow == ThreeDS2Info.ThreeDSFlow.WEB) {
            c(transaction);
        }
    }

    @Override // com.oppwa.mobile.connect.provider.c, com.oppwa.mobile.connect.provider.IPaymentProvider
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.oppwa.mobile.connect.provider.c, com.oppwa.mobile.connect.provider.IPaymentProvider
    public /* bridge */ /* synthetic */ Connect.ProviderMode getProviderMode() {
        return super.getProviderMode();
    }

    public List<Warning> getThreeDS2Warnings() throws PaymentException {
        return a((ThreeDSConfig) Optional.ofNullable(this.f39818d).map(new f(1)).orElseGet(new com.oppwa.mobile.connect.payment.token.a(14))).getWarnings();
    }

    @Override // com.oppwa.mobile.connect.provider.IPaymentProvider
    public void registerTransaction(Transaction transaction, ITransactionListener iTransactionListener) {
        sendTransaction(transaction, CheckoutConstants.ENDPOINT_REGISTRATION, iTransactionListener);
    }

    @Override // com.oppwa.mobile.connect.provider.IPaymentProvider
    public void requestBinInfo(String str, String str2, BinInfoListener binInfoListener) {
        new Thread(new La.e((Object) this, (Object) str2, (Object) str, (Object) binInfoListener, 8)).start();
    }

    @Override // com.oppwa.mobile.connect.provider.IPaymentProvider
    public void requestBrandsValidation(String str, String[] strArr, ITransactionListener iTransactionListener) {
        new Thread(new La.e(this, str, strArr, iTransactionListener, 10)).start();
    }

    @Override // com.oppwa.mobile.connect.provider.IPaymentProvider
    public void requestCheckoutData(String str, ResponseListener<CheckoutData> responseListener) {
        new Thread(new Ch.b(this, str, responseListener, 17)).start();
    }

    @Override // com.oppwa.mobile.connect.provider.IPaymentProvider
    public void requestCheckoutInfo(String str, ITransactionListener iTransactionListener) {
        Logger.setCurrentCheckoutId(str);
        new Thread(new Ch.b(this, str, iTransactionListener, 18)).start();
    }

    @Override // com.oppwa.mobile.connect.provider.IPaymentProvider
    @Deprecated
    public void requestIdealBanks(String str, IdealBanksListener idealBanksListener) {
        new Thread(new Ch.b(this, str, idealBanksListener, 15)).start();
    }

    @Override // com.oppwa.mobile.connect.provider.IPaymentProvider
    public void requestImages(String[] strArr, ITransactionListener iTransactionListener) {
        new Thread(new Ch.b(this, strArr, iTransactionListener, 16)).start();
    }

    @Override // com.oppwa.mobile.connect.provider.IPaymentProvider
    public void sendTransaction(Transaction transaction, String str, ITransactionListener iTransactionListener) {
        Logger.checkOutdatedFiles(getContext());
        Logger.setCurrentCheckoutId(transaction.getPaymentParams().getCheckoutId());
        transaction.getPaymentParams().setProviderMode(this.f39853a);
        new Thread(new La.e((Object) this, (Object) transaction, str, (Object) iTransactionListener, 9)).start();
    }

    @Override // com.oppwa.mobile.connect.provider.c, com.oppwa.mobile.connect.provider.IPaymentProvider
    public /* bridge */ /* synthetic */ void setProviderMode(Connect.ProviderMode providerMode) {
        super.setProviderMode(providerMode);
    }

    public void setThreeDSWorkflowListener(ThreeDSWorkflowListener threeDSWorkflowListener) {
        this.f39818d = threeDSWorkflowListener;
    }

    @Override // com.oppwa.mobile.connect.provider.IPaymentProvider
    public void submitTransaction(Transaction transaction, ITransactionListener iTransactionListener) {
        sendTransaction(transaction, CheckoutConstants.ENDPOINT_PAYMENT, iTransactionListener);
    }

    private Activity d() throws PaymentException {
        ThreeDSWorkflowListener threeDSWorkflowListener = this.f39818d;
        if (threeDSWorkflowListener == null) {
            throw new PaymentException(PaymentError.getThreeDS2Error("ThreeDSWorkflowListener is not set."));
        }
        if (threeDSWorkflowListener.onThreeDSChallengeRequired() != null) {
            return this.f39818d.onThreeDSChallengeRequired();
        }
        throw new PaymentException(PaymentError.getThreeDS2Error("ThreeDSWorkflowListener.onActivityRequired() returns null."));
    }

    public void b(Transaction transaction) throws PaymentException {
        if (((Boolean) Optional.ofNullable(this.f39818d).map(new f(1)).map(new f(2)).orElse(Boolean.FALSE)).booleanValue()) {
            a(transaction);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String[] strArr, ITransactionListener iTransactionListener) {
        try {
            iTransactionListener.imagesRequestSucceeded(this.f39817c.a(this.f39853a, strArr));
        } catch (PaymentException unused) {
            iTransactionListener.imagesRequestFailed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException c() {
        return new PaymentException(PaymentError.getThreeDS2Error("ThreeDSWorkflowListener can't be null"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, BinInfoListener binInfoListener) {
        PaymentError error;
        BinInfo binInfo = null;
        try {
            binInfo = this.f39817c.a(this.f39853a, str, str2);
            error = null;
        } catch (PaymentException e10) {
            error = e10.getError();
            Logger.error(error.getErrorMessage());
        }
        binInfoListener.onResult(binInfo, error);
    }

    private void b(String str) {
        int i10 = 0;
        Optional.ofNullable(str).map(new f(i10)).ifPresent(new g(i10));
    }

    private ThreeDSWorkflowListener e() throws PaymentException {
        return (ThreeDSWorkflowListener) Optional.ofNullable(this.f39818d).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(15));
    }

    private void b(String str, String str2, String str3) throws PaymentException {
        Activity onThreeDSChallengeRequired = e().onThreeDSChallengeRequired();
        Intent intent = new Intent(onThreeDSChallengeRequired, (Class<?>) AsyncPaymentActivity.class);
        intent.setFlags(268435456);
        intent.putExtra(AsyncPaymentActivity.EXTRA_REDIRECT_URL, str);
        intent.putExtra(AsyncPaymentActivity.EXTRA_THREEDS_METHOD_REDIRECT_URL, str2);
        intent.putExtra(AsyncPaymentActivity.EXTRA_CHECKOUT_ID, str3);
        onThreeDSChallengeRequired.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, IdealBanksListener idealBanksListener) {
        try {
            HashMap<String, String> c2 = this.f39817c.c(this.f39853a, str);
            if (c2 != null) {
                idealBanksListener.idealBanksRequestSucceeded(c2);
            } else {
                idealBanksListener.idealBanksRequestFailed();
            }
        } catch (PaymentException unused) {
            idealBanksListener.idealBanksRequestFailed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void a(java.lang.String r5, com.oppwa.mobile.connect.provider.ITransactionListener r6) {
        /*
            r4 = this;
            r0 = 0
            com.oppwa.mobile.connect.provider.a r1 = r4.f39817c     // Catch: java.lang.Throwable -> L11 com.oppwa.mobile.connect.exception.PaymentException -> L15
            com.oppwa.mobile.connect.provider.Connect$ProviderMode r2 = r4.f39853a     // Catch: java.lang.Throwable -> L11 com.oppwa.mobile.connect.exception.PaymentException -> L15
            com.oppwa.mobile.connect.payment.CheckoutInfo r5 = r1.b(r2, r5)     // Catch: java.lang.Throwable -> L11 com.oppwa.mobile.connect.exception.PaymentException -> L15
            java.lang.String r1 = r5.getLogLevel()     // Catch: java.lang.Throwable -> L11 com.oppwa.mobile.connect.exception.PaymentException -> L13
            r4.b(r1)     // Catch: java.lang.Throwable -> L11 com.oppwa.mobile.connect.exception.PaymentException -> L13
            goto L1d
        L11:
            r5 = move-exception
            goto L2a
        L13:
            r0 = move-exception
            goto L19
        L15:
            r5 = move-exception
            r3 = r0
            r0 = r5
            r5 = r3
        L19:
            com.oppwa.mobile.connect.exception.PaymentError r0 = r0.getError()     // Catch: java.lang.Throwable -> L11
        L1d:
            com.oppwa.mobile.connect.utils.Logger.sendLogs()
            if (r0 == 0) goto L26
            r6.paymentConfigRequestFailed(r0)
            goto L29
        L26:
            r6.paymentConfigRequestSucceeded(r5)
        L29:
            return
        L2a:
            com.oppwa.mobile.connect.utils.Logger.sendLogs()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oppwa.mobile.connect.provider.OppPaymentProvider.a(java.lang.String, com.oppwa.mobile.connect.provider.ITransactionListener):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, ResponseListener responseListener) {
        try {
            responseListener.onResult(this.f39817c.a(this.f39853a, str), null);
        } catch (PaymentException e10) {
            responseListener.onResult(null, e10.getError());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x005b, code lost:
    
        com.oppwa.mobile.connect.utils.Logger.sendLogs();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x005e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0054, code lost:
    
        r6.transactionFailed(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        if (r5 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0034, code lost:
    
        if (r5 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0058, code lost:
    
        r6.transactionCompleted(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void a(com.oppwa.mobile.connect.provider.Transaction r4, java.lang.String r5, com.oppwa.mobile.connect.provider.ITransactionListener r6) {
        /*
            r3 = this;
            com.oppwa.mobile.connect.provider.b r0 = com.oppwa.mobile.connect.provider.b.a()
            r0.a(r3)
            r0 = 0
            r3.f39819e = r0
            r3.b(r4)     // Catch: java.lang.Throwable -> L1e com.oppwa.mobile.connect.exception.PaymentException -> L20
            com.oppwa.mobile.connect.provider.a r1 = r3.f39817c     // Catch: java.lang.Throwable -> L1e com.oppwa.mobile.connect.exception.PaymentException -> L20
            com.oppwa.mobile.connect.provider.Connect$ProviderMode r2 = r3.f39853a     // Catch: java.lang.Throwable -> L1e com.oppwa.mobile.connect.exception.PaymentException -> L20
            r1.a(r2, r5, r4)     // Catch: java.lang.Throwable -> L1e com.oppwa.mobile.connect.exception.PaymentException -> L20
            boolean r5 = r3.d(r4)     // Catch: java.lang.Throwable -> L1e com.oppwa.mobile.connect.exception.PaymentException -> L20
            if (r5 == 0) goto L22
            r3.e(r4)     // Catch: java.lang.Throwable -> L1e com.oppwa.mobile.connect.exception.PaymentException -> L20
            goto L22
        L1e:
            r5 = move-exception
            goto L5f
        L20:
            r5 = move-exception
            goto L37
        L22:
            com.oppwa.mobile.connect.provider.b r5 = com.oppwa.mobile.connect.provider.b.a()
            r5.a(r0)
            r3.f39820f = r0
            com.oppwa.mobile.connect.payment.PaymentParams r5 = r4.getPaymentParams()
            r5.mask()
            com.oppwa.mobile.connect.exception.PaymentError r5 = r3.f39819e
            if (r5 == 0) goto L58
            goto L54
        L37:
            com.oppwa.mobile.connect.utils.Logger.error(r5)     // Catch: java.lang.Throwable -> L1e
            com.oppwa.mobile.connect.exception.PaymentError r5 = r5.getError()     // Catch: java.lang.Throwable -> L1e
            r3.f39819e = r5     // Catch: java.lang.Throwable -> L1e
            com.oppwa.mobile.connect.provider.b r5 = com.oppwa.mobile.connect.provider.b.a()
            r5.a(r0)
            r3.f39820f = r0
            com.oppwa.mobile.connect.payment.PaymentParams r5 = r4.getPaymentParams()
            r5.mask()
            com.oppwa.mobile.connect.exception.PaymentError r5 = r3.f39819e
            if (r5 == 0) goto L58
        L54:
            r6.transactionFailed(r4, r5)
            goto L5b
        L58:
            r6.transactionCompleted(r4)
        L5b:
            com.oppwa.mobile.connect.utils.Logger.sendLogs()
            return
        L5f:
            com.oppwa.mobile.connect.provider.b r1 = com.oppwa.mobile.connect.provider.b.a()
            r1.a(r0)
            r3.f39820f = r0
            com.oppwa.mobile.connect.payment.PaymentParams r0 = r4.getPaymentParams()
            r0.mask()
            com.oppwa.mobile.connect.exception.PaymentError r0 = r3.f39819e
            if (r0 == 0) goto L77
            r6.transactionFailed(r4, r0)
            goto L7a
        L77:
            r6.transactionCompleted(r4)
        L7a:
            com.oppwa.mobile.connect.utils.Logger.sendLogs()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oppwa.mobile.connect.provider.OppPaymentProvider.a(com.oppwa.mobile.connect.provider.Transaction, java.lang.String, com.oppwa.mobile.connect.provider.ITransactionListener):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Logger.LogLevel a(String str) {
        try {
            return Logger.LogLevel.valueOf(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public void a(Transaction transaction, boolean z5) throws PaymentException {
        ThreeDSWorkflowListener e10 = e();
        ThreeDS2TransactionManager threeDS2TransactionManager = null;
        try {
            ThreeDS2Info requireThreeDS2Info = transaction.requireThreeDS2Info();
            threeDS2TransactionManager = a(e10.onThreeDSConfigRequired());
            threeDS2TransactionManager.initialize(requireThreeDS2Info);
            String requireAuthRequest = threeDS2TransactionManager.requireAuthRequest();
            ThreeDS2Info a2 = this.f39817c.a(requireThreeDS2Info.requireCallbackUrl(), requireAuthRequest);
            transaction.setThreeDS2Info(a2);
            if (a2.isChallengeRequired()) {
                threeDS2TransactionManager.doChallenge(e10.onThreeDSChallengeRequired(), a2.requireAuthResponse(), a2.getChallengeCompletionCallbackUrl());
            }
        } catch (PaymentException e11) {
            if (FeatureSwitch.isActivated(FeatureSwitch.THREEDS_FALLBACK)) {
                if (a(e11, z5)) {
                    a(transaction, e11);
                    return;
                }
                throw e11;
            }
            throw e11;
        } finally {
            Optional.ofNullable(threeDS2TransactionManager).ifPresent(new g(1));
        }
    }

    private boolean a(PaymentException paymentException, boolean z5) {
        ErrorCode errorCode;
        return (z5 || (errorCode = paymentException.getError().getErrorCode()) == ErrorCode.ERROR_CODE_THREEDS2_CANCELED || errorCode == ErrorCode.ERROR_CODE_THREEDS2_TIMED_OUT) ? false : true;
    }

    private void a(Transaction transaction, Throwable th2) throws PaymentException {
        Logger.error(th2);
        Logger.info("Executing fallback to the WEB flow.");
        c(transaction);
    }

    public ThreeDS2TransactionManager a(ThreeDSConfig threeDSConfig) throws PaymentException {
        return new ThreeDS2TransactionManager(getContext().getApplicationContext(), ThreeDS2Service.INSTANCE, threeDSConfig);
    }

    public void a(String str, String str2, String str3) throws PaymentException {
        this.f39820f = new CountDownLatch(1);
        b(str, str2, str3);
        a(this.f39820f);
    }

    public void a(PaymentError paymentError) {
        this.f39819e = paymentError;
        CountDownLatch countDownLatch = this.f39820f;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    private void a(CountDownLatch countDownLatch) throws PaymentException {
        try {
            try {
                countDownLatch.await();
            } catch (InterruptedException e10) {
                throw new PaymentException(PaymentError.getUnexpectedExceptionError(e10));
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private void a() throws PaymentException {
        if (!LibraryHelper.isThreeDS2Available) {
            throw new PaymentException(PaymentError.getPaymentProviderInternalError("The ipworks3ds library is required for 3-D Secure 2 card transaction with APP flow"));
        }
    }

    public void a(Transaction transaction) throws PaymentException {
        d.a(d(), transaction.getPaymentParams());
    }
}
