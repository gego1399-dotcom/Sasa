package io.sentry.android.core;

import io.sentry.IConnectionStatusProvider;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.LazyEvaluator;
import java.io.Closeable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
final class SendCachedEnvelopeIntegration implements Integration, io.sentry.A, Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final io.sentry.E0 f48219a;

    /* renamed from: b, reason: collision with root package name */
    public final LazyEvaluator f48220b;

    /* renamed from: d, reason: collision with root package name */
    public IConnectionStatusProvider f48222d;

    /* renamed from: e, reason: collision with root package name */
    public IScopes f48223e;

    /* renamed from: f, reason: collision with root package name */
    public SentryAndroidOptions f48224f;

    /* renamed from: g, reason: collision with root package name */
    public dg.M f48225g;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f48221c = new AtomicBoolean(false);

    /* renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f48226h = new AtomicBoolean(false);

    /* renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f48227i = new AtomicBoolean(false);

    /* renamed from: j, reason: collision with root package name */
    public final AutoClosableReentrantLock f48228j = new AutoClosableReentrantLock();

    public SendCachedEnvelopeIntegration(io.sentry.E0 e02, LazyEvaluator lazyEvaluator) {
        this.f48219a = e02;
        this.f48220b = lazyEvaluator;
    }

    public final void a(IScopes iScopes, SentryAndroidOptions sentryAndroidOptions) {
        try {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f48228j;
            autoClosableReentrantLock.a();
            try {
                Future submit = sentryAndroidOptions.getExecutorService().submit(new n0(this, sentryAndroidOptions, iScopes));
                if (((Boolean) this.f48220b.a()).booleanValue() && this.f48221c.compareAndSet(false, true)) {
                    sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "Startup Crash marker exists, blocking flush.", new Object[0]);
                    try {
                        submit.get(sentryAndroidOptions.getStartupCrashFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
                    } catch (TimeoutException unused) {
                        sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "Synchronous send timed out, continuing in the background.", new Object[0]);
                    }
                }
                sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "SendCachedEnvelopeIntegration installed.", new Object[0]);
                autoClosableReentrantLock.close();
            } finally {
            }
        } catch (RejectedExecutionException e10) {
            sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Failed to call the executor. Cached events will not be sent. Did you call Sentry.close()?", e10);
        } catch (Throwable th2) {
            sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Failed to call the executor. Cached events will not be sent", th2);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f48227i.set(true);
        IConnectionStatusProvider iConnectionStatusProvider = this.f48222d;
        if (iConnectionStatusProvider != null) {
            iConnectionStatusProvider.Y1(this);
        }
    }

    @Override // io.sentry.A
    public final void onConnectionStatusChanged(IConnectionStatusProvider.ConnectionStatus connectionStatus) {
        SentryAndroidOptions sentryAndroidOptions;
        IScopes iScopes = this.f48223e;
        if (iScopes == null || (sentryAndroidOptions = this.f48224f) == null || connectionStatus == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
            return;
        }
        a(iScopes, sentryAndroidOptions);
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        io.sentry.util.a.p(iScopes, "Scopes are required");
        this.f48223e = iScopes;
        SentryAndroidOptions sentryAndroidOptions = sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null;
        io.sentry.util.a.p(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f48224f = sentryAndroidOptions;
        String cacheDirPath = sentryOptions.getCacheDirPath();
        ILogger logger = sentryOptions.getLogger();
        this.f48219a.getClass();
        if (!io.sentry.E0.b(cacheDirPath, logger)) {
            sentryOptions.getLogger().n(SentryLevel.ERROR, "No cache dir path is defined in options.", new Object[0]);
        } else {
            io.sentry.util.a.a("SendCachedEnvelope");
            a(iScopes, this.f48224f);
        }
    }
}
