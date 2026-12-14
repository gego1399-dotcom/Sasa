package io.sentry.transport;

import io.sentry.ILogger;
import io.sentry.N0;
import io.sentry.SentryDateProvider;
import io.sentry.SentryLevel;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class l extends ThreadPoolExecutor implements AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    public final int f49572a;

    /* renamed from: b, reason: collision with root package name */
    public N0 f49573b;

    /* renamed from: c, reason: collision with root package name */
    public final ILogger f49574c;

    /* renamed from: d, reason: collision with root package name */
    public final SentryDateProvider f49575d;

    /* renamed from: e, reason: collision with root package name */
    public final Zg.a f49576e;

    public l(int i10, Gh.a aVar, a aVar2, ILogger iLogger, SentryDateProvider sentryDateProvider) {
        super(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), aVar, aVar2);
        this.f49573b = null;
        this.f49576e = new Zg.a(24);
        this.f49572a = i10;
        this.f49574c = iLogger;
        this.f49575d = sentryDateProvider;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th2) {
        Zg.a aVar = this.f49576e;
        try {
            super.afterExecute(runnable, th2);
        } finally {
            n nVar = (n) aVar.f19319b;
            int i10 = n.f49577a;
            nVar.releaseShared(1);
        }
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean isTerminated;
        if (this == ForkJoinPool.commonPool() || (isTerminated = isTerminated())) {
            return;
        }
        shutdown();
        boolean z5 = false;
        while (!isTerminated) {
            try {
                isTerminated = awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z5) {
                    shutdownNow();
                    z5 = true;
                }
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable) {
        Zg.a aVar = this.f49576e;
        n nVar = (n) aVar.f19319b;
        n nVar2 = (n) aVar.f19319b;
        int a2 = n.a(nVar);
        int i10 = this.f49572a;
        ILogger iLogger = this.f49574c;
        SentryDateProvider sentryDateProvider = this.f49575d;
        if (a2 >= i10) {
            this.f49573b = sentryDateProvider.a();
            iLogger.n(SentryLevel.WARNING, "Submit cancelled", new Object[0]);
            return new k();
        }
        n.b(nVar2);
        try {
            return super.submit(runnable);
        } catch (RejectedExecutionException e10) {
            nVar2.releaseShared(1);
            this.f49573b = sentryDateProvider.a();
            iLogger.j(SentryLevel.WARNING, "Submit rejected by thread pool executor", e10);
            return new k();
        }
    }
}
