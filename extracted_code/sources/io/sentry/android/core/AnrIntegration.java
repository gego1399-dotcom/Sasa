package io.sentry.android.core;

import O4.C0650q;
import android.content.Context;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;

/* loaded from: classes4.dex */
public final class AnrIntegration implements Integration, Closeable {

    /* renamed from: e, reason: collision with root package name */
    public static C3803a f48105e;

    /* renamed from: f, reason: collision with root package name */
    public static final AutoClosableReentrantLock f48106f = new AutoClosableReentrantLock();

    /* renamed from: a, reason: collision with root package name */
    public final Context f48107a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f48108b = false;

    /* renamed from: c, reason: collision with root package name */
    public final AutoClosableReentrantLock f48109c = new AutoClosableReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public SentryOptions f48110d;

    public AnrIntegration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f48107a = applicationContext != null ? applicationContext : context;
    }

    public final void a(IScopes iScopes, SentryAndroidOptions sentryAndroidOptions) {
        AutoClosableReentrantLock autoClosableReentrantLock = f48106f;
        autoClosableReentrantLock.a();
        try {
            if (f48105e == null) {
                ILogger logger = sentryAndroidOptions.getLogger();
                SentryLevel sentryLevel = SentryLevel.DEBUG;
                logger.n(sentryLevel, "ANR timeout in milliseconds: %d", Long.valueOf(sentryAndroidOptions.getAnrTimeoutIntervalMillis()));
                C3803a c3803a = new C3803a(sentryAndroidOptions.getAnrTimeoutIntervalMillis(), sentryAndroidOptions.isAnrReportInDebug(), new C0650q(this, iScopes, sentryAndroidOptions, 6), sentryAndroidOptions.getLogger(), this.f48107a);
                f48105e = c3803a;
                c3803a.start();
                sentryAndroidOptions.getLogger().n(sentryLevel, "AnrIntegration installed.", new Object[0]);
            }
            autoClosableReentrantLock.close();
        } finally {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48109c;
        autoClosableReentrantLock.a();
        try {
            this.f48108b = true;
            autoClosableReentrantLock.close();
            AutoClosableReentrantLock autoClosableReentrantLock2 = f48106f;
            autoClosableReentrantLock2.a();
            try {
                C3803a c3803a = f48105e;
                if (c3803a != null) {
                    c3803a.interrupt();
                    f48105e = null;
                    SentryOptions sentryOptions = this.f48110d;
                    if (sentryOptions != null) {
                        sentryOptions.getLogger().n(SentryLevel.DEBUG, "AnrIntegration removed.", new Object[0]);
                    }
                }
                autoClosableReentrantLock2.close();
            } catch (Throwable th2) {
                try {
                    autoClosableReentrantLock2.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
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
        this.f48110d = sentryOptions;
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) sentryOptions;
        sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isAnrEnabled()));
        if (sentryAndroidOptions.isAnrEnabled()) {
            io.sentry.util.a.a("Anr");
            try {
                sentryAndroidOptions.getExecutorService().submit(new Ch.b(this, iScopes, sentryAndroidOptions, 24));
            } catch (Throwable th2) {
                sentryAndroidOptions.getLogger().j(SentryLevel.DEBUG, "Failed to start AnrIntegration on executor thread.", th2);
            }
        }
    }
}
