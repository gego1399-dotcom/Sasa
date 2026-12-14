package Sf;

import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;

/* loaded from: classes4.dex */
public final class b extends WebChromeClient {
    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        int i10 = c.f15091a[consoleMessage.messageLevel().ordinal()];
        if (i10 == 1) {
            com.bumptech.glide.c.l(consoleMessage.message());
            return true;
        }
        if (i10 == 2) {
            com.bumptech.glide.c.i(consoleMessage.message());
            return true;
        }
        String message = consoleMessage.message();
        if (i10 != 3) {
            com.bumptech.glide.c.h(message);
            return true;
        }
        com.bumptech.glide.c.f(2, null, message);
        return true;
    }
}
