package com.huawei.hms.push.utils.ha;

/* loaded from: classes4.dex */
public class PushAnalyticsCenter {

    /* renamed from: a, reason: collision with root package name */
    private PushBaseAnalytics f34940a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static PushAnalyticsCenter f34941a = new PushAnalyticsCenter();
    }

    public static PushAnalyticsCenter getInstance() {
        return a.f34941a;
    }

    public PushBaseAnalytics getPushAnalytics() {
        return this.f34940a;
    }

    public void register(PushBaseAnalytics pushBaseAnalytics) {
        this.f34940a = pushBaseAnalytics;
    }
}
