package gh;

import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.talabat.secure_payment_redirection.SecurePaymentRedirectionWebViewActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class e extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SecurePaymentRedirectionWebViewActivity f45365a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ProgressBar f45366b;

    public e(SecurePaymentRedirectionWebViewActivity securePaymentRedirectionWebViewActivity, ProgressBar progressBar) {
        this.f45365a = securePaymentRedirectionWebViewActivity;
        this.f45366b = progressBar;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z5) {
        super.doUpdateVisitedHistory(webView, str, z5);
        SecurePaymentRedirectionWebViewActivity.b0(this.f45365a, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        ProgressBar progressBar = this.f45366b;
        Intrinsics.checkNotNull(progressBar);
        progressBar.setVisibility(8);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        SecurePaymentRedirectionWebViewActivity.b0(this.f45365a, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String str) {
        Intrinsics.d(view, "view");
        return SecurePaymentRedirectionWebViewActivity.b0(this.f45365a, str);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        Intrinsics.d(view, "view");
        Intrinsics.d(request, "request");
        if (!request.isForMainFrame()) {
            return false;
        }
        return SecurePaymentRedirectionWebViewActivity.b0(this.f45365a, request.getUrl().toString());
    }
}
