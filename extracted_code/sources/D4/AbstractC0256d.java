package D4;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.webkit.SafeBrowsingResponse;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.util.ArrayList;

/* renamed from: D4.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0256d {
    public static void a(SafeBrowsingResponse safeBrowsingResponse, boolean z5) {
        safeBrowsingResponse.backToSafety(z5);
    }

    public static Uri b() {
        return WebView.getSafeBrowsingPrivacyPolicyUrl();
    }

    public static void c(View view, AutofillManager autofillManager, int i10, boolean z5) {
        autofillManager.notifyViewVisibilityChanged(view, i10, z5);
    }

    public static void d(SafeBrowsingResponse safeBrowsingResponse, boolean z5) {
        safeBrowsingResponse.proceed(z5);
    }

    public static void e(ArrayList arrayList, ValueCallback valueCallback) {
        WebView.setSafeBrowsingWhitelist(arrayList, valueCallback);
    }

    public static void f(SafeBrowsingResponse safeBrowsingResponse, boolean z5) {
        safeBrowsingResponse.showInterstitial(z5);
    }

    public static void g(Context context, ValueCallback valueCallback) {
        WebView.startSafeBrowsing(context, valueCallback);
    }
}
