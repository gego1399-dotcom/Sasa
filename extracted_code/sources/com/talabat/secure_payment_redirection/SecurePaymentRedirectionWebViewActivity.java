package com.talabat.secure_payment_redirection;

import Na.Q;
import V3.C0988s;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.ProgressBar;
import com.google.android.material.appbar.MaterialToolbar;
import com.huawei.hms.flutter.map.constants.Param;
import com.talabat.R;
import gh.b;
import gh.c;
import gh.e;
import java.net.URL;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import l.AbstractActivityC4104k;
import l.AbstractC4094a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/talabat/secure_payment_redirection/SecurePaymentRedirectionWebViewActivity;", "Ll/k;", "<init>", "()V", "secure_payment_redirection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SecurePaymentRedirectionWebViewActivity extends AbstractActivityC4104k {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f41529w = 0;
    public final ArrayList u = new ArrayList();

    /* renamed from: v, reason: collision with root package name */
    public boolean f41530v;

    public static final boolean b0(SecurePaymentRedirectionWebViewActivity securePaymentRedirectionWebViewActivity, String str) {
        boolean z5;
        ArrayList arrayList = securePaymentRedirectionWebViewActivity.u;
        if (securePaymentRedirectionWebViewActivity.f41530v || str == null || str.length() == 0) {
            return false;
        }
        if (!Intrinsics.areEqual(CollectionsKt.W(arrayList), str)) {
            arrayList.add(str);
        }
        try {
            String host = new URL(str).getHost();
            Intrinsics.c(host, "getHost(...)");
            z5 = StringsKt.w1(host, "talabat.com", true);
        } catch (Exception unused) {
            z5 = false;
        }
        if (!z5) {
            return false;
        }
        if (StringsKt.w1(str, "THANKYOU", true)) {
            Lazy lazy = b.f45357d;
            c cVar = Zl.b.x().f45358a;
            securePaymentRedirectionWebViewActivity.f41530v = true;
            if (cVar != null) {
                cVar.invoke(arrayList);
            }
            securePaymentRedirectionWebViewActivity.finish();
        } else {
            if (!StringsKt.w1(str, Param.ERROR, true)) {
                return false;
            }
            Lazy lazy2 = b.f45357d;
            c cVar2 = Zl.b.x().f45359b;
            securePaymentRedirectionWebViewActivity.f41530v = true;
            if (cVar2 != null) {
                cVar2.invoke(arrayList);
            }
            securePaymentRedirectionWebViewActivity.finish();
        }
        return true;
    }

    @Override // androidx.fragment.app.N, e.n, E1.AbstractActivityC0268h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_secure_payment_redirection_web_view);
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(R.id.toolbar);
        setSupportActionBar(materialToolbar);
        materialToolbar.setNavigationOnClickListener(new Q(17, this));
        AbstractC4094a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.t("");
        }
        AbstractC4094a supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.p(true);
        }
        AbstractC4094a supportActionBar3 = getSupportActionBar();
        if (supportActionBar3 != null) {
            supportActionBar3.q();
        }
        WebView webView = (WebView) findViewById(R.id.web_view);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.progress_bar);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.setWebViewClient(new e(this, progressBar));
        String stringExtra = getIntent().getStringExtra("redirectUrl");
        webView.loadUrl(stringExtra != null ? stringExtra : "");
        getOnBackPressedDispatcher().a(this, new C0988s(this));
    }
}
