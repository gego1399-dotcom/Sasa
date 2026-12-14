package io.sentry.android.core.internal.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Choreographer;
import android.view.FrameMetrics;
import android.view.Window;
import androidx.room.I;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.N;
import io.sentry.util.AutoClosableReentrantLock;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class SentryFrameMetricsCollector implements Application.ActivityLifecycleCallbacks {

    /* renamed from: p, reason: collision with root package name */
    public static final long f48484p = TimeUnit.SECONDS.toNanos(1);

    /* renamed from: q, reason: collision with root package name */
    public static final long f48485q = TimeUnit.MILLISECONDS.toNanos(700);

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f48486r = 0;

    /* renamed from: a, reason: collision with root package name */
    public final N f48487a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArraySet f48488b;

    /* renamed from: c, reason: collision with root package name */
    public final ILogger f48489c;

    /* renamed from: d, reason: collision with root package name */
    public volatile Handler f48490d;

    /* renamed from: e, reason: collision with root package name */
    public final AutoClosableReentrantLock f48491e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f48492f;

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f48493g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f48494h;

    /* renamed from: i, reason: collision with root package name */
    public final e f48495i;

    /* renamed from: j, reason: collision with root package name */
    public final o f48496j;

    /* renamed from: k, reason: collision with root package name */
    public volatile Choreographer f48497k;

    /* renamed from: l, reason: collision with root package name */
    public volatile Field f48498l;
    public long m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public final ConcurrentSkipListSet f48499o;

    /* JADX WARN: Type inference failed for: r4v4, types: [io.sentry.android.core.internal.util.o] */
    public SentryFrameMetricsCollector(Context context, ILogger iLogger, final N n) {
        e eVar = new e();
        this.f48488b = new CopyOnWriteArraySet();
        this.f48491e = new AutoClosableReentrantLock();
        this.f48493g = new ConcurrentHashMap();
        this.f48494h = false;
        this.m = 0L;
        this.n = 0L;
        this.f48499o = new ConcurrentSkipListSet();
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        io.sentry.util.a.p(iLogger, "Logger is required");
        this.f48489c = iLogger;
        io.sentry.util.a.p(n, "BuildInfoProvider is required");
        this.f48487a = n;
        this.f48495i = eVar;
        if (context instanceof Application) {
            this.f48494h = true;
            ((Application) context).registerActivityLifecycleCallbacks(this);
            new Handler(Looper.getMainLooper()).post(new n(0, this, iLogger));
            this.f48496j = new Window.OnFrameMetricsAvailableListener() { // from class: io.sentry.android.core.internal.util.o
                @Override // android.view.Window.OnFrameMetricsAvailableListener
                public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i10) {
                    SentryFrameMetricsCollector.a(SentryFrameMetricsCollector.this, n, window, frameMetrics);
                }
            };
        }
    }

    public static void a(SentryFrameMetricsCollector sentryFrameMetricsCollector, N n, Window window, FrameMetrics frameMetrics) {
        ConcurrentSkipListSet concurrentSkipListSet = sentryFrameMetricsCollector.f48499o;
        long nanoTime = System.nanoTime();
        n.getClass();
        float refreshRate = Build.VERSION.SDK_INT >= 30 ? window.getContext().getDisplay().getRefreshRate() : window.getWindowManager().getDefaultDisplay().getRefreshRate();
        float f6 = f48484p;
        long metric = frameMetrics.getMetric(5) + frameMetrics.getMetric(4) + frameMetrics.getMetric(3) + frameMetrics.getMetric(2) + frameMetrics.getMetric(1) + frameMetrics.getMetric(0);
        long max = Math.max(0L, metric - ((long) (f6 / refreshRate)));
        sentryFrameMetricsCollector.f48487a.getClass();
        long metric2 = frameMetrics.getMetric(10);
        if (metric2 < 0) {
            metric2 = nanoTime - metric;
        }
        long max2 = Math.max(metric2, sentryFrameMetricsCollector.n);
        if (max2 == sentryFrameMetricsCollector.m) {
            return;
        }
        sentryFrameMetricsCollector.m = max2;
        long j10 = max2 + metric;
        sentryFrameMetricsCollector.n = j10;
        boolean z5 = metric > ((long) (f6 / (refreshRate - 1.0f)));
        boolean z6 = z5 && metric > f48485q;
        if (max > 0) {
            concurrentSkipListSet.headSet((ConcurrentSkipListSet) new q(j10 - 300000000000L)).clear();
            if (concurrentSkipListSet.size() < 3600) {
                concurrentSkipListSet.add(new q(max2, sentryFrameMetricsCollector.n));
            }
        }
        Iterator it = sentryFrameMetricsCollector.f48493g.values().iterator();
        while (it.hasNext()) {
            long j11 = metric;
            long j12 = max;
            ((r) it.next()).c(max2, sentryFrameMetricsCollector.n, j11, j12, z5, z6, refreshRate);
            max = j12;
            metric = j11;
        }
    }

    public final String b(r rVar) {
        if (!this.f48494h) {
            return null;
        }
        if (this.f48490d == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f48491e;
            autoClosableReentrantLock.a();
            try {
                if (this.f48490d == null) {
                    HandlerThread handlerThread = new HandlerThread("io.sentry.android.core.internal.util.SentryFrameMetricsCollector");
                    handlerThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: io.sentry.android.core.internal.util.p
                        @Override // java.lang.Thread.UncaughtExceptionHandler
                        public final void uncaughtException(Thread thread, Throwable th2) {
                            SentryFrameMetricsCollector.this.f48489c.j(SentryLevel.ERROR, "Error during frames measurements.", th2);
                        }
                    });
                    handlerThread.start();
                    this.f48490d = new Handler(handlerThread.getLooper());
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
        String e12 = I.e1();
        this.f48493g.put(e12, rVar);
        d();
        return e12;
    }

    public final void c(String str) {
        if (this.f48494h) {
            ConcurrentHashMap concurrentHashMap = this.f48493g;
            if (str != null) {
                concurrentHashMap.remove(str);
            }
            WeakReference weakReference = this.f48492f;
            Window window = weakReference != null ? (Window) weakReference.get() : null;
            if (window == null || !concurrentHashMap.isEmpty()) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new m(this, window, 1));
        }
    }

    public final void d() {
        WeakReference weakReference = this.f48492f;
        Window window = weakReference != null ? (Window) weakReference.get() : null;
        if (window == null || !this.f48494h || this.f48493g.isEmpty() || this.f48490d == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new m(this, window, 0));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Window window = activity.getWindow();
        WeakReference weakReference = this.f48492f;
        if (weakReference == null || weakReference.get() != window) {
            this.f48492f = new WeakReference(window);
            d();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        new Handler(Looper.getMainLooper()).post(new m(this, activity.getWindow(), 1));
        WeakReference weakReference = this.f48492f;
        if (weakReference == null || weakReference.get() != activity.getWindow()) {
            return;
        }
        this.f48492f = null;
    }
}
