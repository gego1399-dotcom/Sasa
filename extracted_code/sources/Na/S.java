package Na;

import android.app.ProgressDialog;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class S extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y f10624a;

    public S(Y y6) {
        this.f10624a = y6;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView view, String url) {
        ProgressDialog progressDialog;
        Intrinsics.d(view, "view");
        Intrinsics.d(url, "url");
        super.onPageFinished(view, url);
        Y y6 = this.f10624a;
        if (!y6.f10644j && (progressDialog = y6.f10639e) != null) {
            progressDialog.dismiss();
        }
        FrameLayout frameLayout = y6.f10641g;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(0);
        }
        X x10 = y6.f10638d;
        if (x10 != null) {
            x10.setVisibility(0);
        }
        ImageView imageView = y6.f10640f;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        y6.f10645k = true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap bitmap) {
        ProgressDialog progressDialog;
        Intrinsics.d(view, "view");
        Intrinsics.d(url, "url");
        Intrinsics.j(url, "Webview loading URL: ");
        HashSet hashSet = ya.o.f58431a;
        super.onPageStarted(view, url, bitmap);
        Y y6 = this.f10624a;
        if (y6.f10644j || (progressDialog = y6.f10639e) == null) {
            return;
        }
        progressDialog.show();
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView view, int i10, String description, String failingUrl) {
        Intrinsics.d(view, "view");
        Intrinsics.d(description, "description");
        Intrinsics.d(failingUrl, "failingUrl");
        super.onReceivedError(view, i10, description, failingUrl);
        this.f10624a.e(new ya.h(description, i10, failingUrl));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        Intrinsics.d(view, "view");
        Intrinsics.d(handler, "handler");
        Intrinsics.d(error, "error");
        super.onReceivedSslError(view, handler, error);
        handler.cancel();
        this.f10624a.e(new ya.h(null, -11, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b1  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean shouldOverrideUrlLoading(android.webkit.WebView r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.d(r7, r0)
            java.lang.String r7 = "url"
            kotlin.jvm.internal.Intrinsics.d(r8, r7)
            java.lang.String r7 = "Redirect URL: "
            kotlin.jvm.internal.Intrinsics.j(r8, r7)
            java.util.HashSet r7 = ya.o.f58431a
            android.net.Uri r7 = android.net.Uri.parse(r8)
            java.lang.String r0 = r7.getPath()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2b
            java.lang.String r0 = "^/(v\\d+\\.\\d+/)??dialog/.*"
            java.lang.String r7 = r7.getPath()
            boolean r7 = java.util.regex.Pattern.matches(r0, r7)
            if (r7 == 0) goto L2b
            r7 = r1
            goto L2c
        L2b:
            r7 = r2
        L2c:
            Na.Y r0 = r6.f10624a
            java.lang.String r3 = r0.f10636b
            boolean r3 = kotlin.text.p.m1(r8, r3, r2)
            if (r3 == 0) goto Lbf
            android.os.Bundle r7 = r0.c(r8)
            java.lang.String r8 = "error"
            java.lang.String r8 = r7.getString(r8)
            if (r8 != 0) goto L48
            java.lang.String r8 = "error_type"
            java.lang.String r8 = r7.getString(r8)
        L48:
            java.lang.String r2 = "error_msg"
            java.lang.String r2 = r7.getString(r2)
            if (r2 != 0) goto L56
            java.lang.String r2 = "error_message"
            java.lang.String r2 = r7.getString(r2)
        L56:
            if (r2 != 0) goto L5e
            java.lang.String r2 = "error_description"
            java.lang.String r2 = r7.getString(r2)
        L5e:
            java.lang.String r3 = "error_code"
            java.lang.String r3 = r7.getString(r3)
            r4 = -1
            if (r3 == 0) goto L72
            boolean r5 = P4.y.l0(r3)
            if (r5 != 0) goto L72
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L72
            goto L73
        L72:
            r3 = r4
        L73:
            boolean r5 = P4.y.l0(r8)
            if (r5 == 0) goto L93
            boolean r5 = P4.y.l0(r2)
            if (r5 == 0) goto L93
            if (r3 != r4) goto L93
            Na.T r8 = r0.f10637c
            if (r8 == 0) goto Lbe
            boolean r2 = r0.f10643i
            if (r2 != 0) goto Lbe
            r0.f10643i = r1
            r2 = 0
            r8.n(r7, r2)
            r0.dismiss()
            goto Lbe
        L93:
            if (r8 == 0) goto La9
            java.lang.String r7 = "access_denied"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r7)
            if (r7 != 0) goto La5
            java.lang.String r7 = "OAuthAccessDeniedException"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r7)
            if (r7 == 0) goto La9
        La5:
            r0.cancel()
            goto Lbe
        La9:
            r7 = 4201(0x1069, float:5.887E-42)
            if (r3 != r7) goto Lb1
            r0.cancel()
            goto Lbe
        Lb1:
            com.facebook.FacebookRequestError r7 = new com.facebook.FacebookRequestError
            r7.<init>(r3, r8, r2)
            ya.q r8 = new ya.q
            r8.<init>(r7, r2)
            r0.e(r8)
        Lbe:
            return r1
        Lbf:
            java.lang.String r3 = "fbconnect://cancel"
            boolean r3 = kotlin.text.p.m1(r8, r3, r2)
            if (r3 == 0) goto Lcb
            r0.cancel()
            return r1
        Lcb:
            if (r7 != 0) goto Le9
            java.lang.String r7 = "touch"
            boolean r7 = kotlin.text.StringsKt.w1(r8, r7, r2)
            if (r7 == 0) goto Ld6
            goto Le9
        Ld6:
            android.content.Context r7 = r0.getContext()     // Catch: android.content.ActivityNotFoundException -> Le9
            android.content.Intent r0 = new android.content.Intent     // Catch: android.content.ActivityNotFoundException -> Le9
            java.lang.String r3 = "android.intent.action.VIEW"
            android.net.Uri r8 = android.net.Uri.parse(r8)     // Catch: android.content.ActivityNotFoundException -> Le9
            r0.<init>(r3, r8)     // Catch: android.content.ActivityNotFoundException -> Le9
            r7.startActivity(r0)     // Catch: android.content.ActivityNotFoundException -> Le9
            return r1
        Le9:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Na.S.shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String):boolean");
    }
}
