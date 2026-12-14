package com.checkout.components.redirecthandler.customtab;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.C1301e0;
import e.n;
import i.C3620g;
import io.sentry.android.core.w0;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import o2.C4479d;
import r9.AbstractC4707e;
import r9.C4703a;
import r9.C4704b;
import r9.C4716n;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/checkout/components/redirecthandler/customtab/RedirectAuthTabActivity;", "Le/n;", "<init>", "()V", "redirect-handler_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RedirectAuthTabActivity extends n {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f26328v = 0;
    public C3620g u;

    @Override // e.n, E1.AbstractActivityC0268h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        C4703a c4703a = null;
        String stringExtra = intent != null ? intent.getStringExtra("com.checkout.components.redirecthandler.AUTH_TAB_REGISTRY_KEY") : null;
        if (stringExtra != null) {
            LinkedHashMap linkedHashMap = AbstractC4707e.f54537a;
            if (linkedHashMap.containsKey(stringExtra)) {
                this.u = getActivityResultRegistry().d(stringExtra, new C1301e0(2), new w0(9, stringExtra, this));
                if (bundle == null) {
                    C4716n c4716n = (C4716n) linkedHashMap.get(stringExtra);
                    if (c4716n != null) {
                        C4703a c4703a2 = c4716n.f54577a;
                        c4716n.f54577a = null;
                        c4703a = c4703a2;
                    }
                    if (c4703a == null) {
                        finish();
                        return;
                    }
                    try {
                        C4479d c4479d = c4703a.f54533a;
                        C3620g c3620g = this.u;
                        if (c3620g == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        Uri uri = c4703a.f54534b;
                        Intent intent2 = (Intent) c4479d.f53358b;
                        intent2.setData(uri);
                        intent2.putExtra("androidx.browser.auth.extra.REDIRECT_SCHEME", "cko-redirect");
                        c3620g.a(intent2);
                        return;
                    } catch (Exception e10) {
                        C4704b c4704b = new C4704b(e10);
                        C4716n c4716n2 = (C4716n) AbstractC4707e.f54537a.remove(stringExtra);
                        if (c4716n2 != null) {
                            c4716n2.f54578b.invoke(c4704b);
                        }
                        finish();
                        return;
                    }
                }
                return;
            }
        }
        finish();
    }
}
