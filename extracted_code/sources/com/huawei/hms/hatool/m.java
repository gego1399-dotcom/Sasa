package com.huawei.hms.hatool;

import android.content.Context;

/* loaded from: classes4.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    private static m f34301b;

    /* renamed from: c, reason: collision with root package name */
    private static final Object f34302c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private Context f34303a;

    private m() {
    }

    public static m a() {
        if (f34301b == null) {
            b();
        }
        return f34301b;
    }

    private static synchronized void b() {
        synchronized (m.class) {
            if (f34301b == null) {
                f34301b = new m();
            }
        }
    }

    public void a(Context context) {
        synchronized (f34302c) {
            try {
                if (this.f34303a != null) {
                    v.f("hmsSdk", "DataManager already initialized.");
                    return;
                }
                this.f34303a = context;
                s.c().b().a(this.f34303a);
                s.c().b().j(context.getPackageName());
                j.a().a(context);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void a(String str) {
        v.c("hmsSdk", "HiAnalyticsDataManager.setAppid(String appid) is execute.");
        Context context = this.f34303a;
        if (context == null) {
            v.e("hmsSdk", "sdk is not init");
        } else {
            s.c().b().i(e1.a("appID", str, "[a-zA-Z0-9_][a-zA-Z0-9. _-]{0,255}", context.getPackageName()));
        }
    }
}
