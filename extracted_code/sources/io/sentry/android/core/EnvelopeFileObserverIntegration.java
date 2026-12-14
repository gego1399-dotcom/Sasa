package io.sentry.android.core;

import P4.RunnableC0690i;
import io.sentry.C3884s0;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;
import java.io.File;

/* loaded from: classes.dex */
public abstract class EnvelopeFileObserverIntegration implements Integration, Closeable {

    /* renamed from: a, reason: collision with root package name */
    public V f48145a;

    /* renamed from: b, reason: collision with root package name */
    public ILogger f48146b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f48147c = false;

    /* renamed from: d, reason: collision with root package name */
    public final AutoClosableReentrantLock f48148d = new AutoClosableReentrantLock();

    public static final class OutboxEnvelopeFileObserverIntegration extends EnvelopeFileObserverIntegration {
        private OutboxEnvelopeFileObserverIntegration() {
        }

        public /* synthetic */ OutboxEnvelopeFileObserverIntegration(int i10) {
            this();
        }
    }

    public final void a(IScopes iScopes, SentryOptions sentryOptions, String str) {
        if (!io.sentry.util.a.d(new File(str))) {
            sentryOptions.getLogger().n(SentryLevel.ERROR, "Failed to create outbox dir %s", str);
        }
        V v10 = new V(str, new C3884s0(iScopes, sentryOptions.getEnvelopeReader(), sentryOptions.getSerializer(), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis(), sentryOptions.getMaxQueueSize()), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis());
        this.f48145a = v10;
        try {
            v10.startWatching();
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "EnvelopeFileObserverIntegration installed.", new Object[0]);
            io.sentry.util.a.a("EnvelopeFileObserver");
        } catch (Throwable th2) {
            sentryOptions.getLogger().j(SentryLevel.ERROR, "Failed to initialize EnvelopeFileObserverIntegration.", th2);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48148d;
        autoClosableReentrantLock.a();
        try {
            this.f48147c = true;
            autoClosableReentrantLock.close();
            V v10 = this.f48145a;
            if (v10 != null) {
                v10.stopWatching();
                ILogger iLogger = this.f48146b;
                if (iLogger != null) {
                    iLogger.n(SentryLevel.DEBUG, "EnvelopeFileObserverIntegration removed.", new Object[0]);
                }
            }
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        EnvelopeFileObserverIntegration envelopeFileObserverIntegration;
        io.sentry.util.a.p(iScopes, "Scopes are required");
        this.f48146b = sentryOptions.getLogger();
        String outboxPath = sentryOptions.getOutboxPath();
        if (outboxPath == null) {
            this.f48146b.n(SentryLevel.WARNING, "Null given as a path to EnvelopeFileObserverIntegration. Nothing will be registered.", new Object[0]);
            return;
        }
        this.f48146b.n(SentryLevel.DEBUG, "Registering EnvelopeFileObserverIntegration for path: %s", outboxPath);
        try {
            envelopeFileObserverIntegration = this;
            try {
                sentryOptions.getExecutorService().submit(new RunnableC0690i(envelopeFileObserverIntegration, iScopes, sentryOptions, outboxPath, 1));
            } catch (Throwable th2) {
                th = th2;
                envelopeFileObserverIntegration.f48146b.j(SentryLevel.DEBUG, "Failed to start EnvelopeFileObserverIntegration on executor thread.", th);
            }
        } catch (Throwable th3) {
            th = th3;
            envelopeFileObserverIntegration = this;
        }
    }
}
