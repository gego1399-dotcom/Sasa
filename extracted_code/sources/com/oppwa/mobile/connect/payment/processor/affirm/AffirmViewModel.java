package com.oppwa.mobile.connect.payment.processor.affirm;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.G;
import androidx.lifecycle.J;
import androidx.lifecycle.V;
import androidx.lifecycle.f0;
import com.affirm.android.Affirm;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.CheckoutData;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import com.oppwa.mobile.connect.payment.affirm.AffirmPaymentParams;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.provider.ITransactionListener;
import com.oppwa.mobile.connect.provider.OppPaymentProvider;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.listener.ResponseListener;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.Optional;

/* loaded from: classes4.dex */
public class AffirmViewModel extends f0 implements ITransactionListener {
    public static final String IS_AFFIRM_CHECKOUT_STARTED = "isAffirmCheckoutStarted";

    /* renamed from: a, reason: collision with root package name */
    private final V f39743a;

    /* renamed from: b, reason: collision with root package name */
    private final Transaction f39744b;

    /* renamed from: c, reason: collision with root package name */
    private OppPaymentProvider f39745c;

    /* renamed from: e, reason: collision with root package name */
    private CheckoutInfo f39747e;

    /* renamed from: f, reason: collision with root package name */
    private CheckoutData f39748f;

    /* renamed from: j, reason: collision with root package name */
    private boolean f39752j;

    /* renamed from: k, reason: collision with root package name */
    private final Affirm.CheckoutCallbacks f39753k = new a();

    /* renamed from: g, reason: collision with root package name */
    private final J f39749g = new J();

    /* renamed from: h, reason: collision with root package name */
    private final J f39750h = new J();

    /* renamed from: i, reason: collision with root package name */
    private final J f39751i = new J();

    /* renamed from: d, reason: collision with root package name */
    private com.oppwa.mobile.connect.payment.processor.affirm.a f39746d = new com.oppwa.mobile.connect.payment.processor.affirm.a();

    public class a implements Affirm.CheckoutCallbacks {
        public a() {
        }

        public void onAffirmCheckoutCancelled() {
            Logger.error("Affirm checkout is cancelled.");
            AffirmViewModel.this.f39750h.postValue(PaymentError.getAffirmError("Transaction is cancelled."));
        }

        public void onAffirmCheckoutError(String str) {
            Logger.error("Affirm checkout error: " + str);
            AffirmViewModel.this.f39750h.postValue(PaymentError.getAffirmError("Affirm checkout error: " + str));
        }

        public void onAffirmCheckoutSuccess(String str) {
            Logger.info("Affirm checkout is successful.");
            AffirmViewModel.this.setAffirmToken(str);
            AffirmViewModel.this.f39751i.postValue(AffirmViewModel.this.f39744b);
        }
    }

    public AffirmViewModel(V v10) {
        this.f39743a = v10;
        Transaction transaction = (Transaction) v10.a(AffirmProcessorActivity.TRANSACTION_EXTRA_KEY);
        this.f39744b = transaction;
        Optional.ofNullable(transaction).map(new h(5)).map(new h(6)).ifPresent(new f());
        this.f39752j = Boolean.TRUE.equals(v10.a(IS_AFFIRM_CHECKOUT_STARTED));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException d() {
        return new PaymentException(PaymentError.getAffirmError("Checkout data is null."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException e() {
        return new PaymentException(PaymentError.getAffirmError("Affirm config is invalid."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException f() {
        return new PaymentException(PaymentError.getPaymentProviderInternalError("Affirm config is invalid."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException g() {
        return new IllegalStateException("Payment provider is null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException h() {
        return new IllegalStateException("Transaction is null.");
    }

    private OppPaymentProvider i() {
        return (OppPaymentProvider) Optional.ofNullable(this.f39745c).orElseThrow(new b(3));
    }

    private Transaction j() {
        return (Transaction) Optional.ofNullable(this.f39744b).orElseThrow(new b(2));
    }

    private void k() throws PaymentException {
        Transaction transaction = this.f39744b;
        if (transaction == null) {
            throw new PaymentException(PaymentError.getAffirmError("Transaction is null."));
        }
        if (!(transaction.getPaymentParams() instanceof AffirmPaymentParams)) {
            throw new PaymentException(PaymentError.getAffirmError("Affirm payment params are invalid."));
        }
    }

    public G getAffirmCheckoutLiveData() {
        return this.f39749g;
    }

    public G getPaymentErrorLiveData() {
        return this.f39750h;
    }

    public Transaction getTransaction() {
        return this.f39744b;
    }

    public J getTransactionResultLiveData() {
        return this.f39751i;
    }

    public void handleAffirmCheckoutResult(int i10, int i11, Intent intent) {
        if (Affirm.handleCheckoutData(this.f39753k, i10, i11, intent)) {
            return;
        }
        Logger.error("Affirm handle checkout processing failed.");
    }

    public void init(Context context) throws PaymentException {
        if (this.f39752j) {
            return;
        }
        k();
        if (this.f39745c == null) {
            this.f39745c = new OppPaymentProvider(context, j().getPaymentParams().getProviderMode());
        }
        this.f39745c.requestCheckoutInfo(j().getPaymentParams().getCheckoutId(), this);
    }

    public boolean isAffirmCheckoutStarted() {
        return this.f39752j;
    }

    public boolean isVcnEnabled() throws PaymentException {
        return ((Boolean) Optional.ofNullable(this.f39747e).map(new h(9)).map(new h(10)).orElseThrow(new b(4))).booleanValue();
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void paymentConfigRequestFailed(PaymentError paymentError) {
        this.f39750h.postValue(paymentError);
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void paymentConfigRequestSucceeded(CheckoutInfo checkoutInfo) {
        this.f39747e = checkoutInfo;
        i().requestCheckoutData(j().getPaymentParams().getCheckoutId(), new ResponseListener() { // from class: com.oppwa.mobile.connect.payment.processor.affirm.e
            @Override // com.oppwa.mobile.connect.provider.listener.ResponseListener
            public final void onResult(Object obj, PaymentError paymentError) {
                AffirmViewModel.this.a((CheckoutData) obj, paymentError);
            }
        });
    }

    public void setAffirmCheckoutStarted(boolean z5) {
        this.f39752j = z5;
        this.f39743a.d(IS_AFFIRM_CHECKOUT_STARTED, Boolean.valueOf(z5));
    }

    public void setAffirmToken(String str) {
        ((AffirmPaymentParams) j().getPaymentParams()).setAffirmToken(str);
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void transactionCompleted(Transaction transaction) {
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public void transactionFailed(Transaction transaction, PaymentError paymentError) {
    }

    private void a(String str) {
        Affirm.initialize(new Affirm.Configuration.Builder(str).setEnvironment(a()).setLogLevel(Integer.MAX_VALUE).setMerchantName((String) Optional.ofNullable(this.f39748f).map(new h(7)).map(new h(8)).orElse(null)).build());
    }

    private void b() {
        try {
            Optional.ofNullable(this.f39747e).orElseThrow(new b(5));
            Optional.ofNullable(this.f39748f).orElseThrow(new b(6));
            a((String) Optional.of(this.f39747e).map(new h(9)).map(new h(4)).filter(new g(3)).orElseThrow(new b(1)));
            this.f39749g.postValue(this.f39746d.a(this.f39748f));
        } catch (PaymentException e10) {
            Logger.error(e10);
            e10.printStackTrace();
            this.f39750h.postValue(e10.getError());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException c() {
        return new PaymentException(PaymentError.getAffirmError("Checkout info is null."));
    }

    public Affirm.Environment a() {
        return Connect.ProviderMode.LIVE.equals(j().getPaymentParams().getProviderMode()) ? Affirm.Environment.PRODUCTION : Affirm.Environment.SANDBOX;
    }

    public void a(CheckoutData checkoutData, PaymentError paymentError) {
        if (paymentError != null) {
            this.f39750h.postValue(paymentError);
        } else {
            this.f39748f = checkoutData;
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(String str) {
        return !str.isEmpty();
    }
}
