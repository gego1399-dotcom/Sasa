package com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay;

import C4.r;
import C4.t;
import C4.u;
import C4.v;
import android.content.Context;
import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.lifecycle.J;
import com.oppwa.mobile.connect.checkout.dialog.BaseFragment;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutHelper;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.BrandsValidation;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.provider.AsyncPaymentWebViewClient;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.TransactionType;
import com.oppwa.mobile.connect.utils.Logger;
import com.oppwa.mobile.connect.utils.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
class c extends WebView {

    /* renamed from: a, reason: collision with root package name */
    private final CheckoutSettings f39154a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39155b;

    /* renamed from: c, reason: collision with root package name */
    private final BrandsValidation f39156c;

    /* renamed from: d, reason: collision with root package name */
    private final String[] f39157d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f39158e;

    /* renamed from: f, reason: collision with root package name */
    private final J f39159f;

    public class b extends AsyncPaymentWebViewClient {

        /* renamed from: b, reason: collision with root package name */
        private final v f39160b;

        public b(v vVar) {
            super(c.this.f39159f);
            this.f39160b = vVar;
        }

        private TransactionType c(String str) {
            return str.startsWith(CheckoutHelper.getShopperResultUrl()) ? TransactionType.SYNC : TransactionType.ASYNC;
        }

        @Override // com.oppwa.mobile.connect.provider.AsyncPaymentWebViewClient
        public Bundle a(String str) {
            Bundle bundle = new Bundle();
            TransactionType c2 = c(str);
            try {
                Transaction transaction = new Transaction(new PaymentParams(c.this.f39154a.getCheckoutId(), "CARD"));
                transaction.setTransactionType(c2);
                bundle.putParcelable(BaseFragment.TRANSACTION_RESULT_KEY, transaction);
                return bundle;
            } catch (PaymentException e10) {
                Logger.error(e10);
                return bundle;
            }
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return this.f39160b.a(webResourceRequest.getUrl());
        }
    }

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay.c$c, reason: collision with other inner class name */
    public class C0010c implements t {

        /* renamed from: a, reason: collision with root package name */
        private final r f39162a;

        private C0010c() {
            this.f39162a = new r(c.this.getContext());
        }

        private com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay.a a() {
            return c.this.f39157d != null ? new CopyAndPayCardHtmlFormatter(c.this.getContext(), c.this.f39154a, c.this.f39156c, c.this.f39157d, c.this.f39158e) : new com.oppwa.mobile.connect.checkout.dialog.fragment.copyandpay.a(c.this.getContext(), c.this.f39154a, c.this.f39155b);
        }

        @Override // C4.t
        public WebResourceResponse handle(String str) {
            WebResourceResponse handle = this.f39162a.handle(str);
            if (!str.equals("copyAndPay.html")) {
                return handle;
            }
            try {
                return new WebResourceResponse(handle.getMimeType(), handle.getEncoding(), new ByteArrayInputStream(a().formatHtml(StringUtils.inputStreamToString(handle.getData())).getBytes(StandardCharsets.UTF_8)));
            } catch (IOException e10) {
                Logger.error(e10);
                return null;
            }
        }
    }

    public c(Context context, Bundle bundle, J j10) {
        super(context);
        this.f39154a = (CheckoutSettings) bundle.getParcelable("checkoutSettings");
        this.f39155b = bundle.getString(CopyAndPayFragment.BRAND_KEY);
        this.f39156c = (BrandsValidation) bundle.getParcelable("brandsValidation");
        this.f39157d = bundle.getStringArray(CopyAndPayFragment.CARD_BRANDS_KEY);
        this.f39158e = bundle.getBoolean(CopyAndPayFragment.IS_TOKEN_KEY);
        this.f39159f = j10;
        a();
    }

    private void a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Q1.b("/assets/", new C0010c()));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Q1.b bVar = (Q1.b) it.next();
            arrayList2.add(new u("appassets.androidplatform.net", (String) bVar.f12702a, false, (t) bVar.f12703b));
        }
        v vVar = new v(arrayList2);
        getSettings().setJavaScriptEnabled(true);
        setWebViewClient(new b(vVar));
    }

    public void b() {
        loadUrl("https://appassets.androidplatform.net/assets/copyAndPay.html");
    }
}
