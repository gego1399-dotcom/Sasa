package io.sentry.android.core.performance;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationStartInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import io.sentry.B1;
import io.sentry.C3846c0;
import io.sentry.N0;
import io.sentry.TracesSamplingDecision;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.C3809d;
import io.sentry.android.core.C3817h;
import io.sentry.android.core.C3832w;
import io.sentry.android.core.M;
import io.sentry.android.core.N;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.util.j;
import io.sentry.l1;
import io.sentry.protocol.SentryId;
import io.sentry.util.AutoClosableReentrantLock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import vd.l;

/* loaded from: classes.dex */
public final class h extends a {

    /* renamed from: z, reason: collision with root package name */
    public static volatile h f48601z;

    /* renamed from: b, reason: collision with root package name */
    public volatile Boolean f48603b;

    /* renamed from: d, reason: collision with root package name */
    public final TimeSpan f48605d;

    /* renamed from: e, reason: collision with root package name */
    public final TimeSpan f48606e;

    /* renamed from: f, reason: collision with root package name */
    public final TimeSpan f48607f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f48608g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f48609h;

    /* renamed from: r, reason: collision with root package name */
    public volatile C3809d f48617r;

    /* renamed from: s, reason: collision with root package name */
    public SentryId f48618s;

    /* renamed from: t, reason: collision with root package name */
    public String f48619t;
    public String u;

    /* renamed from: v, reason: collision with root package name */
    public N0 f48620v;

    /* renamed from: w, reason: collision with root package name */
    public ApplicationStartInfo f48621w;

    /* renamed from: x, reason: collision with root package name */
    public final l f48622x;

    /* renamed from: y, reason: collision with root package name */
    public static long f48600y = SystemClock.uptimeMillis();

    /* renamed from: A, reason: collision with root package name */
    public static final AutoClosableReentrantLock f48599A = new AutoClosableReentrantLock();

    /* renamed from: a, reason: collision with root package name */
    public g f48602a = g.UNKNOWN;

    /* renamed from: c, reason: collision with root package name */
    public volatile long f48604c = -1;

    /* renamed from: i, reason: collision with root package name */
    public C3832w f48610i = null;

    /* renamed from: j, reason: collision with root package name */
    public C3817h f48611j = null;

    /* renamed from: k, reason: collision with root package name */
    public TracesSamplingDecision f48612k = null;

    /* renamed from: l, reason: collision with root package name */
    public boolean f48613l = false;
    public volatile boolean m = true;
    public final AtomicInteger n = new AtomicInteger();

    /* renamed from: o, reason: collision with root package name */
    public final AtomicBoolean f48614o = new AtomicBoolean(false);

    /* renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f48615p = new AtomicBoolean(false);

    /* renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f48616q = new AtomicBoolean(false);

    public h() {
        l lVar = new l();
        lVar.f56807b = new AutoClosableReentrantLock();
        lVar.f56808c = new AutoClosableReentrantLock();
        lVar.f56806a = this;
        this.f48622x = lVar;
        this.f48605d = new TimeSpan();
        this.f48606e = new TimeSpan();
        this.f48607f = new TimeSpan();
        this.f48608g = new HashMap();
        this.f48609h = new ArrayList();
    }

    public static h c() {
        if (f48601z == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = f48599A;
            autoClosableReentrantLock.a();
            try {
                if (f48601z == null) {
                    f48601z = new h();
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
        return f48601z;
    }

    public final String a() {
        ApplicationStartInfo applicationStartInfo = this.f48621w;
        if (applicationStartInfo == null || Build.VERSION.SDK_INT < 35) {
            return null;
        }
        switch (applicationStartInfo.getReason()) {
        }
        return null;
    }

    public final TimeSpan b(SentryAndroidOptions sentryAndroidOptions) {
        if (this.f48602a != g.UNKNOWN && Boolean.TRUE.equals(this.f48603b)) {
            if (sentryAndroidOptions.isEnablePerformanceV2()) {
                TimeSpan timeSpan = this.f48605d;
                if (timeSpan.e() && timeSpan.a() <= TimeUnit.MINUTES.toMillis(1L)) {
                    return timeSpan;
                }
            }
            TimeSpan timeSpan2 = this.f48606e;
            if (timeSpan2.e() && timeSpan2.a() <= TimeUnit.MINUTES.toMillis(1L)) {
                return timeSpan2;
            }
        }
        return new TimeSpan();
    }

    public final void d() {
        if (this.n.get() == 0) {
            if (this.f48617r == null || !M.h()) {
                this.f48603b = Boolean.FALSE;
                if (this.f48602a == g.UNKNOWN) {
                    this.f48602a = g.COLD;
                }
                C3832w c3832w = this.f48610i;
                if (c3832w != null && c3832w.isRunning()) {
                    this.f48610i.close();
                    this.f48610i = null;
                }
                C3817h c3817h = this.f48611j;
                if (c3817h != null && c3817h.g()) {
                    this.f48611j.close(true);
                    this.f48611j = null;
                }
                C3809d c3809d = this.f48617r;
                if (c3809d == null || !this.f48616q.compareAndSet(false, true)) {
                    return;
                }
                TimeSpan timeSpan = this.f48607f;
                if (timeSpan.f()) {
                    h(timeSpan.a() + timeSpan.f48586c);
                } else {
                    ApplicationStartInfo applicationStartInfo = this.f48621w;
                    if (applicationStartInfo != null && Build.VERSION.SDK_INT >= 35) {
                        try {
                            Long l10 = (Long) applicationStartInfo.getStartupTimestamps().get(2);
                            if (l10 != null) {
                                h(TimeUnit.NANOSECONDS.toMillis(l10.longValue()));
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    h(f48600y);
                }
                ActivityLifecycleIntegration activityLifecycleIntegration = c3809d.f48340a;
                if (activityLifecycleIntegration.f48089c == null || activityLifecycleIntegration.f48090d == null || !activityLifecycleIntegration.f48091e) {
                    return;
                }
                h c2 = c();
                c2.f48612k = null;
                TimeSpan timeSpan2 = c2.f48605d;
                if (!timeSpan2.e() || !timeSpan2.f()) {
                    timeSpan2 = c2.f48606e;
                }
                if (timeSpan2.e() && timeSpan2.f()) {
                    l1 c4 = timeSpan2.c();
                    l1 l1Var = timeSpan2.f() ? new l1(timeSpan2.b() * 1000000) : null;
                    if (c4 == null || l1Var == null) {
                        return;
                    }
                    c2.f48620v = l1Var;
                    l lVar = c2.f48622x;
                    if (lVar.k()) {
                        lVar.i(l1Var);
                    } else if (c2.g(true)) {
                        activityLifecycleIntegration.a(c4, null, false).t(B1.OK, l1Var);
                    }
                }
            }
        }
    }

    public final synchronized void e() {
        if (!this.f48614o.getAndSet(true)) {
            h c2 = c();
            TimeSpan timeSpan = c2.f48606e;
            timeSpan.getClass();
            timeSpan.f48587d = SystemClock.uptimeMillis();
            TimeSpan timeSpan2 = c2.f48605d;
            timeSpan2.getClass();
            timeSpan2.f48587d = SystemClock.uptimeMillis();
        }
    }

    public final void f(Application application) {
        ActivityManager activityManager;
        if (this.f48613l) {
            return;
        }
        this.f48613l = true;
        Boolean bool = null;
        this.f48603b = null;
        application.registerActivityLifecycleCallbacks(f48601z);
        if (Build.VERSION.SDK_INT >= 35 && (activityManager = (ActivityManager) application.getSystemService("activity")) != null) {
            try {
                List historicalProcessStartReasons = activityManager.getHistoricalProcessStartReasons(1);
                if (!historicalProcessStartReasons.isEmpty()) {
                    ApplicationStartInfo applicationStartInfo = (ApplicationStartInfo) historicalProcessStartReasons.get(0);
                    this.f48621w = applicationStartInfo;
                    if (applicationStartInfo.getStartupState() == 0) {
                        if (applicationStartInfo.getStartType() == 1) {
                            this.f48602a = g.COLD;
                        } else {
                            this.f48602a = g.WARM;
                        }
                        switch (applicationStartInfo.getReason()) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 9:
                            case 10:
                                bool = Boolean.FALSE;
                                break;
                            case 6:
                            case 7:
                            case 11:
                                bool = Boolean.TRUE;
                                break;
                        }
                        this.f48603b = bool;
                    }
                }
            } catch (RuntimeException e10) {
                Log.w("AppStartMetrics", e10);
            }
        }
        if (this.f48603b == null) {
            this.f48603b = Boolean.valueOf(M.h());
        }
        if ((this.f48602a == g.UNKNOWN || this.f48617r != null) && this.f48615p.compareAndSet(false, true)) {
            Looper.getMainLooper().getQueue().addIdleHandler(new e(this));
        }
    }

    public final boolean g(boolean z5) {
        if (this.m) {
            return z5 || Boolean.TRUE.equals(this.f48603b);
        }
        return false;
    }

    public final void h(long j10) {
        TimeSpan timeSpan = this.f48605d;
        if (timeSpan.e()) {
            if (timeSpan.d()) {
                timeSpan.f48587d = j10;
            }
        } else {
            TimeSpan timeSpan2 = this.f48606e;
            if (timeSpan2.e() && timeSpan2.d()) {
                timeSpan2.f48587d = j10;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        long uptimeMillis = SystemClock.uptimeMillis();
        N.f48191b.c(activity);
        if (this.n.incrementAndGet() == 1 && !this.f48614o.get()) {
            long uptimeMillis2 = SystemClock.uptimeMillis() - this.f48605d.f48586c;
            if ((!Boolean.TRUE.equals(this.f48603b) || uptimeMillis2 > TimeUnit.MINUTES.toMillis(1L)) && !this.f48622x.k()) {
                this.f48602a = g.WARM;
                this.m = true;
                TimeSpan timeSpan = this.f48605d;
                timeSpan.f48584a = null;
                timeSpan.f48586c = 0L;
                timeSpan.f48587d = 0L;
                timeSpan.f48585b = 0L;
                timeSpan.g(uptimeMillis);
                f48600y = uptimeMillis;
                this.f48608g.clear();
                TimeSpan timeSpan2 = this.f48607f;
                timeSpan2.f48584a = null;
                timeSpan2.f48586c = 0L;
                timeSpan2.f48587d = 0L;
                timeSpan2.f48585b = 0L;
            } else if (this.f48602a == g.UNKNOWN) {
                if (bundle != null) {
                    this.f48602a = g.WARM;
                } else if (this.f48604c == -1 || uptimeMillis <= this.f48604c) {
                    this.f48602a = g.COLD;
                } else {
                    this.f48602a = g.WARM;
                }
            }
        }
        this.f48603b = Boolean.TRUE;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        N n = N.f48191b;
        WeakReference weakReference = (WeakReference) n.f48192a;
        if (weakReference == null || weakReference.get() == activity) {
            n.f48192a = null;
        }
        int decrementAndGet = this.n.decrementAndGet();
        if (decrementAndGet < 0) {
            this.n.set(0);
            decrementAndGet = 0;
        }
        if (decrementAndGet != 0 || activity.isChangingConfigurations()) {
            return;
        }
        this.f48602a = g.WARM;
        this.f48603b = Boolean.TRUE;
        this.m = true;
        this.f48614o.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        N n = N.f48191b;
        WeakReference weakReference = (WeakReference) n.f48192a;
        if (weakReference == null || weakReference.get() == activity) {
            n.f48192a = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        N.f48191b.c(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        N.f48191b.c(activity);
        if (this.f48614o.get()) {
            return;
        }
        if (activity.getWindow() != null) {
            final int i10 = 0;
            j.a(activity, new Runnable(this) { // from class: io.sentry.android.core.performance.f

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ h f48598b;

                {
                    this.f48598b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            this.f48598b.e();
                            break;
                        default:
                            this.f48598b.e();
                            break;
                    }
                }
            }, new N(C3846c0.f49006a));
        } else {
            final int i11 = 1;
            new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: io.sentry.android.core.performance.f

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ h f48598b;

                {
                    this.f48598b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i11) {
                        case 0:
                            this.f48598b.e();
                            break;
                        default:
                            this.f48598b.e();
                            break;
                    }
                }
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        N n = N.f48191b;
        WeakReference weakReference = (WeakReference) n.f48192a;
        if (weakReference == null || weakReference.get() == activity) {
            n.f48192a = null;
        }
    }
}
