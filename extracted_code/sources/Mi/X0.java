package mi;

import P.RunnableC0674s;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class X0 extends WebViewClient {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f51977c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Y0 f51978a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f51979b = false;

    public X0(Y0 y02) {
        this.f51978a = y02;
    }

    public final void a(boolean z5) {
        this.f51979b = z5;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z5) {
        this.f51978a.f52071a.k(new Od.x(2, this, webView, str, z5));
    }

    @Override // android.webkit.WebViewClient
    public final void onFormResubmission(WebView webView, Message message, Message message2) {
        this.f51978a.f52071a.k(new La.e(this, webView, message, message2, 13));
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        this.f51978a.f52071a.k(new V0(this, webView, str, 1));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        this.f51978a.f52071a.k(new V0(this, webView, str, 3));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.f51978a.f52071a.k(new V0(this, webView, str, 2));
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f51978a.f52071a.k(new V0(this, webView, str, 0));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        this.f51978a.f52071a.k(new Ch.b(this, webView, clientCertRequest, 28));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        this.f51978a.f52071a.k(new La.e(this, webView, webResourceRequest, webResourceError, 15));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f51978a.f52071a.k(new RunnableC0674s(this, webView, httpAuthHandler, str, str2));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.f51978a.f52071a.k(new La.e(this, webView, webResourceRequest, webResourceResponse, 16));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        this.f51978a.f52071a.k(new RunnableC0674s(this, webView, str, str2, str3, 7));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.f51978a.f52071a.k(new La.e(this, webView, sslErrorHandler, sslError, 14));
    }

    @Override // android.webkit.WebViewClient
    public final void onScaleChanged(final WebView webView, final float f6, final float f10) {
        this.f51978a.f52071a.k(new Runnable() { // from class: mi.W0
            @Override // java.lang.Runnable
            public final void run() {
                X0 x02 = X0.this;
                Y0 y02 = x02.f51978a;
                double d7 = f6;
                double d8 = f10;
                K0 k02 = new K0(1);
                y02.getClass();
                WebView viewArg = webView;
                Intrinsics.d(viewArg, "viewArg");
                Gl.C c2 = y02.f52071a;
                c2.getClass();
                if (((C4279c) c2.f5825c).d(x02)) {
                    new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onScaleChanged", c2.e(), null, 3).p(CollectionsKt.listOf(x02, viewArg, Double.valueOf(d7), Double.valueOf(d8)), new C4315u0(k02, 2));
                    return;
                }
                Result.Companion companion = Result.INSTANCE;
                AbstractC4307q.l("missing-instance-error", "Callback to `WebViewClient.onScaleChanged` failed because native instance was not in the instance manager.", "");
                int i10 = X0.f51977c;
            }
        });
    }

    @Override // android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        this.f51978a.f52071a.k(new Ch.b(this, webView, webResourceRequest, 29));
        return webResourceRequest.isForMainFrame() && this.f51979b;
    }
}
