package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;

/* loaded from: classes.dex */
public final class AppLifecycleIntegration implements Integration, Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final AutoClosableReentrantLock f48119a = new AutoClosableReentrantLock();

    /* renamed from: b, reason: collision with root package name */
    public volatile Y f48120b;

    /* renamed from: c, reason: collision with root package name */
    public SentryAndroidOptions f48121c;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48119a;
        autoClosableReentrantLock.a();
        try {
            Y y6 = this.f48120b;
            this.f48120b = null;
            autoClosableReentrantLock.close();
            if (y6 != null) {
                G.f48163e.d(y6);
                SentryAndroidOptions sentryAndroidOptions = this.f48121c;
                if (sentryAndroidOptions != null) {
                    sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "AppLifecycleIntegration removed.", new Object[0]);
                }
            }
            G.f48163e.e();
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
        io.sentry.util.a.p(iScopes, "Scopes are required");
        SentryAndroidOptions sentryAndroidOptions = sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null;
        io.sentry.util.a.p(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f48121c = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.n(sentryLevel, "enableSessionTracking enabled: %s", Boolean.valueOf(this.f48121c.isEnableAutoSessionTracking()));
        this.f48121c.getLogger().n(sentryLevel, "enableAppLifecycleBreadcrumbs enabled: %s", Boolean.valueOf(this.f48121c.isEnableAppLifecycleBreadcrumbs()));
        if (!this.f48121c.isEnableAutoSessionTracking() && !this.f48121c.isEnableAppLifecycleBreadcrumbs()) {
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48119a;
        autoClosableReentrantLock.a();
        try {
            if (this.f48120b != null) {
                autoClosableReentrantLock.close();
                return;
            }
            this.f48120b = new Y(iScopes, this.f48121c.getSessionTrackingIntervalMillis(), this.f48121c.isEnableAutoSessionTracking(), this.f48121c.isEnableAppLifecycleBreadcrumbs());
            G.f48163e.a(this.f48120b);
            autoClosableReentrantLock.close();
            sentryOptions.getLogger().n(sentryLevel, "AppLifecycleIntegration installed.", new Object[0]);
            io.sentry.util.a.a("AppLifecycle");
        } finally {
        }
    }
}
