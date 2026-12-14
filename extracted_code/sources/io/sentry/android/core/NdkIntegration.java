package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;

/* loaded from: classes.dex */
public final class NdkIntegration implements Integration, Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final Class f48193a;

    /* renamed from: b, reason: collision with root package name */
    public SentryAndroidOptions f48194b;

    public NdkIntegration(Class cls) {
        this.f48193a = cls;
    }

    public static void a(SentryAndroidOptions sentryAndroidOptions) {
        sentryAndroidOptions.setEnableNdk(false);
        sentryAndroidOptions.setEnableScopeSync(false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f48194b;
        if (sentryAndroidOptions == null || !sentryAndroidOptions.isEnableNdk()) {
            return;
        }
        Class cls = this.f48193a;
        try {
            if (cls != null) {
                try {
                    try {
                        cls.getMethod("close", null).invoke(null, null);
                        this.f48194b.getLogger().n(SentryLevel.DEBUG, "NdkIntegration removed.", new Object[0]);
                        a(this.f48194b);
                    } catch (NoSuchMethodException e10) {
                        this.f48194b.getLogger().j(SentryLevel.ERROR, "Failed to invoke the SentryNdk.close method.", e10);
                        a(this.f48194b);
                    }
                } catch (Throwable th2) {
                    this.f48194b.getLogger().j(SentryLevel.ERROR, "Failed to close SentryNdk.", th2);
                    a(this.f48194b);
                }
            }
        } catch (Throwable th3) {
            a(this.f48194b);
            throw th3;
        }
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        Class cls;
        io.sentry.util.a.p(iScopes, "Scopes are required");
        SentryAndroidOptions sentryAndroidOptions = sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null;
        io.sentry.util.a.p(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f48194b = sentryAndroidOptions;
        boolean isEnableNdk = sentryAndroidOptions.isEnableNdk();
        ILogger logger = this.f48194b.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.n(sentryLevel, "NdkIntegration enabled: %s", Boolean.valueOf(isEnableNdk));
        if (!isEnableNdk || (cls = this.f48193a) == null) {
            a(this.f48194b);
            return;
        }
        if (this.f48194b.getCacheDirPath() == null) {
            this.f48194b.getLogger().n(SentryLevel.ERROR, "No cache dir path is defined in options.", new Object[0]);
            a(this.f48194b);
            return;
        }
        try {
            cls.getMethod("init", SentryAndroidOptions.class).invoke(null, this.f48194b);
            this.f48194b.getLogger().n(sentryLevel, "NdkIntegration installed.", new Object[0]);
            io.sentry.util.a.a("Ndk");
        } catch (NoSuchMethodException e10) {
            a(this.f48194b);
            this.f48194b.getLogger().j(SentryLevel.ERROR, "Failed to invoke the SentryNdk.init method.", e10);
        } catch (Throwable th2) {
            a(this.f48194b);
            this.f48194b.getLogger().j(SentryLevel.ERROR, "Failed to initialize SentryNdk.", th2);
        }
    }
}
