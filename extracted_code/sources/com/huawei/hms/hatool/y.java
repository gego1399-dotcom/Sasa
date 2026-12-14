package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class y {

    /* renamed from: b, reason: collision with root package name */
    private static y f34369b;

    /* renamed from: a, reason: collision with root package name */
    private volatile Map<String, p0> f34370a = new HashMap();

    private y() {
    }

    private p0 a(String str) {
        if (!this.f34370a.containsKey(str)) {
            this.f34370a.put(str, new p0());
        }
        return this.f34370a.get(str);
    }

    private static synchronized void b() {
        synchronized (y.class) {
            if (f34369b == null) {
                f34369b = new y();
            }
        }
    }

    public p0 a(String str, long j10) {
        p0 a2 = a(str);
        a2.a(j10);
        return a2;
    }

    public static y a() {
        if (f34369b == null) {
            b();
        }
        return f34369b;
    }
}
