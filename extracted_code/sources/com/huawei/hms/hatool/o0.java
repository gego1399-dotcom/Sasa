package com.huawei.hms.hatool;

import android.text.TextUtils;

/* loaded from: classes4.dex */
public class o0 {

    /* renamed from: c, reason: collision with root package name */
    private static o0 f34315c;

    /* renamed from: a, reason: collision with root package name */
    private String f34316a;

    /* renamed from: b, reason: collision with root package name */
    private String f34317b;

    private String b(String str) {
        return f() ? Df.a.d("analytics_keystore", str) : n.b(str, e());
    }

    private String c() {
        String a2 = d.a(q0.i(), "Privacy_MY", "PrivacyData", "");
        if (!TextUtils.isEmpty(a2)) {
            return a(a2);
        }
        String c2 = Ef.a.c(16);
        c(b(c2));
        return c2;
    }

    public static o0 d() {
        if (f34315c == null) {
            g();
        }
        return f34315c;
    }

    private String e() {
        if (TextUtils.isEmpty(this.f34317b)) {
            this.f34317b = new x().a();
        }
        return this.f34317b;
    }

    private boolean f() {
        return true;
    }

    private static synchronized void g() {
        synchronized (o0.class) {
            if (f34315c == null) {
                f34315c = new o0();
            }
        }
    }

    public String a() {
        if (TextUtils.isEmpty(this.f34316a)) {
            this.f34316a = c();
        }
        return this.f34316a;
    }

    private String a(String str) {
        String b7 = f() ? Df.a.b("analytics_keystore", str) : "";
        if (!TextUtils.isEmpty(b7)) {
            return b7;
        }
        v.c("hmsSdk", "deCrypt work key first");
        String a2 = n.a(str, e());
        if (!TextUtils.isEmpty(a2)) {
            if (f()) {
                c(b(a2));
                x.c();
            }
            return a2;
        }
        String c2 = Ef.a.c(16);
        c(b(c2));
        if (f()) {
            x.c();
        }
        return c2;
    }

    private boolean c(String str) {
        v.c("hmsSdk", "refresh sp aes key");
        if (TextUtils.isEmpty(str)) {
            v.c("hmsSdk", "refreshLocalKey(): encrypted key is empty");
            return false;
        }
        d.b(q0.i(), "Privacy_MY", "PrivacyData", str);
        d.b(q0.i(), "Privacy_MY", "flashKeyTime", System.currentTimeMillis());
        return true;
    }

    public void b() {
        String c2 = Ef.a.c(16);
        if (c(b(c2))) {
            this.f34316a = c2;
        }
    }
}
