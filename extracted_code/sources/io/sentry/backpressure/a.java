package io.sentry.backpressure;

import com.google.firebase.messaging.ServiceStarter;
import com.huawei.hms.android.HwBuildEx;
import io.sentry.IScopes;
import io.sentry.ISentryExecutorService;
import io.sentry.ScopesAdapter;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes4.dex */
public final class a implements IBackpressureMonitor, Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f49000a;

    /* renamed from: b, reason: collision with root package name */
    public final IScopes f49001b;

    /* renamed from: c, reason: collision with root package name */
    public int f49002c = 0;

    /* renamed from: d, reason: collision with root package name */
    public volatile Future f49003d = null;

    /* renamed from: e, reason: collision with root package name */
    public final AutoClosableReentrantLock f49004e = new AutoClosableReentrantLock();

    public a(SentryOptions sentryOptions, ScopesAdapter scopesAdapter) {
        this.f49000a = sentryOptions;
        this.f49001b = scopesAdapter;
    }

    @Override // io.sentry.backpressure.IBackpressureMonitor
    public final int a() {
        return this.f49002c;
    }

    public final void b(int i10) {
        ISentryExecutorService executorService = this.f49000a.getExecutorService();
        if (executorService.isClosed()) {
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f49004e;
        autoClosableReentrantLock.a();
        try {
            try {
                this.f49003d = executorService.schedule(this, i10);
            } catch (RejectedExecutionException e10) {
                this.f49000a.getLogger().j(SentryLevel.WARNING, "Backpressure monitor reschedule task rejected", e10);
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

    @Override // io.sentry.backpressure.IBackpressureMonitor
    public final void close() {
        Future future = this.f49003d;
        if (future != null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f49004e;
            autoClosableReentrantLock.a();
            try {
                future.cancel(true);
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
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean isHealthy = this.f49001b.isHealthy();
        SentryOptions sentryOptions = this.f49000a;
        if (isHealthy) {
            if (this.f49002c > 0) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Health check positive, reverting to normal sampling.", new Object[0]);
            }
            this.f49002c = 0;
        } else {
            int i10 = this.f49002c;
            if (i10 < 10) {
                this.f49002c = i10 + 1;
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Health check negative, downsampling with a factor of %d", Integer.valueOf(this.f49002c));
            }
        }
        b(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
    }

    @Override // io.sentry.backpressure.IBackpressureMonitor
    public final void start() {
        b(ServiceStarter.ERROR_UNKNOWN);
    }
}
