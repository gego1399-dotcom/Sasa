package D4;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class F extends WebViewRenderProcessClient {

    /* renamed from: a, reason: collision with root package name */
    public final C4.d f3297a;

    public F(C4.d dVar) {
        this.f3297a = dVar;
    }

    public final void onRenderProcessResponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        WeakHashMap weakHashMap = G.f3298c;
        G g8 = (G) weakHashMap.get(webViewRenderProcess);
        if (g8 == null) {
            g8 = new G();
            g8.f3300b = new WeakReference(webViewRenderProcess);
            weakHashMap.put(webViewRenderProcess, g8);
        }
        this.f3297a.onRenderProcessResponsive(webView, g8);
    }

    public final void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        WeakHashMap weakHashMap = G.f3298c;
        G g8 = (G) weakHashMap.get(webViewRenderProcess);
        if (g8 == null) {
            g8 = new G();
            g8.f3300b = new WeakReference(webViewRenderProcess);
            weakHashMap.put(webViewRenderProcess, g8);
        }
        this.f3297a.onRenderProcessUnresponsive(webView, g8);
    }
}
