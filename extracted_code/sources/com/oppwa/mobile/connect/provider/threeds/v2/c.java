package com.oppwa.mobile.connect.provider.threeds.v2;

import android.content.Context;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adjust.sdk.Constants;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.utils.Logger;

/* loaded from: classes4.dex */
class c {

    /* renamed from: a, reason: collision with root package name */
    private final com.oppwa.mobile.connect.provider.threeds.v2.a f39899a;

    /* renamed from: b, reason: collision with root package name */
    private WebView f39900b;

    public c(Context context, com.oppwa.mobile.connect.provider.threeds.v2.a aVar) {
        this.f39899a = aVar;
        this.f39900b = new WebView(context);
        a();
    }

    public class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            c.this.f39899a.a(c.this.a(i10, str));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("http") || str.startsWith(Constants.SCHEME)) {
                return false;
            }
            c.this.f39899a.a(null);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            c.this.f39899a.a(c.this.a(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription())));
        }
    }

    private void a() {
        this.f39900b.getSettings().setJavaScriptEnabled(true);
        a(this.f39900b);
    }

    public void a(String str) {
        this.f39900b.loadData(str, "text/html", Constants.ENCODING);
    }

    private void a(WebView webView) {
        webView.setWebViewClient(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PaymentError a(int i10, String str) {
        String str2 = "ThreeDS2 challenge completion page loading failed: " + i10 + " - " + str;
        Logger.error("ThreeDS2", str2);
        return PaymentError.getThreeDS2Error(str2);
    }
}
