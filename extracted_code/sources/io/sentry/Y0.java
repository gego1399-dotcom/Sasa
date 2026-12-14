package io.sentry;

import io.sentry.util.AutoClosableReentrantLock;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class Y0 implements ISentryExecutorService {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f48063a;

    /* renamed from: b, reason: collision with root package name */
    public final AutoClosableReentrantLock f48064b;

    /* renamed from: c, reason: collision with root package name */
    public final SentryOptions f48065c;

    public Y0(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, SentryOptions sentryOptions) {
        this.f48064b = new AutoClosableReentrantLock();
        this.f48063a = scheduledThreadPoolExecutor;
        this.f48065c = sentryOptions;
    }

    @Override // io.sentry.ISentryExecutorService
    public final void a(long j10) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f48063a;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48064b;
        autoClosableReentrantLock.a();
        try {
            if (!scheduledThreadPoolExecutor.isShutdown()) {
                scheduledThreadPoolExecutor.shutdown();
                try {
                    if (!scheduledThreadPoolExecutor.awaitTermination(j10, TimeUnit.MILLISECONDS)) {
                        scheduledThreadPoolExecutor.shutdownNow();
                    }
                } catch (InterruptedException unused) {
                    scheduledThreadPoolExecutor.shutdownNow();
                    Thread.currentThread().interrupt();
                }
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

    @Override // io.sentry.ISentryExecutorService
    public final boolean isClosed() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48064b;
        autoClosableReentrantLock.a();
        try {
            boolean isShutdown = this.f48063a.isShutdown();
            autoClosableReentrantLock.close();
            return isShutdown;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.ISentryExecutorService
    public final Future schedule(Runnable runnable, long j10) {
        return this.f48063a.schedule(runnable, j10, TimeUnit.MILLISECONDS);
    }

    @Override // io.sentry.ISentryExecutorService
    public final Future submit(Runnable runnable) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f48063a;
        if (scheduledThreadPoolExecutor.getQueue().size() >= 271) {
            scheduledThreadPoolExecutor.purge();
        }
        if (scheduledThreadPoolExecutor.getQueue().size() < 271) {
            return scheduledThreadPoolExecutor.submit(runnable);
        }
        SentryOptions sentryOptions = this.f48065c;
        if (sentryOptions != null) {
            sentryOptions.getLogger().n(SentryLevel.WARNING, "Task " + runnable + " rejected from " + scheduledThreadPoolExecutor, new Object[0]);
        }
        return new FutureC3845c();
    }

    public Y0(SentryOptions sentryOptions) {
        this(new ScheduledThreadPoolExecutor(1, new Gh.a(1)), sentryOptions);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Y0(SentryOptions sentryOptions, int i10) {
        this(sentryOptions);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f48063a.setRemoveOnCancelPolicy(true);
        this.f48063a.setKeepAliveTime(30L, timeUnit);
        this.f48063a.allowCoreThreadTimeOut(true);
        this.f48063a.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
    }

    public Y0() {
        this(new ScheduledThreadPoolExecutor(1, new Gh.a(1)), (SentryOptions) null);
    }
}
