package io.sentry;

import io.sentry.util.AutoClosableReentrantLock;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.sentry.y, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3895y {

    /* renamed from: i, reason: collision with root package name */
    public static volatile C3895y f49692i;

    /* renamed from: a, reason: collision with root package name */
    public final long f49694a;

    /* renamed from: b, reason: collision with root package name */
    public volatile String f49695b;

    /* renamed from: c, reason: collision with root package name */
    public volatile long f49696c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f49697d;

    /* renamed from: e, reason: collision with root package name */
    public final CallableC3891w f49698e;

    /* renamed from: f, reason: collision with root package name */
    public final ThreadPoolExecutor f49699f;

    /* renamed from: g, reason: collision with root package name */
    public static final long f49690g = TimeUnit.HOURS.toMillis(5);

    /* renamed from: h, reason: collision with root package name */
    public static final long f49691h = TimeUnit.SECONDS.toMillis(1);

    /* renamed from: j, reason: collision with root package name */
    public static final AutoClosableReentrantLock f49693j = new AutoClosableReentrantLock();

    public C3895y() {
        CallableC3891w callableC3891w = new CallableC3891w(0);
        this.f49697d = new AtomicBoolean(false);
        this.f49694a = f49690g;
        this.f49698e = callableC3891w;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC3893x());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f49699f = threadPoolExecutor;
        d();
    }

    public static C3895y c() {
        if (f49692i == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = f49693j;
            autoClosableReentrantLock.a();
            try {
                if (f49692i == null) {
                    f49692i = new C3895y();
                }
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        return f49692i;
    }

    public final void a() {
        this.f49699f.shutdown();
    }

    public final String b() {
        if (this.f49696c < System.currentTimeMillis() && this.f49697d.compareAndSet(false, true)) {
            d();
        }
        return this.f49695b;
    }

    public final void d() {
        try {
            this.f49699f.submit(new D4.j(2, this)).get(f49691h, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            this.f49696c = TimeUnit.SECONDS.toMillis(1L) + System.currentTimeMillis();
        } catch (RuntimeException | ExecutionException | TimeoutException unused2) {
            this.f49696c = TimeUnit.SECONDS.toMillis(1L) + System.currentTimeMillis();
        }
    }
}
