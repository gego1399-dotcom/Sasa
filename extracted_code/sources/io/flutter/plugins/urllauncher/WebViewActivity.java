package io.flutter.plugins.urllauncher;

import F1.b;
import Y2.a;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebView;
import ii.g;
import ii.i;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class WebViewActivity extends Activity {

    /* renamed from: c, reason: collision with root package name */
    public WebView f47499c;

    /* renamed from: a, reason: collision with root package name */
    public final a f47497a = new a(2, this);

    /* renamed from: b, reason: collision with root package name */
    public final g f47498b = new g();

    /* renamed from: d, reason: collision with root package name */
    public final IntentFilter f47500d = new IntentFilter("close action");

    public static Intent a(Context context, String str, boolean z5, boolean z6, Bundle bundle) {
        return new Intent(context, (Class<?>) WebViewActivity.class).putExtra("url", str).putExtra("enableJavaScript", z5).putExtra("enableDomStorage", z6).putExtra("com.android.browser.headers", bundle);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Map<String, String> map;
        super.onCreate(bundle);
        WebView webView = new WebView(this);
        this.f47499c = webView;
        setContentView(webView);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("url");
        boolean booleanExtra = intent.getBooleanExtra("enableJavaScript", false);
        boolean booleanExtra2 = intent.getBooleanExtra("enableDomStorage", false);
        Bundle bundleExtra = intent.getBundleExtra("com.android.browser.headers");
        if (bundleExtra == null) {
            map = Collections.EMPTY_MAP;
        } else {
            HashMap hashMap = new HashMap();
            for (String str : bundleExtra.keySet()) {
                hashMap.put(str, bundleExtra.getString(str));
            }
            map = hashMap;
        }
        this.f47499c.loadUrl(stringExtra, map);
        this.f47499c.getSettings().setJavaScriptEnabled(booleanExtra);
        this.f47499c.getSettings().setDomStorageEnabled(booleanExtra2);
        this.f47499c.setWebViewClient(this.f47498b);
        this.f47499c.getSettings().setSupportMultipleWindows(true);
        this.f47499c.setWebChromeClient(new i(this));
        b.j(this, this.f47497a, this.f47500d, 2);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.f47497a);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || !this.f47499c.canGoBack()) {
            return super.onKeyDown(i10, keyEvent);
        }
        this.f47499c.goBack();
        return true;
    }
}
