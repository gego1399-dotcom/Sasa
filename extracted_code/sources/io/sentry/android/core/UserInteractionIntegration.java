package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.InterfaceC1349x;
import io.sentry.B1;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class UserInteractionIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public final Application f48255a;

    /* renamed from: b, reason: collision with root package name */
    public IScopes f48256b;

    /* renamed from: e, reason: collision with root package name */
    public final WeakHashMap f48259e = new WeakHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final Object f48260f = new Object();

    /* renamed from: c, reason: collision with root package name */
    public SentryAndroidOptions f48257c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f48258d = io.sentry.util.g.k("androidx.lifecycle.Lifecycle", this.f48257c);

    public UserInteractionIntegration(Application application) {
        this.f48255a = application;
    }

    public final void a(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            SentryAndroidOptions sentryAndroidOptions = this.f48257c;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().n(SentryLevel.INFO, "Window was null in startTracking", new Object[0]);
                return;
            }
            return;
        }
        if (this.f48256b == null || this.f48257c == null) {
            return;
        }
        synchronized (this.f48260f) {
            try {
                WeakReference weakReference = (WeakReference) this.f48259e.get(window);
                if (weakReference == null || weakReference.get() == null) {
                    Window.Callback callback = window.getCallback();
                    if (callback == null) {
                        callback = new io.sentry.android.core.internal.gestures.b();
                    }
                    io.sentry.android.core.internal.gestures.h hVar = new io.sentry.android.core.internal.gestures.h(callback, activity, new io.sentry.android.core.internal.gestures.g(activity, this.f48256b, this.f48257c), this.f48257c);
                    window.setCallback(hVar);
                    synchronized (this.f48260f) {
                        this.f48259e.put(window, new WeakReference(hVar));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(Window window) {
        io.sentry.android.core.internal.gestures.h hVar;
        Window.Callback callback = window.getCallback();
        if (callback instanceof io.sentry.android.core.internal.gestures.h) {
            io.sentry.android.core.internal.gestures.h hVar2 = (io.sentry.android.core.internal.gestures.h) callback;
            hVar2.f48447g = true;
            hVar2.f48443c.d(B1.CANCELLED);
            hVar2.f48444d.a();
            Window.Callback callback2 = hVar2.f48442b;
            if (callback2 instanceof io.sentry.android.core.internal.gestures.b) {
                window.setCallback(null);
            } else {
                window.setCallback(callback2);
            }
            synchronized (this.f48260f) {
                this.f48259e.remove(window);
            }
            return;
        }
        synchronized (this.f48260f) {
            try {
                WeakReference weakReference = (WeakReference) this.f48259e.remove(window);
                hVar = weakReference != null ? (io.sentry.android.core.internal.gestures.h) weakReference.get() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (hVar != null) {
            hVar.f48447g = true;
            hVar.f48443c.d(B1.CANCELLED);
            hVar.f48444d.a();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList;
        this.f48255a.unregisterActivityLifecycleCallbacks(this);
        synchronized (this.f48260f) {
            arrayList = new ArrayList(this.f48259e.keySet());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Window window = (Window) it.next();
            if (window != null) {
                b(window);
            }
        }
        synchronized (this.f48260f) {
            this.f48259e.clear();
        }
        SentryAndroidOptions sentryAndroidOptions = this.f48257c;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "UserInteractionIntegration removed.", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Window window = activity.getWindow();
        if (window != null) {
            b(window);
            return;
        }
        SentryAndroidOptions sentryAndroidOptions = this.f48257c;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().n(SentryLevel.INFO, "Window was null in stopTracking", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions = sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null;
        io.sentry.util.a.p(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f48257c = sentryAndroidOptions;
        io.sentry.util.a.p(iScopes, "Scopes are required");
        this.f48256b = iScopes;
        boolean z5 = this.f48257c.isEnableUserInteractionBreadcrumbs() || this.f48257c.isEnableUserInteractionTracing();
        ILogger logger = this.f48257c.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.n(sentryLevel, "UserInteractionIntegration enabled: %s", Boolean.valueOf(z5));
        if (z5) {
            this.f48255a.registerActivityLifecycleCallbacks(this);
            this.f48257c.getLogger().n(sentryLevel, "UserInteractionIntegration installed.", new Object[0]);
            io.sentry.util.a.a("UserInteraction");
            if (this.f48258d) {
                Activity a2 = N.f48191b.a();
                if ((a2 instanceof InterfaceC1349x) && ((InterfaceC1349x) a2).getLifecycle().b() == EnumC1343q.f21744e) {
                    a(a2);
                }
            }
        }
    }
}
