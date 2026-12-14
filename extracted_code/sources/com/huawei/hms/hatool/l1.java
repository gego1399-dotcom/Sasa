package com.huawei.hms.hatool;

/* loaded from: classes4.dex */
public class l1 {

    /* renamed from: a, reason: collision with root package name */
    private s0 f34297a;

    /* renamed from: b, reason: collision with root package name */
    private s0 f34298b;

    /* renamed from: c, reason: collision with root package name */
    private s0 f34299c;

    /* renamed from: d, reason: collision with root package name */
    private s0 f34300d;

    public l1(String str) {
    }

    public s0 a() {
        return this.f34299c;
    }

    public s0 b() {
        return this.f34297a;
    }

    public s0 c() {
        return this.f34298b;
    }

    public s0 d() {
        return this.f34300d;
    }

    public s0 a(String str) {
        if (str.equals("oper")) {
            return c();
        }
        if (str.equals("maint")) {
            return b();
        }
        if (str.equals("diffprivacy")) {
            return a();
        }
        if (str.equals("preins")) {
            return d();
        }
        v.f("hmsSdk", "HiAnalyticsInstData.getConfig(type): wrong type: ".concat(str));
        return null;
    }

    public void b(s0 s0Var) {
        this.f34298b = s0Var;
    }

    public void a(s0 s0Var) {
        this.f34297a = s0Var;
    }
}
