package com.oppwa.mobile.connect.provider;

import Va.j;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.C1292a;
import androidx.fragment.app.k0;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.exception.PaymentError;
import l.AbstractActivityC4104k;

/* loaded from: classes4.dex */
public class AsyncPaymentActivity extends AbstractActivityC4104k {
    public static final String EXTRA_CHECKOUT_ID = "checkout_id";
    public static final String EXTRA_PAYMENT_ERROR = "payment_error";
    public static final String EXTRA_REDIRECT_URL = "redirect_url";
    public static final String EXTRA_THREEDS_METHOD_REDIRECT_URL = "threeds_method_redirect_url";
    public static final String REQUEST_KEY_ASYNC_RESULT = "async_result";

    public AsyncPaymentActivity() {
        super(R.layout.async_payment_activity);
    }

    private void a(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(EXTRA_REDIRECT_URL, str);
        bundle.putString(EXTRA_THREEDS_METHOD_REDIRECT_URL, str2);
        k0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C1292a c1292a = new C1292a(supportFragmentManager);
        c1292a.f21633r = true;
        c1292a.e(R.id.content_view, c1292a.d(ThreeDSWebFragment.class, bundle), null, 1);
        c1292a.h();
    }

    @Override // androidx.fragment.app.N, e.n, E1.AbstractActivityC0268h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().f();
        }
        if (bundle == null) {
            Intent intent = getIntent();
            if (intent.hasExtra(EXTRA_REDIRECT_URL) && intent.hasExtra(EXTRA_THREEDS_METHOD_REDIRECT_URL)) {
                a(intent.getStringExtra(EXTRA_REDIRECT_URL), intent.getStringExtra(EXTRA_THREEDS_METHOD_REDIRECT_URL));
            }
        }
        a();
    }

    private void a() {
        getSupportFragmentManager().b0(REQUEST_KEY_ASYNC_RESULT, this, new j(16, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Bundle bundle) {
        OppPaymentProvider b7 = b.a().b();
        if (b7 != null) {
            b7.a((PaymentError) bundle.getParcelable(EXTRA_PAYMENT_ERROR));
        }
        finish();
    }
}
