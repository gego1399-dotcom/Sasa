package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;

/* loaded from: classes.dex */
public final class ActivityBreadcrumbsIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public final Application f48081a;

    /* renamed from: b, reason: collision with root package name */
    public IScopes f48082b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f48083c;

    /* renamed from: d, reason: collision with root package name */
    public final AutoClosableReentrantLock f48084d = new AutoClosableReentrantLock();

    public ActivityBreadcrumbsIntegration(Application application) {
        this.f48081a = application;
    }

    public final void a(Activity activity, String str) {
        if (this.f48082b == null) {
            return;
        }
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("navigation");
        breadcrumb.setData("state", str);
        breadcrumb.setData("screen", activity.getClass().getSimpleName());
        breadcrumb.setCategory("ui.lifecycle");
        breadcrumb.setLevel(SentryLevel.INFO);
        Hint hint = new Hint();
        hint.set("android:activity", activity);
        this.f48082b.addBreadcrumb(breadcrumb, hint);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f48083c) {
            this.f48081a.unregisterActivityLifecycleCallbacks(this);
            IScopes iScopes = this.f48082b;
            if (iScopes != null) {
                iScopes.getOptions().getLogger().n(SentryLevel.DEBUG, "ActivityBreadcrumbsIntegration removed.", new Object[0]);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48084d;
        autoClosableReentrantLock.a();
        try {
            a(activity, "created");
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48084d;
        autoClosableReentrantLock.a();
        try {
            a(activity, "destroyed");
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48084d;
        autoClosableReentrantLock.a();
        try {
            a(activity, "paused");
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48084d;
        autoClosableReentrantLock.a();
        try {
            a(activity, "resumed");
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48084d;
        autoClosableReentrantLock.a();
        try {
            a(activity, "saveInstanceState");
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48084d;
        autoClosableReentrantLock.a();
        try {
            a(activity, "started");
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48084d;
        autoClosableReentrantLock.a();
        try {
            a(activity, "stopped");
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
        SentryAndroidOptions sentryAndroidOptions = sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null;
        io.sentry.util.a.p(sentryAndroidOptions, "SentryAndroidOptions is required");
        io.sentry.util.a.p(iScopes, "Scopes are required");
        this.f48082b = iScopes;
        this.f48083c = sentryAndroidOptions.isEnableActivityLifecycleBreadcrumbs();
        ILogger logger = sentryOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.n(sentryLevel, "ActivityBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f48083c));
        if (this.f48083c) {
            this.f48081a.registerActivityLifecycleCallbacks(this);
            sentryOptions.getLogger().n(sentryLevel, "ActivityBreadcrumbIntegration installed.", new Object[0]);
            io.sentry.util.a.a("ActivityBreadcrumbs");
        }
    }
}
