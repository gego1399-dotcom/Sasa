package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.os.Bundle;
import androidx.appcompat.widget.C1243n0;
import i3.RunnableC3658B;
import io.sentry.C3846c0;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.InterfaceC3802a1;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class FeedbackShakeIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks, InterfaceC3802a1 {

    /* renamed from: a, reason: collision with root package name */
    public final Application f48156a;

    /* renamed from: c, reason: collision with root package name */
    public SentryAndroidOptions f48158c;

    /* renamed from: e, reason: collision with root package name */
    public volatile WeakReference f48160e;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f48159d = false;

    /* renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArrayList f48161f = new CopyOnWriteArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final C1243n0 f48162g = new C1243n0(27);

    /* renamed from: b, reason: collision with root package name */
    public final v0 f48157b = new v0(C3846c0.f49006a);

    public FeedbackShakeIntegration(Application application) {
        this.f48156a = application;
    }

    public final boolean a(Activity activity) {
        WeakReference weakReference;
        WeakReference weakReference2;
        Iterator it = this.f48161f.iterator();
        while (it.hasNext()) {
            W w6 = (W) it.next();
            weakReference = w6.f48268b;
            if (weakReference.get() != null) {
                weakReference2 = w6.f48267a;
                if (weakReference2.get() == activity) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void b(A0 a02) {
        boolean z5;
        WeakReference weakReference;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f48161f;
        Iterator it = copyOnWriteArrayList.iterator();
        loop0: while (true) {
            z5 = false;
            while (it.hasNext()) {
                W w6 = (W) it.next();
                weakReference = w6.f48268b;
                Dialog dialog = (Dialog) weakReference.get();
                if (dialog == a02) {
                    if (copyOnWriteArrayList.remove(w6) || z5) {
                        z5 = true;
                    }
                } else if (dialog == null) {
                    copyOnWriteArrayList.remove(w6);
                }
            }
        }
        if (z5) {
            WeakReference weakReference2 = this.f48160e;
            Activity activity = weakReference2 == null ? null : (Activity) weakReference2.get();
            if (!this.f48159d || activity == null) {
                return;
            }
            c(activity);
        }
    }

    public final void c(Activity activity) {
        if (this.f48158c == null) {
            return;
        }
        v0 v0Var = this.f48157b;
        v0Var.d();
        if (a(activity)) {
            return;
        }
        v0Var.c(activity, new Va.j(25, this));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            if (this.f48159d) {
                this.f48159d = false;
                this.f48156a.unregisterActivityLifecycleCallbacks(this);
                this.f48157b.a();
                this.f48160e = null;
            }
        }
        this.f48161f.clear();
    }

    @Override // io.sentry.InterfaceC3802a1
    public final boolean isOnShakeEnabled() {
        return this.f48159d;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        WeakReference weakReference = this.f48160e;
        if (activity == (weakReference != null ? (Activity) weakReference.get() : null)) {
            this.f48157b.d();
            this.f48160e = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f48160e = new WeakReference(activity);
        c(activity);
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

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions = sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null;
        io.sentry.util.a.p(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f48158c = sentryAndroidOptions;
        sentryAndroidOptions.getFeedbackOptions().f47959x = this;
        if (sentryAndroidOptions.getFeedbackOptions().f47945g) {
            synchronized (this) {
                SentryAndroidOptions sentryAndroidOptions2 = this.f48158c;
                if (!this.f48159d && sentryAndroidOptions2 != null) {
                    this.f48159d = true;
                    v0 v0Var = this.f48157b;
                    synchronized (v0Var) {
                        v0Var.f48668g = false;
                    }
                    try {
                        sentryAndroidOptions2.getExecutorService().submit(new RunnableC3658B(6, this, sentryAndroidOptions2));
                    } catch (Throwable th2) {
                        sentryAndroidOptions2.getLogger().j(SentryLevel.WARNING, "Failed to submit shake detector initialization.", th2);
                    }
                    io.sentry.util.a.a("FeedbackShake");
                    this.f48156a.registerActivityLifecycleCallbacks(this);
                    sentryAndroidOptions2.getLogger().n(SentryLevel.DEBUG, "FeedbackShakeIntegration installed.", new Object[0]);
                    Activity a2 = N.f48191b.a();
                    if (a2 != null) {
                        this.f48160e = new WeakReference(a2);
                        c(a2);
                    }
                }
            }
        }
    }
}
