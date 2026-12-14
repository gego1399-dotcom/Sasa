package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;
import java.lang.Thread;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class UncaughtExceptionHandlerIntegration implements Integration, Thread.UncaughtExceptionHandler, Closeable {

    /* renamed from: e, reason: collision with root package name */
    public static final AutoClosableReentrantLock f48032e = new AutoClosableReentrantLock();

    /* renamed from: a, reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f48033a;

    /* renamed from: b, reason: collision with root package name */
    public IScopes f48034b;

    /* renamed from: c, reason: collision with root package name */
    public SentryOptions f48035c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f48036d = false;

    public final void a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, HashSet hashSet) {
        if (uncaughtExceptionHandler == null) {
            SentryOptions sentryOptions = this.f48035c;
            if (sentryOptions != null) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Found no UncaughtExceptionHandler to remove.", new Object[0]);
                return;
            }
            return;
        }
        if (!hashSet.add(uncaughtExceptionHandler)) {
            SentryOptions sentryOptions2 = this.f48035c;
            if (sentryOptions2 != null) {
                sentryOptions2.getLogger().n(SentryLevel.WARNING, "Cycle detected in UncaughtExceptionHandler chain while removing handler.", new Object[0]);
                return;
            }
            return;
        }
        if (uncaughtExceptionHandler instanceof UncaughtExceptionHandlerIntegration) {
            UncaughtExceptionHandlerIntegration uncaughtExceptionHandlerIntegration = (UncaughtExceptionHandlerIntegration) uncaughtExceptionHandler;
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = uncaughtExceptionHandlerIntegration.f48033a;
            if (this != uncaughtExceptionHandler2) {
                a(uncaughtExceptionHandler2, hashSet);
                return;
            }
            uncaughtExceptionHandlerIntegration.f48033a = this.f48033a;
            SentryOptions sentryOptions3 = this.f48035c;
            if (sentryOptions3 != null) {
                sentryOptions3.getLogger().n(SentryLevel.DEBUG, "UncaughtExceptionHandlerIntegration removed.", new Object[0]);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AutoClosableReentrantLock autoClosableReentrantLock = f48032e;
        autoClosableReentrantLock.a();
        try {
            if (this == Thread.getDefaultUncaughtExceptionHandler()) {
                Thread.setDefaultUncaughtExceptionHandler(this.f48033a);
                SentryOptions sentryOptions = this.f48035c;
                if (sentryOptions != null) {
                    sentryOptions.getLogger().n(SentryLevel.DEBUG, "UncaughtExceptionHandlerIntegration removed.", new Object[0]);
                }
            } else {
                a(Thread.getDefaultUncaughtExceptionHandler(), new HashSet());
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

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        if (this.f48036d) {
            sentryOptions.getLogger().n(SentryLevel.ERROR, "Attempt to register a UncaughtExceptionHandlerIntegration twice.", new Object[0]);
            return;
        }
        this.f48036d = true;
        io.sentry.util.a.p(iScopes, "Scopes are required");
        this.f48034b = iScopes;
        this.f48035c = sentryOptions;
        ILogger logger = sentryOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.n(sentryLevel, "UncaughtExceptionHandlerIntegration enabled: %s", Boolean.valueOf(this.f48035c.isEnableUncaughtExceptionHandler()));
        if (this.f48035c.isEnableUncaughtExceptionHandler()) {
            AutoClosableReentrantLock autoClosableReentrantLock = f48032e;
            autoClosableReentrantLock.a();
            try {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                if (defaultUncaughtExceptionHandler != null) {
                    this.f48035c.getLogger().n(sentryLevel, "default UncaughtExceptionHandler class='" + defaultUncaughtExceptionHandler.getClass().getName() + "'", new Object[0]);
                    if (defaultUncaughtExceptionHandler instanceof UncaughtExceptionHandlerIntegration) {
                        UncaughtExceptionHandlerIntegration uncaughtExceptionHandlerIntegration = (UncaughtExceptionHandlerIntegration) defaultUncaughtExceptionHandler;
                        if (uncaughtExceptionHandlerIntegration.f48034b == null || iScopes.getGlobalScope() != uncaughtExceptionHandlerIntegration.f48034b.getGlobalScope()) {
                            this.f48033a = defaultUncaughtExceptionHandler;
                        } else {
                            this.f48033a = uncaughtExceptionHandlerIntegration.f48033a;
                        }
                    } else {
                        this.f48033a = defaultUncaughtExceptionHandler;
                    }
                }
                Thread.setDefaultUncaughtExceptionHandler(this);
                autoClosableReentrantLock.close();
                this.f48035c.getLogger().n(sentryLevel, "UncaughtExceptionHandlerIntegration installed.", new Object[0]);
                io.sentry.util.a.a("UncaughtExceptionHandler");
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

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        SentryOptions sentryOptions = this.f48035c;
        if (sentryOptions == null || this.f48034b == null) {
            return;
        }
        sentryOptions.getLogger().n(SentryLevel.INFO, "Uncaught exception received.", new Object[0]);
        try {
            G1 g12 = new G1(this.f48035c.getFlushTimeoutMillis(), this.f48035c.getLogger());
            io.sentry.protocol.k kVar = new io.sentry.protocol.k();
            kVar.f49364d = Boolean.FALSE;
            kVar.f49361a = "UncaughtExceptionHandler";
            SentryEvent sentryEvent = new SentryEvent(new io.sentry.exception.a(kVar, th2, thread));
            sentryEvent.setLevel(SentryLevel.FATAL);
            if (this.f48034b.getTransaction() == null && sentryEvent.getEventId() != null) {
                g12.f(sentryEvent.getEventId());
            }
            Hint e10 = io.sentry.util.a.e(g12);
            boolean equals = this.f48034b.captureEvent(sentryEvent, e10).equals(SentryId.EMPTY_ID);
            io.sentry.hints.e eVar = (io.sentry.hints.e) e10.getAs("sentry:eventDropReason", io.sentry.hints.e.class);
            if ((!equals || io.sentry.hints.e.MULTITHREADED_DEDUPLICATION.equals(eVar)) && !g12.d()) {
                this.f48035c.getLogger().n(SentryLevel.WARNING, "Timed out waiting to flush event to disk before crashing. Event: %s", sentryEvent.getEventId());
            }
        } catch (Throwable th3) {
            this.f48035c.getLogger().j(SentryLevel.ERROR, "Error sending uncaught exception to Sentry.", th3);
        }
        if (this.f48033a != null) {
            this.f48035c.getLogger().n(SentryLevel.INFO, "Invoking inner uncaught exception handler.", new Object[0]);
            this.f48033a.uncaughtException(thread, th2);
        } else if (this.f48035c.isPrintUncaughtStackTrace()) {
            th2.printStackTrace();
        }
    }
}
