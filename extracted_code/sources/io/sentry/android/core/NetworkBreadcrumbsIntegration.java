package io.sentry.android.core;

import android.content.Context;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;

/* loaded from: classes.dex */
public final class NetworkBreadcrumbsIntegration implements Integration, Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final Context f48195a;

    /* renamed from: b, reason: collision with root package name */
    public final N f48196b;

    /* renamed from: c, reason: collision with root package name */
    public final AutoClosableReentrantLock f48197c = new AutoClosableReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public volatile C3812e0 f48198d;

    public NetworkBreadcrumbsIntegration(Context context, N n) {
        Context applicationContext = context.getApplicationContext();
        this.f48195a = applicationContext != null ? applicationContext : context;
        this.f48196b = n;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48197c;
        autoClosableReentrantLock.a();
        try {
            C3812e0 c3812e0 = this.f48198d;
            this.f48198d = null;
            autoClosableReentrantLock.close();
            if (c3812e0 != null) {
                AutoClosableReentrantLock autoClosableReentrantLock2 = io.sentry.android.core.internal.util.d.n;
                autoClosableReentrantLock2.a();
                try {
                    io.sentry.android.core.internal.util.d.f48506o.remove(c3812e0);
                    autoClosableReentrantLock2.close();
                } catch (Throwable th2) {
                    try {
                        autoClosableReentrantLock2.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        io.sentry.util.a.p(iScopes, "Scopes are required");
        SentryAndroidOptions sentryAndroidOptions = sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null;
        io.sentry.util.a.p(sentryAndroidOptions, "SentryAndroidOptions is required");
        ILogger logger = sentryOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.n(sentryLevel, "NetworkBreadcrumbsIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()));
        if (sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()) {
            this.f48196b.getClass();
            AutoClosableReentrantLock autoClosableReentrantLock = this.f48197c;
            autoClosableReentrantLock.a();
            try {
                this.f48198d = new C3812e0(iScopes, this.f48196b, sentryOptions.getDateProvider());
                if (io.sentry.android.core.internal.util.d.a(this.f48195a, sentryOptions.getLogger(), this.f48196b, this.f48198d)) {
                    sentryOptions.getLogger().n(sentryLevel, "NetworkBreadcrumbsIntegration installed.", new Object[0]);
                    io.sentry.util.a.a("NetworkBreadcrumbs");
                } else {
                    sentryOptions.getLogger().n(sentryLevel, "NetworkBreadcrumbsIntegration not installed.", new Object[0]);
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
    }
}
