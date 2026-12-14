package io.sentry.android.core;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import i3.RunnableC3659C;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;

/* loaded from: classes.dex */
public final class AppComponentsBreadcrumbsIntegration implements Integration, Closeable, ComponentCallbacks2 {

    /* renamed from: e, reason: collision with root package name */
    public static final Hint f48114e = new Hint();

    /* renamed from: a, reason: collision with root package name */
    public final Context f48115a;

    /* renamed from: b, reason: collision with root package name */
    public IScopes f48116b;

    /* renamed from: c, reason: collision with root package name */
    public SentryAndroidOptions f48117c;

    /* renamed from: d, reason: collision with root package name */
    public final io.sentry.android.core.internal.util.h f48118d = new io.sentry.android.core.internal.util.h(60000, 0);

    public AppComponentsBreadcrumbsIntegration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f48115a = applicationContext != null ? applicationContext : context;
    }

    public final void a(Runnable runnable) {
        SentryAndroidOptions sentryAndroidOptions = this.f48117c;
        if (sentryAndroidOptions != null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(runnable);
            } catch (Throwable th2) {
                this.f48117c.getLogger().h(SentryLevel.ERROR, th2, "Failed to submit app components breadcrumb task", new Object[0]);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.f48115a.unregisterComponentCallbacks(this);
        } catch (Throwable th2) {
            SentryAndroidOptions sentryAndroidOptions = this.f48117c;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().h(SentryLevel.DEBUG, th2, "It was not possible to unregisterComponentCallbacks", new Object[0]);
            }
        }
        SentryAndroidOptions sentryAndroidOptions2 = this.f48117c;
        if (sentryAndroidOptions2 != null) {
            sentryAndroidOptions2.getLogger().n(SentryLevel.DEBUG, "AppComponentsBreadcrumbsIntegration removed.", new Object[0]);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        a(new Od.m(3, System.currentTimeMillis(), this, configuration));
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        if (i10 >= 40 && !this.f48118d.a()) {
            a(new RunnableC3659C(this, System.currentTimeMillis(), i10, 2));
        }
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        io.sentry.util.a.p(iScopes, "Scopes are required");
        this.f48116b = iScopes;
        SentryAndroidOptions sentryAndroidOptions = sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null;
        io.sentry.util.a.p(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f48117c = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.n(sentryLevel, "AppComponentsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f48117c.isEnableAppComponentBreadcrumbs()));
        if (this.f48117c.isEnableAppComponentBreadcrumbs()) {
            try {
                this.f48115a.registerComponentCallbacks(this);
                sentryOptions.getLogger().n(sentryLevel, "AppComponentsBreadcrumbsIntegration installed.", new Object[0]);
                io.sentry.util.a.a("AppComponentsBreadcrumbs");
            } catch (Throwable th2) {
                this.f48117c.setEnableAppComponentBreadcrumbs(false);
                sentryOptions.getLogger().h(SentryLevel.INFO, th2, "ComponentCallbacks2 is not available.", new Object[0]);
            }
        }
    }
}
