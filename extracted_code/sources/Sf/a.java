package Sf;

import P2.u;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.internal.auth.AbstractC2083t;

/* loaded from: classes4.dex */
public final class a extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f15089a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f15090b;

    public a(u uVar, boolean z5) {
        this.f15090b = uVar;
        this.f15089a = z5;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        com.bumptech.glide.c.i("InternalWebViewExecutor: render process gone: " + renderProcessGoneDetail + "; releasing executor");
        this.f15090b.a();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return this.f15089a && AbstractC2083t.j(webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return this.f15089a && AbstractC2083t.j(str);
    }
}
