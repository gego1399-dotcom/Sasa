package com.oppwa.mobile.connect.checkout.dialog;

import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.token.Token;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.HashMap;
import java.util.Map;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes4.dex */
public final class CheckoutActivity extends BaseServiceActivity {
    public static final String ACTION_ON_BEFORE_SUBMIT = "com.oppwa.mobile.connect.checkout.dialog.action.ACTION_ON_BEFORE_SUBMIT";
    public static final String CHECKOUT_PAYMENT_BUTTON_METHOD = "com.oppwa.mobile.connect.checkout.dialog.EXTRA_CHECKOUT_PAYMENT_BUTTON_METHOD";
    public static final String CHECKOUT_RECEIVER = "com.oppwa.mobile.connect.checkout.dialog.EXTRA_CHECKOUT_RECEIVER";
    public static final String CHECKOUT_RESULT_ERROR = "com.oppwa.mobile.connect.checkout.dialog.CHECKOUT_RESULT_ERROR";
    public static final String CHECKOUT_RESULT_RESOURCE_PATH = "com.oppwa.mobile.connect.checkout.dialog.CHECKOUT_RESULT_RESOURCE_PATH";
    public static final String CHECKOUT_RESULT_SETTINGS = "com.oppwa.mobile.connect.checkout.dialog.CHECKOUT_RESULT_SETTINGS";
    public static final String CHECKOUT_RESULT_TRANSACTION = "com.oppwa.mobile.connect.checkout.dialog.CHECKOUT_RESULT_TRANSACTION";
    public static final String CHECKOUT_SETTINGS = "com.oppwa.mobile.connect.checkout.dialog.EXTRA_CHECKOUT_SETTINGS";
    public static final String EXTRA_CHECKOUT_ID = "com.oppwa.mobile.connect.checkout.dialog.EXTRA_CHECKOUT_ID";
    public static final String EXTRA_GOOGLE_PAY_PAYMENT_DATA = "com.oppwa.mobile.connect.checkout.dialog.EXTRA_GOOGLE_PAY_PAYMENT_DATA";
    public static final String EXTRA_ORDER_SUMMARY = "com.oppwa.mobile.connect.checkout.dialog.EXTRA_ORDER_SUMMARY";
    public static final String EXTRA_PAYMENT_BRAND = "com.oppwa.mobile.connect.checkout.dialog.EXTRA_PAYMENT_BRAND";
    public static final String EXTRA_SAMSUNG_PAY_PAYMENT_DATA = "com.oppwa.mobile.connect.checkout.dialog.EXTRA_SAMSUNG_PAY_PAYMENT_DATA";
    public static final String EXTRA_SENDER_COMPONENT_NAME = "com.oppwa.mobile.connect.checkout.dialog.EXTRA_SENDER_COMPONENT_NAME";
    public static final String EXTRA_THREEDS_WARNINGS = "com.oppwa.mobile.connect.checkout.dialog.EXTRA_THREEDS_WARNINGS";
    public static final String EXTRA_TRANSACTION_ABORTED = "com.oppwa.mobile.connect.checkout.dialog.EXTRA_TRANSACTION_ABORTED";
    public static final int RESULT_CANCELED = 101;
    public static final int RESULT_ERROR = 102;
    public static final int RESULT_OK = 100;

    private void S() {
        HashMap hashMap = new HashMap();
        Map<String, Integer> customLogos = this.f38791b.requireCheckoutSettings().getCustomLogos();
        if (!customLogos.isEmpty()) {
            for (Map.Entry<String, Integer> entry : customLogos.entrySet()) {
                Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), entry.getValue().intValue());
                if (decodeResource != null) {
                    hashMap.put(entry.getKey(), decodeResource);
                }
            }
        }
        ImageCache.getInstance().a(hashMap);
    }

    private void T() {
        getWindow().setFlags(JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
    }

    private void V() {
        CheckoutSettings requireCheckoutSettings = this.f38791b.requireCheckoutSettings();
        if (requireCheckoutSettings.getThemeResId() != 0) {
            setTheme(requireCheckoutSettings.getThemeResId());
        }
        String locale = requireCheckoutSettings.getLocale();
        if (locale != null) {
            CheckoutHelper.setLocale(getBaseContext(), locale);
        }
    }

    private void W() {
        Token token;
        if (this.f38798i.d() != null) {
            token = CheckoutHelper.a(this.f38797h, this.f38798i.d());
            if (token != null) {
                this.f38797h = token.getPaymentBrand();
            }
        } else {
            token = null;
        }
        a(this.f38797h, token);
    }

    private void X() throws PaymentException {
        if (this.f38792c.k()) {
            a(this.f38798i.b().size() == 1 ? this.f38798i.b().iterator().next() : "CARD", (Token) null);
        } else {
            if (this.f38798i.b().isEmpty()) {
                throw new PaymentException(PaymentError.getNoAvailablePaymentMethodsError());
            }
            q();
        }
    }

    private void b(Intent intent) throws PaymentException {
        if (intent.getBooleanExtra(EXTRA_TRANSACTION_ABORTED, false)) {
            throw new PaymentException(PaymentError.getTransactionAbortedError());
        }
        String stringExtra = intent.getStringExtra(EXTRA_CHECKOUT_ID);
        if (TextUtils.isEmpty(stringExtra)) {
            throw new PaymentException(PaymentError.getPaymentParamsCheckoutIdInvalidError());
        }
        Logger.setCurrentCheckoutId(stringExtra);
        a(stringExtra);
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseServiceActivity
    public void Q() {
        if (this.f38795f || this.f38791b.getBrandsValidation() == null) {
            return;
        }
        this.f38795f = true;
        a(this.f38798i);
        try {
            if (this.f38793d == r.CHECKOUT_UI) {
                X();
            } else {
                W();
            }
        } catch (Exception e10) {
            a((Transaction) null, e10);
        }
    }

    public C2696f U() {
        return this.f38792c;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseActivity
    public Intent a(Transaction transaction, PaymentError paymentError) {
        Intent intent = new Intent();
        intent.putExtra(CHECKOUT_RESULT_SETTINGS, this.f38791b.getCheckoutSettings());
        intent.putExtra(CHECKOUT_RESULT_TRANSACTION, transaction);
        intent.putExtra(CHECKOUT_RESULT_ERROR, paymentError);
        if (this.f38791b.getCheckoutInfoLiveData().getValue() != null) {
            intent.putExtra(CHECKOUT_RESULT_RESOURCE_PATH, ((CheckoutInfo) this.f38791b.getCheckoutInfoLiveData().getValue()).getResourcePath());
        }
        return intent;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.BaseServiceActivity, com.oppwa.mobile.connect.checkout.dialog.BaseActivity, androidx.fragment.app.N, e.n, E1.AbstractActivityC0268h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logger.checkOutdatedFiles(this);
        CheckoutSettings checkoutSettings = this.f38791b.getCheckoutSettings();
        if (checkoutSettings == null) {
            return;
        }
        this.f38796g = (ComponentName) getIntent().getParcelableExtra(CHECKOUT_RECEIVER);
        String stringExtra = getIntent().getStringExtra(CHECKOUT_PAYMENT_BUTTON_METHOD);
        this.f38797h = stringExtra;
        this.f38793d = stringExtra == null ? r.CHECKOUT_UI : r.PAYMENT_BUTTON;
        if (checkoutSettings.isWindowSecurityEnabled()) {
            T();
        }
        setContentView(R.layout.opp_activity_checkout);
        this.f38792c = new C2696f(this);
        if (checkoutSettings.getKlarnaCountry() == null) {
            checkoutSettings.setKlarnaCountry(C2708s.a(this));
        }
        a(checkoutSettings);
        V();
        CheckoutHelper.a(this, checkoutSettings.getCheckoutId(), checkoutSettings.getProviderMode());
        this.f38801l = new b0(this, checkoutSettings);
        S();
        if (bundle != null) {
            a(bundle);
        } else if (this.f38793d == r.CHECKOUT_UI) {
            p();
        }
    }

    @Override // e.n, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        String action = intent.getAction();
        try {
            if (getString(R.string.oppwa_scheme).equals(intent.getScheme())) {
                Logger.info("Handle redirect to :" + intent.getDataString());
                B();
                return;
            }
            if (ACTION_ON_BEFORE_SUBMIT.equals(action)) {
                b(intent);
                OrderSummary orderSummary = (OrderSummary) intent.getParcelableExtra(EXTRA_ORDER_SUMMARY);
                String currencyCode = this.f38791b.requireCheckoutInfo().getCurrencyCode();
                if (CheckoutConstants.PaymentBrands.GOOGLEPAY.equals(this.f38800k.getPaymentBrand()) && orderSummary != null && currencyCode != null) {
                    this.f38794e = true;
                    a(orderSummary, currencyCode);
                } else {
                    if (CheckoutConstants.PaymentBrands.AFFIRM.equals(this.f38800k.getPaymentBrand())) {
                        t();
                        return;
                    }
                    if (!c(this.f38800k.getPaymentBrand()) || (!CheckoutConstants.PaymentBrands.AFTERPAY_PACIFIC.equals(this.f38800k.getPaymentBrand()) && !CheckoutConstants.PaymentBrands.ONEY.equals(this.f38800k.getPaymentBrand()))) {
                        w();
                    } else {
                        this.f38794e = true;
                        d(this.f38800k.getPaymentBrand(), (Token) null);
                    }
                }
            }
        } catch (Exception e10) {
            a((Transaction) null, e10);
        }
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public void onResume() {
        super.onResume();
        Transaction transaction = this.f38819t;
        if (transaction != null) {
            b(transaction, PaymentError.getAsyncCallbackFailedError("Transaction state is unknown, request payment status to get the actual state."));
        }
    }

    @Override // e.n, E1.AbstractActivityC0268h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("com.oppwa.mobile.connect.checkout.dialog.STATE_PAYMENT_PARAMS", this.f38800k);
        bundle.putBoolean("com.oppwa.mobile.connect.checkout.dialog.STATE_IS_CHECKOUT_FRAGMENT_INITIATED", this.f38795f);
        bundle.putParcelable("com.oppwa.mobile.connect.checkout.dialog.STATE_ASYNC_TRANSACTION", this.f38819t);
    }

    private void a(Bundle bundle) {
        this.f38800k = (PaymentParams) bundle.getParcelable("com.oppwa.mobile.connect.checkout.dialog.STATE_PAYMENT_PARAMS");
        this.f38795f = bundle.getBoolean("com.oppwa.mobile.connect.checkout.dialog.STATE_IS_CHECKOUT_FRAGMENT_INITIATED");
        this.f38819t = (Transaction) bundle.getParcelable("com.oppwa.mobile.connect.checkout.dialog.STATE_ASYNC_TRANSACTION");
    }

    private static void a(CheckoutSettings checkoutSettings) {
        Logger.info("Checkout started:\n" + checkoutSettings);
    }

    private static void a(C2714y c2714y) {
        Logger.info("Configured payment brands: " + c2714y.b());
    }
}
