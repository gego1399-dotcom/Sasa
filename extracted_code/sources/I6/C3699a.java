package i6;

import android.webkit.ConsoleMessage;
import com.braze.ui.BrazeWebViewActivity$createWebChromeClient$1;
import com.braze.ui.inappmessage.views.InAppMessageHtmlBaseView$messageWebView$6;
import kotlin.jvm.functions.Function0;

/* renamed from: i6.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3699a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46963a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConsoleMessage f46964b;

    public /* synthetic */ C3699a(ConsoleMessage consoleMessage, int i10) {
        this.f46963a = i10;
        this.f46964b = consoleMessage;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String onConsoleMessage$lambda$0;
        String onConsoleMessage$lambda$02;
        switch (this.f46963a) {
            case 0:
                onConsoleMessage$lambda$0 = BrazeWebViewActivity$createWebChromeClient$1.onConsoleMessage$lambda$0(this.f46964b);
                return onConsoleMessage$lambda$0;
            default:
                onConsoleMessage$lambda$02 = InAppMessageHtmlBaseView$messageWebView$6.onConsoleMessage$lambda$0(this.f46964b);
                return onConsoleMessage$lambda$02;
        }
    }
}
