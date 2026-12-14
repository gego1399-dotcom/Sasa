package mi;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import i1.C3642E;
import kotlin.Result;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public final class e1 extends WebView implements io.flutter.plugin.platform.h {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f52017d = 0;

    /* renamed from: a, reason: collision with root package name */
    public final f1 f52018a;

    /* renamed from: b, reason: collision with root package name */
    public WebViewClient f52019b;

    /* renamed from: c, reason: collision with root package name */
    public I0 f52020c;

    public e1(f1 f1Var) {
        super((Context) f1Var.f52067a.f5827e);
        this.f52018a = f1Var;
        this.f52019b = new WebViewClient();
        this.f52020c = new I0();
        setWebViewClient(this.f52019b);
        setWebChromeClient(this.f52020c);
    }

    @Override // io.flutter.plugin.platform.h
    public final void dispose() {
    }

    @Override // io.flutter.plugin.platform.h
    public View getView() {
        return this;
    }

    @Override // android.webkit.WebView
    public WebChromeClient getWebChromeClient() {
        return this.f52020c;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Hh.w wVar;
        super.onAttachedToWindow();
        this.f52018a.f52067a.getClass();
        ViewParent viewParent = this;
        while (true) {
            if (viewParent.getParent() == null) {
                wVar = null;
                break;
            }
            viewParent = viewParent.getParent();
            if (viewParent instanceof Hh.w) {
                wVar = (Hh.w) viewParent;
                break;
            }
        }
        if (wVar != null) {
            wVar.setImportantForAutofill(1);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(final int i10, final int i11, final int i12, final int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        this.f52018a.f52067a.k(new Runnable() { // from class: mi.d1
            @Override // java.lang.Runnable
            public final void run() {
                e1 e1Var = e1.this;
                f1 f1Var = e1Var.f52018a;
                long j10 = i10;
                long j11 = i11;
                long j12 = i12;
                long j13 = i13;
                K0 k02 = new K0(2);
                f1Var.getClass();
                Gl.C c2 = f1Var.f52067a;
                c2.getClass();
                if (((C4279c) c2.f5825c).d(e1Var)) {
                    new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged", c2.e(), null, 3).p(CollectionsKt.listOf(e1Var, Long.valueOf(j10), Long.valueOf(j11), Long.valueOf(j12), Long.valueOf(j13)), new C3642E(19, k02));
                    return;
                }
                Result.Companion companion = Result.INSTANCE;
                AbstractC4307q.l("missing-instance-error", "Callback to `WebView.onScrollChanged` failed because native instance was not in the instance manager.", "");
                int i14 = e1.f52017d;
            }
        });
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        super.setWebChromeClient(webChromeClient);
        if (!(webChromeClient instanceof I0)) {
            throw new AssertionError("Client must be a SecureWebChromeClient.");
        }
        I0 i02 = (I0) webChromeClient;
        this.f52020c = i02;
        i02.f51940a = this.f52019b;
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        this.f52019b = webViewClient;
        this.f52020c.f51940a = webViewClient;
    }
}
