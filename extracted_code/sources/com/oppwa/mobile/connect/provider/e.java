package com.oppwa.mobile.connect.provider;

import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.lifecycle.G;
import androidx.webkit.WebViewClientCompat;

/* loaded from: classes4.dex */
class e extends G {

    /* renamed from: a, reason: collision with root package name */
    private final WebView f39855a;

    public e(Context context, String str, WebViewClientCompat webViewClientCompat) {
        this.f39855a = new WebView(context);
        a(str, webViewClientCompat);
    }

    private void a(String str, WebViewClientCompat webViewClientCompat) {
        if (webViewClientCompat != null) {
            this.f39855a.setWebViewClient(webViewClientCompat);
        }
        this.f39855a.getSettings().setJavaScriptEnabled(true);
        this.f39855a.loadUrl(str);
    }

    @Override // androidx.lifecycle.G
    public void onActive() {
        super.onActive();
        postValue(this.f39855a);
    }

    @Override // androidx.lifecycle.G
    public void onInactive() {
        super.onInactive();
        a(this.f39855a);
    }

    private void a(WebView webView) {
        if (webView.getParent() instanceof ViewGroup) {
            ((ViewGroup) webView.getParent()).removeView(webView);
        }
    }
}
