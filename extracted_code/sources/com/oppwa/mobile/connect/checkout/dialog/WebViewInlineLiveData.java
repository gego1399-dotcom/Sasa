package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.os.Bundle;
import android.webkit.WebView;
import com.oppwa.mobile.connect.provider.AsyncPaymentWebViewClient;

/* loaded from: classes4.dex */
public class WebViewInlineLiveData extends androidx.lifecycle.J {

    /* renamed from: a, reason: collision with root package name */
    private WebView f39065a;

    /* renamed from: b, reason: collision with root package name */
    private Bundle f39066b;

    public WebViewInlineLiveData(Context context) {
        WebView webView = new WebView(context);
        this.f39065a = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f39065a.setWebViewClient(new AsyncPaymentWebViewClient(this));
    }

    public void loadUrl(String str) {
        if (this.f39065a.getUrl() == null) {
            this.f39065a.loadUrl(str);
        }
    }

    @Override // androidx.lifecycle.G
    public void onActive() {
        postValue(this.f39066b);
    }

    @Override // androidx.lifecycle.J, androidx.lifecycle.G
    public void postValue(Bundle bundle) {
        this.f39066b = bundle;
        if (hasActiveObservers()) {
            super.postValue((Object) this.f39066b);
        }
    }
}
