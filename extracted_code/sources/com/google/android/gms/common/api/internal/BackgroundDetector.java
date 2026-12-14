package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import com.google.android.gms.common.util.ProcessUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class BackgroundDetector implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: e, reason: collision with root package name */
    public static final BackgroundDetector f28766e = new BackgroundDetector();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f28767a = new AtomicBoolean();

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f28768b = new AtomicBoolean();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f28769c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public boolean f28770d = false;

    public interface BackgroundStateChangeListener {
        void onBackgroundStateChanged(boolean z5);
    }

    private BackgroundDetector() {
    }

    public static BackgroundDetector getInstance() {
        return f28766e;
    }

    public static void initialize(Application application) {
        BackgroundDetector backgroundDetector = f28766e;
        synchronized (backgroundDetector) {
            try {
                if (!backgroundDetector.f28770d) {
                    application.registerActivityLifecycleCallbacks(backgroundDetector);
                    application.registerComponentCallbacks(backgroundDetector);
                    backgroundDetector.f28770d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void a(boolean z5) {
        synchronized (f28766e) {
            try {
                Iterator it = this.f28769c.iterator();
                while (it.hasNext()) {
                    ((BackgroundStateChangeListener) it.next()).onBackgroundStateChanged(z5);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void addListener(BackgroundStateChangeListener backgroundStateChangeListener) {
        synchronized (f28766e) {
            this.f28769c.add(backgroundStateChangeListener);
        }
    }

    public boolean isInBackground() {
        return this.f28767a.get();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean compareAndSet = this.f28767a.compareAndSet(true, false);
        this.f28768b.set(true);
        if (compareAndSet) {
            a(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean compareAndSet = this.f28767a.compareAndSet(true, false);
        this.f28768b.set(true);
        if (compareAndSet) {
            a(false);
        }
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

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        if (i10 == 20 && this.f28767a.compareAndSet(false, true)) {
            this.f28768b.set(true);
            a(true);
        }
    }

    public boolean readCurrentStateIfPossible(boolean z5) {
        AtomicBoolean atomicBoolean = this.f28768b;
        if (!atomicBoolean.get()) {
            if (ProcessUtils.a()) {
                return z5;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!atomicBoolean.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f28767a.set(true);
            }
        }
        return isInBackground();
    }
}
