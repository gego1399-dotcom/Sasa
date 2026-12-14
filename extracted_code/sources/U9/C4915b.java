package u9;

import W7.h;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.huawei.hms.android.SystemUtils;
import java.net.URI;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: u9.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4915b extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final h f55430a;

    /* renamed from: b, reason: collision with root package name */
    public final com.deliveryhero.perseus.e f55431b;

    /* renamed from: c, reason: collision with root package name */
    public final d f55432c;

    public C4915b(h hVar, com.deliveryhero.perseus.e eVar, d dVar) {
        this.f55430a = hVar;
        this.f55431b = eVar;
        this.f55432c = dVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        d dVar = this.f55432c;
        dVar.f55445h = true;
        long j10 = dVar.f55442e;
        dVar.f55443f = j10 > 0 ? SystemClock.elapsedRealtime() - j10 : 0L;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        d dVar = this.f55432c;
        dVar.getClass();
        dVar.f55442e = SystemClock.elapsedRealtime();
        dVar.f55444g = true;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String str;
        String host;
        CharSequence description;
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String uri = url != null ? url.toString() : null;
        if (uri == null) {
            uri = "";
        }
        int errorCode = webResourceError != null ? webResourceError.getErrorCode() : -1;
        String obj = (webResourceError == null || (description = webResourceError.getDescription()) == null) ? null : description.toString();
        String str2 = obj == null ? "" : obj;
        d dVar = this.f55432c;
        dVar.getClass();
        EnumC4916c enumC4916c = EnumC4916c.f55433b;
        try {
            host = new URI(uri).getHost();
        } catch (Exception unused) {
        }
        if (host != null) {
            String str3 = host.length() != 0 ? host : null;
            if (str3 != null) {
                str = str3;
                dVar.a(enumC4916c, errorCode, str2, str, false);
            }
        }
        str = SystemUtils.UNKNOWN;
        dVar.a(enumC4916c, errorCode, str2, str, false);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        String str;
        String host;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String uri = url != null ? url.toString() : null;
        if (uri == null) {
            uri = "";
        }
        int statusCode = webResourceResponse != null ? webResourceResponse.getStatusCode() : -1;
        String reasonPhrase = webResourceResponse != null ? webResourceResponse.getReasonPhrase() : null;
        String str2 = reasonPhrase == null ? "" : reasonPhrase;
        d dVar = this.f55432c;
        dVar.getClass();
        EnumC4916c enumC4916c = EnumC4916c.f55434c;
        try {
            host = new URI(uri).getHost();
        } catch (Exception unused) {
        }
        if (host != null) {
            String str3 = host.length() != 0 ? host : null;
            if (str3 != null) {
                str = str3;
                dVar.a(enumC4916c, statusCode, str2, str, false);
            }
        }
        str = SystemUtils.UNKNOWN;
        dVar.a(enumC4916c, statusCode, str2, str, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceivedSslError(android.webkit.WebView r8, android.webkit.SslErrorHandler r9, android.net.http.SslError r10) {
        /*
            r7 = this;
            r8 = 0
            if (r10 == 0) goto L8
            java.lang.String r0 = r10.getUrl()
            goto L9
        L8:
            r0 = r8
        L9:
            if (r0 != 0) goto Ld
            java.lang.String r0 = ""
        Ld:
            if (r10 == 0) goto L15
            int r10 = r10.getPrimaryError()
        L13:
            r3 = r10
            goto L17
        L15:
            r10 = -1
            goto L13
        L17:
            u9.d r1 = r7.f55432c
            r1.getClass()
            u9.c r2 = u9.EnumC4916c.f55435d
            java.lang.String r10 = "unknown"
            java.net.URI r4 = new java.net.URI     // Catch: java.lang.Exception -> L38
            r4.<init>(r0)     // Catch: java.lang.Exception -> L38
            java.lang.String r0 = r4.getHost()     // Catch: java.lang.Exception -> L38
            if (r0 == 0) goto L38
            int r4 = r0.length()     // Catch: java.lang.Exception -> L38
            if (r4 != 0) goto L32
            goto L33
        L32:
            r8 = r0
        L33:
            if (r8 != 0) goto L36
            goto L38
        L36:
            r5 = r8
            goto L39
        L38:
            r5 = r10
        L39:
            java.lang.String r4 = "SSL certificate error"
            r6 = 1
            r1.a(r2, r3, r4, r5, r6)
            if (r9 == 0) goto L44
            r9.cancel()
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u9.C4915b.onReceivedSslError(android.webkit.WebView, android.webkit.SslErrorHandler, android.net.http.SslError):void");
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        boolean didCrash = renderProcessGoneDetail != null ? renderProcessGoneDetail.didCrash() : false;
        K8.c.c(this.f55432c.f55438a, "redirect_renderer_gone", "RedirectRendererGone", "WebView renderer terminated | did_crash=" + didCrash, null, 24);
        this.f55431b.invoke();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        String uri = url.toString();
        Intrinsics.c(uri, "toString(...)");
        return ((Boolean) this.f55430a.invoke(uri)).booleanValue();
    }
}
