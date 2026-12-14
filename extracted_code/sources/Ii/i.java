package ii;

import android.os.Message;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.huawei.hms.android.SystemUtils;
import io.flutter.plugins.urllauncher.WebViewActivity;
import java.net.URI;
import u8.C4910c;

/* loaded from: classes4.dex */
public final class i extends WebChromeClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47191a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f47192b;

    public i(u9.d dVar) {
        this.f47192b = dVar;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        switch (this.f47191a) {
            case 1:
                if ((consoleMessage != null ? consoleMessage.messageLevel() : null) == ConsoleMessage.MessageLevel.ERROR) {
                    u9.d dVar = (u9.d) this.f47192b;
                    String message = consoleMessage.message();
                    if (message == null) {
                        message = "";
                    }
                    int lineNumber = consoleMessage.lineNumber();
                    String sourceId = consoleMessage.sourceId();
                    String str = sourceId != null ? sourceId : "";
                    dVar.getClass();
                    K8.c cVar = dVar.f55438a;
                    String str2 = SystemUtils.UNKNOWN;
                    try {
                        String host = new URI(str).getHost();
                        if (host != null) {
                            String str3 = host.length() != 0 ? host : null;
                            if (str3 != null) {
                                str2 = str3;
                            }
                        }
                    } catch (Exception unused) {
                    }
                    ((C4910c) cVar).h("redirect_js_error", "RedirectJsError", "message=" + message + " | line=" + lineNumber + " | source=" + str2, null);
                }
                break;
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z5, boolean z6, Message message) {
        switch (this.f47191a) {
            case 0:
                h hVar = new h(this);
                WebView webView2 = new WebView(((WebViewActivity) this.f47192b).f47499c.getContext());
                webView2.setWebViewClient(hVar);
                ((WebView.WebViewTransport) message.obj).setWebView(webView2);
                message.sendToTarget();
                return true;
            default:
                return super.onCreateWindow(webView, z5, z6, message);
        }
    }

    public i(WebViewActivity webViewActivity) {
        this.f47192b = webViewActivity;
    }
}
