package com.huawei.hms.aaid.plugin;

/* loaded from: classes4.dex */
public class ProxyCenter {
    private PushProxy proxy;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static ProxyCenter f33555a = new ProxyCenter();
    }

    private static ProxyCenter getInstance() {
        return a.f33555a;
    }

    public static PushProxy getProxy() {
        return getInstance().proxy;
    }

    public static void register(PushProxy pushProxy) {
        getInstance().proxy = pushProxy;
    }
}
