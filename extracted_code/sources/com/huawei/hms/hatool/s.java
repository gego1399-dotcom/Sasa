package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public final class s {

    /* renamed from: b, reason: collision with root package name */
    static Map<String, l1> f34335b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private static s f34336c;

    /* renamed from: a, reason: collision with root package name */
    private g1 f34337a = new g1();

    private s() {
    }

    public static s c() {
        if (f34336c == null) {
            d();
        }
        return f34336c;
    }

    private static synchronized void d() {
        synchronized (s.class) {
            if (f34336c == null) {
                f34336c = new s();
            }
        }
    }

    public l1 a(String str) {
        return f34335b.get(str);
    }

    public g1 b() {
        return this.f34337a;
    }

    public Set<String> a() {
        return f34335b.keySet();
    }

    public void a(String str, l1 l1Var) {
        f34335b.put(str, l1Var);
    }
}
