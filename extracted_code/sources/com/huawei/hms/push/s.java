package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.log.HMSLog;

/* loaded from: classes4.dex */
public class s {

    /* renamed from: c, reason: collision with root package name */
    private static final String[] f34927c = {"url", "app", "cosa", "rp"};

    /* renamed from: a, reason: collision with root package name */
    private Context f34928a;

    /* renamed from: b, reason: collision with root package name */
    private m f34929b;

    public s(Context context, m mVar) {
        this.f34928a = context;
        this.f34929b = mVar;
    }

    public static boolean a(String str) {
        for (String str2 : f34927c) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    private void b() {
        HMSLog.i("PushSelfShowLog", "run into launchCosaApp");
        try {
            HMSLog.i("PushSelfShowLog", "enter launchExistApp cosa, appPackageName =" + this.f34929b.d() + ",and msg.intentUri is " + this.f34929b.n());
            Intent b7 = d.b(this.f34928a, this.f34929b.d());
            boolean z5 = false;
            if (this.f34929b.n() != null) {
                try {
                    Intent parseUri = Intent.parseUri(this.f34929b.n(), 0);
                    parseUri.setSelector(null);
                    HMSLog.i("PushSelfShowLog", "Intent.parseUri(msg.intentUri, 0), action:" + parseUri.getAction());
                    z5 = d.a(this.f34928a, this.f34929b.d(), parseUri).booleanValue();
                    if (z5) {
                        b7 = parseUri;
                    }
                } catch (Exception e10) {
                    HMSLog.w("PushSelfShowLog", "intentUri error." + e10.toString());
                }
            } else if (this.f34929b.a() != null) {
                Intent intent = new Intent(this.f34929b.a());
                if (d.a(this.f34928a, this.f34929b.d(), intent).booleanValue()) {
                    b7 = intent;
                }
            }
            if (b7 == null) {
                HMSLog.i("PushSelfShowLog", "launchCosaApp,intent == null");
                return;
            }
            b7.setPackage(this.f34929b.d());
            if (z5) {
                b7.addFlags(268435456);
            } else {
                b7.setFlags(805437440);
            }
            this.f34928a.startActivity(b7);
        } catch (Exception e11) {
            HMSLog.e("PushSelfShowLog", "launch Cosa App exception." + e11.toString());
        }
    }

    public void c() {
        m mVar;
        HMSLog.d("PushSelfShowLog", "enter launchNotify()");
        if (this.f34928a == null || (mVar = this.f34929b) == null) {
            HMSLog.d("PushSelfShowLog", "launchNotify  context or msg is null");
            return;
        }
        if ("app".equals(mVar.i())) {
            a();
            return;
        }
        if ("cosa".equals(this.f34929b.i())) {
            b();
            return;
        }
        if ("rp".equals(this.f34929b.i())) {
            HMSLog.w("PushSelfShowLog", this.f34929b.i() + " not support rich message.");
            return;
        }
        if ("url".equals(this.f34929b.i())) {
            HMSLog.w("PushSelfShowLog", this.f34929b.i() + " not support URL.");
            return;
        }
        HMSLog.d("PushSelfShowLog", this.f34929b.i() + " is not exist in hShowType");
    }

    private void a() {
        try {
            HMSLog.i("PushSelfShowLog", "enter launchApp, appPackageName =" + this.f34929b.d());
            if (d.c(this.f34928a, this.f34929b.d())) {
                b();
            }
        } catch (Exception e10) {
            HMSLog.e("PushSelfShowLog", "launchApp error:" + e10.toString());
        }
    }
}
