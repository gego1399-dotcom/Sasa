package com.checkout.components.redirecthandler.customtab;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oi.C4528d;
import pj.c;
import r9.C4713k;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/checkout/components/redirecthandler/customtab/RedirectActivity;", "Landroid/app/Activity;", "<init>", "()V", "com/checkout/components/redirecthandler/a", "redirect-handler_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RedirectActivity extends Activity {
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Intent intent) {
        if (c.f54024a == null) {
            finish();
            return;
        }
        Uri data = intent.getData();
        if (data == null) {
            C4528d c4528d = c.f54025b;
            if (c4528d != null) {
                c4528d.invoke("null_uri");
            }
            finish();
            return;
        }
        if (Intrinsics.areEqual(data.getScheme(), "cko-redirect") && Intrinsics.areEqual(data.getHost(), "redirect-callback")) {
            if (Intrinsics.areEqual(data.getPath(), "/" + getPackageName())) {
                Class cls = c.f54026c;
                String uri = data.toString();
                Intrinsics.c(uri, "toString(...)");
                C4713k c4713k = c.f54024a;
                if (c4713k != null) {
                    try {
                        c4713k.invoke(uri);
                    } finally {
                        c.f54024a = null;
                        c.f54026c = null;
                        c.f54025b = null;
                    }
                }
                if (cls != null) {
                    Intent intent2 = new Intent(this, (Class<?>) cls);
                    intent2.addFlags(603979776);
                    startActivity(intent2);
                }
                finish();
                return;
            }
        }
        C4528d c4528d2 = c.f54025b;
        if (c4528d2 != null) {
            c4528d2.invoke("invalid_uri_format");
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        Intrinsics.c(intent, "getIntent(...)");
        a(intent);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            setIntent(intent);
            a(intent);
        }
    }
}
