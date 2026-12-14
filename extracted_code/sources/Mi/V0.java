package mi;

import android.webkit.WebView;
import i1.C3642E;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final /* synthetic */ class V0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51968a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X0 f51969b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WebView f51970c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f51971d;

    public /* synthetic */ V0(X0 x02, WebView webView, String str, int i10) {
        this.f51968a = i10;
        this.f51969b = x02;
        this.f51970c = webView;
        this.f51971d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f51968a;
        String urlArg = this.f51971d;
        WebView webViewArg = this.f51970c;
        X0 x02 = this.f51969b;
        switch (i10) {
            case 0:
                Y0 y02 = x02.f51978a;
                K0 k02 = new K0(1);
                y02.getClass();
                Intrinsics.d(webViewArg, "webViewArg");
                Intrinsics.d(urlArg, "urlArg");
                Gl.C c2 = y02.f52071a;
                c2.getClass();
                if (!((C4279c) c2.f5825c).d(x02)) {
                    Result.Companion companion = Result.INSTANCE;
                    AbstractC4307q.l("missing-instance-error", "Callback to `WebViewClient.onPageStarted` failed because native instance was not in the instance manager.", "");
                    int i11 = X0.f51977c;
                    break;
                } else {
                    new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageStarted", c2.e(), null, 3).p(CollectionsKt.listOf(x02, webViewArg, urlArg), new C3642E(23, k02));
                    break;
                }
            case 1:
                Y0 y03 = x02.f51978a;
                K0 k03 = new K0(1);
                y03.getClass();
                Intrinsics.d(webViewArg, "viewArg");
                Intrinsics.d(urlArg, "urlArg");
                Gl.C c4 = y03.f52071a;
                c4.getClass();
                if (!((C4279c) c4.f5825c).d(x02)) {
                    Result.Companion companion2 = Result.INSTANCE;
                    AbstractC4307q.l("missing-instance-error", "Callback to `WebViewClient.onLoadResource` failed because native instance was not in the instance manager.", "");
                    int i12 = X0.f51977c;
                    break;
                } else {
                    new Em.X((Sh.f) c4.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onLoadResource", c4.e(), null, 3).p(CollectionsKt.listOf(x02, webViewArg, urlArg), new C3642E(21, k03));
                    break;
                }
            case 2:
                Y0 y04 = x02.f51978a;
                K0 k04 = new K0(1);
                y04.getClass();
                Intrinsics.d(webViewArg, "webViewArg");
                Intrinsics.d(urlArg, "urlArg");
                Gl.C c10 = y04.f52071a;
                c10.getClass();
                if (!((C4279c) c10.f5825c).d(x02)) {
                    Result.Companion companion3 = Result.INSTANCE;
                    AbstractC4307q.l("missing-instance-error", "Callback to `WebViewClient.onPageFinished` failed because native instance was not in the instance manager.", "");
                    int i13 = X0.f51977c;
                    break;
                } else {
                    new Em.X((Sh.f) c10.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageFinished", c10.e(), null, 3).p(CollectionsKt.listOf(x02, webViewArg, urlArg), new C3642E(28, k04));
                    break;
                }
            default:
                Y0 y05 = x02.f51978a;
                K0 k05 = new K0(1);
                y05.getClass();
                Intrinsics.d(webViewArg, "viewArg");
                Intrinsics.d(urlArg, "urlArg");
                Gl.C c11 = y05.f52071a;
                c11.getClass();
                if (!((C4279c) c11.f5825c).d(x02)) {
                    Result.Companion companion4 = Result.INSTANCE;
                    AbstractC4307q.l("missing-instance-error", "Callback to `WebViewClient.onPageCommitVisible` failed because native instance was not in the instance manager.", "");
                    int i14 = X0.f51977c;
                    break;
                } else {
                    new Em.X((Sh.f) c11.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageCommitVisible", c11.e(), null, 3).p(CollectionsKt.listOf(x02, webViewArg, urlArg), new C3642E(26, k05));
                    break;
                }
        }
    }
}
