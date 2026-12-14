package com.oppwa.mobile.connect.provider;

import C4.p;
import D4.A;
import D4.H;
import D4.v;
import android.os.Bundle;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.lifecycle.J;
import androidx.webkit.WebViewClientCompat;
import com.adjust.sdk.Constants;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.utils.Logger;
import java.lang.reflect.Proxy;

/* loaded from: classes4.dex */
public class AsyncPaymentWebViewClient extends WebViewClientCompat {
    public static final String LOG_TAG = "WebView";

    /* renamed from: a, reason: collision with root package name */
    private final J f39815a;

    public AsyncPaymentWebViewClient(J j10) {
        this.f39815a = j10;
    }

    private boolean b(String str) {
        if (str.startsWith("http") || str.startsWith(Constants.SCHEME)) {
            return false;
        }
        this.f39815a.postValue(a(str));
        return true;
    }

    public Bundle a(String str) {
        return new Bundle();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        super.onReceivedError(webView, i10, str, str2);
        if (str2 == null) {
            str2 = "";
        }
        Logger.error(LOG_TAG, b(str2, String.valueOf(i10), str));
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        Logger.error(LOG_TAG, a(a(webResourceRequest), webResourceResponse));
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return b(webResourceRequest.getUrl().toString());
    }

    private PaymentError a(String str, p pVar) {
        String str2;
        String str3 = "";
        if (C4.d.b("WEB_RESOURCE_ERROR_GET_CODE")) {
            v vVar = (v) pVar;
            if (vVar.f3333a == null) {
                H h6 = A.f3291a;
                vVar.f3333a = (WebResourceError) h6.f3301a.convertWebResourceError(Proxy.getInvocationHandler(vVar.f3334b));
            }
            str2 = String.valueOf(vVar.f3333a.getErrorCode());
        } else {
            str2 = "";
        }
        if (C4.d.b("WEB_RESOURCE_ERROR_GET_DESCRIPTION")) {
            v vVar2 = (v) pVar;
            if (vVar2.f3333a == null) {
                H h10 = A.f3291a;
                vVar2.f3333a = (WebResourceError) h10.f3301a.convertWebResourceError(Proxy.getInvocationHandler(vVar2.f3334b));
            }
            str3 = String.valueOf(vVar2.f3333a.getDescription());
        }
        return b(str, str2, str3);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return b(str);
    }

    private PaymentError b(String str, String str2, String str3) {
        return PaymentError.getPaymentProviderInternalError(a(str2, str3, str));
    }

    @Override // androidx.webkit.WebViewClientCompat
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, p pVar) {
        if (C4.d.b("WEB_RESOURCE_ERROR_GET_CODE") && C4.d.b("WEB_RESOURCE_ERROR_GET_DESCRIPTION") && webResourceRequest.isForMainFrame()) {
            v vVar = (v) pVar;
            if (vVar.f3333a == null) {
                H h6 = A.f3291a;
                vVar.f3333a = (WebResourceError) h6.f3301a.convertWebResourceError(Proxy.getInvocationHandler(vVar.f3334b));
            }
            int errorCode = vVar.f3333a.getErrorCode();
            v vVar2 = (v) pVar;
            if (vVar2.f3333a == null) {
                H h10 = A.f3291a;
                vVar2.f3333a = (WebResourceError) h10.f3301a.convertWebResourceError(Proxy.getInvocationHandler(vVar2.f3334b));
            }
            onReceivedError(webView, errorCode, vVar2.f3333a.getDescription().toString(), webResourceRequest.getUrl().toString());
        }
        Logger.error(LOG_TAG, a(a(webResourceRequest), pVar));
    }

    private PaymentError a(String str, WebResourceResponse webResourceResponse) {
        return b(str, String.valueOf(webResourceResponse.getStatusCode()), webResourceResponse.getReasonPhrase());
    }

    private String a(String str, String str2, String str3) {
        StringBuilder p10 = j0.f.p("[", str, "] ", str2, "; url: ");
        p10.append(str3);
        return p10.toString();
    }

    private String a(WebResourceRequest webResourceRequest) {
        if (webResourceRequest.getUrl() != null) {
            return webResourceRequest.getUrl().toString();
        }
        return "";
    }
}
