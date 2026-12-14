package mi;

import B.C0164u0;
import android.net.Uri;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import i1.C3642E;
import java.util.List;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class M0 extends I0 {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f51952h = 0;

    /* renamed from: b, reason: collision with root package name */
    public final N0 f51953b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f51954c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f51955d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f51956e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f51957f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f51958g = false;

    public M0(N0 n02) {
        this.f51953b = n02;
    }

    public final void a(boolean z5) {
        this.f51955d = z5;
    }

    public final void b(boolean z5) {
        this.f51956e = z5;
    }

    public final void c(boolean z5) {
        this.f51957f = z5;
    }

    public final void d(boolean z5) {
        this.f51958g = z5;
    }

    public final void e(boolean z5) {
        this.f51954c = z5;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage messageArg) {
        K0 k02 = new K0(0);
        N0 n02 = this.f51953b;
        n02.getClass();
        Intrinsics.d(messageArg, "messageArg");
        Gl.C c2 = n02.f52043a;
        c2.getClass();
        if (((C4279c) c2.f5825c).d(this)) {
            new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage", c2.e(), null, 3).p(CollectionsKt.listOf(this, messageArg), new C3642E(16, k02));
        } else {
            Result.Companion companion = Result.INSTANCE;
            AbstractC4307q.l("missing-instance-error", "Callback to `WebChromeClient.onConsoleMessage` failed because native instance was not in the instance manager.", "");
        }
        return this.f51955d;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        K0 k02 = new K0(0);
        N0 n02 = this.f51953b;
        n02.getClass();
        Gl.C c2 = n02.f52043a;
        c2.getClass();
        if (((C4279c) c2.f5825c).d(this)) {
            new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt", c2.e(), null, 3).p(kotlin.collections.o.h(this), new C3642E(18, k02));
        } else {
            Result.Companion companion = Result.INSTANCE;
            AbstractC4307q.l("missing-instance-error", "Callback to `WebChromeClient.onGeolocationPermissionsHidePrompt` failed because native instance was not in the instance manager.", "");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String originArg, GeolocationPermissions.Callback callbackArg) {
        K0 k02 = new K0(0);
        N0 n02 = this.f51953b;
        n02.getClass();
        Intrinsics.d(originArg, "originArg");
        Intrinsics.d(callbackArg, "callbackArg");
        Gl.C c2 = n02.f52043a;
        c2.getClass();
        if (((C4279c) c2.f5825c).d(this)) {
            new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt", c2.e(), null, 3).p(CollectionsKt.listOf(this, originArg, callbackArg), new C3642E(17, k02));
        } else {
            Result.Companion companion = Result.INSTANCE;
            AbstractC4307q.l("missing-instance-error", "Callback to `WebChromeClient.onGeolocationPermissionsShowPrompt` failed because native instance was not in the instance manager.", "");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        K0 k02 = new K0(0);
        N0 n02 = this.f51953b;
        n02.getClass();
        Gl.C c2 = n02.f52043a;
        c2.getClass();
        if (((C4279c) c2.f5825c).d(this)) {
            new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView", c2.e(), null, 3).p(kotlin.collections.o.h(this), new C3642E(12, k02));
        } else {
            Result.Companion companion = Result.INSTANCE;
            AbstractC4307q.l("missing-instance-error", "Callback to `WebChromeClient.onHideCustomView` failed because native instance was not in the instance manager.", "");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webViewArg, String urlArg, String messageArg, JsResult jsResult) {
        if (!this.f51956e) {
            return false;
        }
        C0164u0 c0164u0 = new C0164u0(5, new J0(this, jsResult, 1));
        N0 n02 = this.f51953b;
        n02.getClass();
        Intrinsics.d(webViewArg, "webViewArg");
        Intrinsics.d(urlArg, "urlArg");
        Intrinsics.d(messageArg, "messageArg");
        Gl.C c2 = n02.f52043a;
        c2.getClass();
        if (((C4279c) c2.f5825c).d(this)) {
            new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsAlert", c2.e(), null, 3).p(CollectionsKt.listOf(this, webViewArg, urlArg, messageArg), new C4290h0(c0164u0, 1));
        } else {
            Result.Companion companion = Result.INSTANCE;
            c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("missing-instance-error", "Callback to `WebChromeClient.onJsAlert` failed because native instance was not in the instance manager.", "")))));
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webViewArg, String urlArg, String messageArg, JsResult jsResult) {
        if (!this.f51957f) {
            return false;
        }
        C0164u0 c0164u0 = new C0164u0(5, new J0(this, jsResult, 0));
        N0 n02 = this.f51953b;
        n02.getClass();
        Intrinsics.d(webViewArg, "webViewArg");
        Intrinsics.d(urlArg, "urlArg");
        Intrinsics.d(messageArg, "messageArg");
        Gl.C c2 = n02.f52043a;
        c2.getClass();
        if (((C4279c) c2.f5825c).d(this)) {
            new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsConfirm", c2.e(), null, 3).p(CollectionsKt.listOf(this, webViewArg, urlArg, messageArg), new C4290h0(c0164u0, 3));
            return true;
        }
        Result.Companion companion = Result.INSTANCE;
        c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("missing-instance-error", "Callback to `WebChromeClient.onJsConfirm` failed because native instance was not in the instance manager.", "")))));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webViewArg, String urlArg, String messageArg, String defaultValueArg, JsPromptResult jsPromptResult) {
        if (!this.f51958g) {
            return false;
        }
        C0164u0 c0164u0 = new C0164u0(5, new W7.h(20, this, jsPromptResult));
        N0 n02 = this.f51953b;
        n02.getClass();
        Intrinsics.d(webViewArg, "webViewArg");
        Intrinsics.d(urlArg, "urlArg");
        Intrinsics.d(messageArg, "messageArg");
        Intrinsics.d(defaultValueArg, "defaultValueArg");
        Gl.C c2 = n02.f52043a;
        c2.getClass();
        if (((C4279c) c2.f5825c).d(this)) {
            new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsPrompt", c2.e(), null, 3).p(CollectionsKt.listOf(this, webViewArg, urlArg, messageArg, defaultValueArg), new C4290h0(c0164u0, 0));
            return true;
        }
        Result.Companion companion = Result.INSTANCE;
        c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("missing-instance-error", "Callback to `WebChromeClient.onJsPrompt` failed because native instance was not in the instance manager.", "")))));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest requestArg) {
        K0 k02 = new K0(0);
        N0 n02 = this.f51953b;
        n02.getClass();
        Intrinsics.d(requestArg, "requestArg");
        Gl.C c2 = n02.f52043a;
        c2.getClass();
        if (((C4279c) c2.f5825c).d(this)) {
            new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest", c2.e(), null, 3).p(CollectionsKt.listOf(this, requestArg), new C3642E(14, k02));
        } else {
            Result.Companion companion = Result.INSTANCE;
            AbstractC4307q.l("missing-instance-error", "Callback to `WebChromeClient.onPermissionRequest` failed because native instance was not in the instance manager.", "");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webViewArg, int i10) {
        long j10 = i10;
        K0 k02 = new K0(0);
        N0 n02 = this.f51953b;
        n02.getClass();
        Intrinsics.d(webViewArg, "webViewArg");
        Gl.C c2 = n02.f52043a;
        c2.getClass();
        if (((C4279c) c2.f5825c).d(this)) {
            new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged", c2.e(), null, 3).p(CollectionsKt.listOf(this, webViewArg, Long.valueOf(j10)), new C3642E(13, k02));
        } else {
            Result.Companion companion = Result.INSTANCE;
            AbstractC4307q.l("missing-instance-error", "Callback to `WebChromeClient.onProgressChanged` failed because native instance was not in the instance manager.", "");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View viewArg, WebChromeClient.CustomViewCallback callbackArg) {
        K0 k02 = new K0(0);
        N0 n02 = this.f51953b;
        n02.getClass();
        Intrinsics.d(viewArg, "viewArg");
        Intrinsics.d(callbackArg, "callbackArg");
        Gl.C c2 = n02.f52043a;
        c2.getClass();
        if (((C4279c) c2.f5825c).d(this)) {
            new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView", c2.e(), null, 3).p(CollectionsKt.listOf(this, viewArg, callbackArg), new C3642E(15, k02));
        } else {
            Result.Companion companion = Result.INSTANCE;
            AbstractC4307q.l("missing-instance-error", "Callback to `WebChromeClient.onShowCustomView` failed because native instance was not in the instance manager.", "");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webViewArg, final ValueCallback valueCallback, WebChromeClient.FileChooserParams paramsArg) {
        final boolean z5 = this.f51954c;
        C0164u0 c0164u0 = new C0164u0(5, new Function1() { // from class: mi.L0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                A0 a02 = (A0) obj;
                if (a02.f51917d) {
                    Gl.C c2 = M0.this.f51953b.f52043a;
                    Throwable th2 = a02.f51916c;
                    Objects.requireNonNull(th2);
                    c2.getClass();
                    Gl.C.i(th2);
                    return null;
                }
                List list = (List) a02.f51915b;
                Objects.requireNonNull(list);
                List list2 = list;
                if (!z5) {
                    return null;
                }
                Uri[] uriArr = new Uri[list2.size()];
                for (int i10 = 0; i10 < list2.size(); i10++) {
                    uriArr[i10] = Uri.parse((String) list2.get(i10));
                }
                valueCallback.onReceiveValue(uriArr);
                return null;
            }
        });
        N0 n02 = this.f51953b;
        n02.getClass();
        Intrinsics.d(webViewArg, "webViewArg");
        Intrinsics.d(paramsArg, "paramsArg");
        Gl.C c2 = n02.f52043a;
        c2.getClass();
        if (((C4279c) c2.f5825c).d(this)) {
            new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowFileChooser", c2.e(), null, 3).p(CollectionsKt.listOf(this, webViewArg, paramsArg), new C4290h0(c0164u0, 2));
            return z5;
        }
        Result.Companion companion = Result.INSTANCE;
        c0164u0.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("missing-instance-error", "Callback to `WebChromeClient.onShowFileChooser` failed because native instance was not in the instance manager.", "")))));
        return z5;
    }
}
