package com.huawei.hms.hatool;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public class b0 {

    /* renamed from: b, reason: collision with root package name */
    private static b0 f34198b;

    /* renamed from: c, reason: collision with root package name */
    private static b0 f34199c;

    /* renamed from: d, reason: collision with root package name */
    private static b0 f34200d;

    /* renamed from: a, reason: collision with root package name */
    private ThreadPoolExecutor f34201a = new ThreadPoolExecutor(0, 1, 60000, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(5000), new b());

    public static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private Runnable f34202a;

        public a(Runnable runnable) {
            this.f34202a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.f34202a;
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Exception unused) {
                    v.e("hmsSdk", "InnerTask : Exception has happened,From internal operations!");
                }
            }
        }
    }

    public static class b implements ThreadFactory {

        /* renamed from: d, reason: collision with root package name */
        private static final AtomicInteger f34203d = new AtomicInteger(1);

        /* renamed from: a, reason: collision with root package name */
        private final ThreadGroup f34204a;

        /* renamed from: b, reason: collision with root package name */
        private final AtomicInteger f34205b = new AtomicInteger(1);

        /* renamed from: c, reason: collision with root package name */
        private final String f34206c;

        public b() {
            SecurityManager securityManager = System.getSecurityManager();
            this.f34204a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.f34206c = "FormalHASDK-base-" + f34203d.getAndIncrement();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(this.f34204a, runnable, this.f34206c + this.f34205b.getAndIncrement(), 0L);
        }
    }

    static {
        new b0();
        new b0();
        f34198b = new b0();
        f34199c = new b0();
        f34200d = new b0();
    }

    private b0() {
    }

    public static b0 a() {
        return f34200d;
    }

    public static b0 b() {
        return f34199c;
    }

    public static b0 c() {
        return f34198b;
    }

    public void a(g gVar) {
        try {
            this.f34201a.execute(new a(gVar));
        } catch (RejectedExecutionException unused) {
            v.e("hmsSdk", "addToQueue() Exception has happened!Form rejected execution");
        }
    }
}
