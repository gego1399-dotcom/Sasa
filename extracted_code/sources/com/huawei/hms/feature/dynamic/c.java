package com.huawei.hms.feature.dynamic;

import com.huawei.hms.common.util.Logger;
import j0.f;
import java.lang.Thread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f34013a = "ExecutorsManager";

    /* renamed from: b, reason: collision with root package name */
    private static final long f34014b = 60;

    public static class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private final AtomicInteger f34015a = new AtomicInteger(1);

        /* renamed from: b, reason: collision with root package name */
        private final String f34016b;

        /* renamed from: com.huawei.hms.feature.dynamic.c$a$a, reason: collision with other inner class name */
        public class C0004a implements Thread.UncaughtExceptionHandler {
            public C0004a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th2) {
                Logger.e(c.f34013a, thread.getName() + " : " + th2.getMessage());
            }
        }

        public a(String str) {
            this.f34016b = f.h(str, "-thread-");
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f34016b + this.f34015a.getAndIncrement());
            thread.setUncaughtExceptionHandler(new C0004a());
            return thread;
        }
    }

    public static ExecutorService a(int i10, String str) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i10, i10, f34014b, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a(str));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
