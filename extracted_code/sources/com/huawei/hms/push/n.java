package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.log.HMSLog;

/* loaded from: classes4.dex */
public class n extends Thread {

    /* renamed from: a, reason: collision with root package name */
    private Context f34918a;

    /* renamed from: b, reason: collision with root package name */
    private m f34919b;

    public n(Context context, m mVar) {
        this.f34918a = context;
        this.f34919b = mVar;
    }

    private static Intent a(Context context, m mVar) {
        Intent parseUri;
        if (mVar == null) {
            return null;
        }
        Intent b7 = d.b(context, mVar.d());
        if (mVar.n() == null) {
            if (mVar.a() != null) {
                Intent intent = new Intent(mVar.a());
                if (d.a(context, mVar.d(), intent).booleanValue()) {
                    b7 = intent;
                }
            }
            b7.setPackage(mVar.d());
            return b7;
        }
        try {
            parseUri = Intent.parseUri(mVar.n(), 0);
            parseUri.setSelector(null);
            HMSLog.d("PushSelfShowLog", "Intent.parseUri(msg.intentUri, 0), action:" + parseUri.getAction());
        } catch (Exception e10) {
            HMSLog.w("PushSelfShowLog", "intentUri error," + e10.toString());
        }
        return d.a(context, mVar.d(), parseUri).booleanValue() ? parseUri : b7;
    }

    private boolean b(Context context) {
        if ("cosa".equals(this.f34919b.i())) {
            return a(context);
        }
        return true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        HMSLog.i("PushSelfShowLog", "enter run()");
        try {
            if (b(this.f34918a) && !b(this.f34918a, this.f34919b)) {
                l.a(this.f34918a, this.f34919b);
            }
        } catch (Exception e10) {
            HMSLog.e("PushSelfShowLog", e10.toString());
        }
    }

    private boolean b(Context context, m mVar) {
        if (!"cosa".equals(mVar.i()) || a(context, mVar) != null) {
            return false;
        }
        HMSLog.d("PushSelfShowLog", "launchCosaApp,intent == null");
        return true;
    }

    private boolean a(Context context) {
        return d.c(context, this.f34919b.d());
    }
}
