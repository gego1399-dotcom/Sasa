package io.sentry.android.replay;

import D4.AbstractC0257e;
import Rd.A0;
import android.graphics.Point;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import dc.RunnableC2930q0;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.util.MainLooperHandler;
import io.sentry.android.replay.util.ReplayExecutorService;
import io.sentry.util.AutoClosableReentrantLock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class E implements Recorder, h {

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f48723a;

    /* renamed from: b, reason: collision with root package name */
    public final ReplayIntegration f48724b;

    /* renamed from: c, reason: collision with root package name */
    public final ReplayIntegration f48725c;

    /* renamed from: d, reason: collision with root package name */
    public final MainLooperHandler f48726d;

    /* renamed from: e, reason: collision with root package name */
    public final ScheduledExecutorService f48727e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f48728f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f48729g;

    /* renamed from: h, reason: collision with root package name */
    public final Point f48730h;

    /* renamed from: i, reason: collision with root package name */
    public final WeakHashMap f48731i;

    /* renamed from: j, reason: collision with root package name */
    public final AutoClosableReentrantLock f48732j;

    /* renamed from: k, reason: collision with root package name */
    public final AutoClosableReentrantLock f48733k;

    /* renamed from: l, reason: collision with root package name */
    public final AutoClosableReentrantLock f48734l;
    public volatile RunnableC2930q0 m;
    public volatile HandlerThread n;

    /* renamed from: o, reason: collision with root package name */
    public volatile Handler f48735o;

    public E(SentryOptions options, ReplayIntegration replayIntegration, ReplayIntegration replayIntegration2, MainLooperHandler mainLooperHandler, ReplayExecutorService replayExecutor) {
        Intrinsics.d(options, "options");
        Intrinsics.d(mainLooperHandler, "mainLooperHandler");
        Intrinsics.d(replayExecutor, "replayExecutor");
        this.f48723a = options;
        this.f48724b = replayIntegration;
        this.f48725c = replayIntegration2;
        this.f48726d = mainLooperHandler;
        this.f48727e = replayExecutor;
        this.f48728f = new AtomicBoolean(false);
        this.f48729g = new ArrayList();
        this.f48730h = new Point();
        this.f48731i = new WeakHashMap();
        this.f48732j = new AutoClosableReentrantLock();
        this.f48733k = new AutoClosableReentrantLock();
        this.f48734l = new AutoClosableReentrantLock();
    }

    @Override // io.sentry.android.replay.h
    public final void a(View root, boolean z5) {
        u uVar;
        u uVar2;
        u uVar3;
        Intrinsics.d(root, "root");
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48732j;
        autoClosableReentrantLock.a();
        try {
            if (!z5) {
                View.OnLayoutChangeListener onLayoutChangeListener = (View.OnLayoutChangeListener) this.f48731i.remove(root);
                if (onLayoutChangeListener != null) {
                    root.removeOnLayoutChangeListener(onLayoutChangeListener);
                }
                RunnableC2930q0 runnableC2930q0 = this.m;
                if (runnableC2930q0 != null && (uVar2 = (u) runnableC2930q0.f42213d) != null) {
                    uVar2.c(root);
                }
                CollectionsKt.k0(this.f48729g, new D(root, 0));
                WeakReference weakReference = (WeakReference) CollectionsKt.W(this.f48729g);
                View view = weakReference != null ? (View) weakReference.get() : null;
                if (view != null && !Intrinsics.areEqual(root, view)) {
                    RunnableC2930q0 runnableC2930q02 = this.m;
                    if (runnableC2930q02 != null && (uVar = (u) runnableC2930q02.f42213d) != null) {
                        uVar.a(view);
                    }
                    b(view);
                    WeakHashMap weakHashMap = this.f48731i;
                    if (!weakHashMap.containsKey(view)) {
                        View.OnLayoutChangeListener onLayoutChangeListener2 = new View.OnLayoutChangeListener() { // from class: io.sentry.android.replay.B
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view2, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                                int i18 = i13 - i11;
                                int i19 = i17 - i15;
                                if (i12 - i10 == i16 - i14 && i18 == i19) {
                                    return;
                                }
                                E e10 = E.this;
                                WeakReference weakReference2 = (WeakReference) CollectionsKt.W(e10.f48729g);
                                if (Intrinsics.areEqual(view2, weakReference2 != null ? (View) weakReference2.get() : null)) {
                                    Intrinsics.checkNotNull(view2);
                                    e10.b(view2);
                                }
                            }
                        };
                        weakHashMap.put(view, onLayoutChangeListener2);
                        view.addOnLayoutChangeListener(onLayoutChangeListener2);
                    }
                }
            } else {
                if (com.bumptech.glide.c.y(root) == null) {
                    this.f48723a.getLogger().n(SentryLevel.WARNING, "Root view does not have a phone window, skipping.", new Object[0]);
                    A0.n(autoClosableReentrantLock, null);
                    return;
                }
                this.f48729g.add(new WeakReference(root));
                RunnableC2930q0 runnableC2930q03 = this.m;
                if (runnableC2930q03 != null && (uVar3 = (u) runnableC2930q03.f42213d) != null) {
                    uVar3.a(root);
                }
                b(root);
                WeakHashMap weakHashMap2 = this.f48731i;
                if (!weakHashMap2.containsKey(root)) {
                    View.OnLayoutChangeListener onLayoutChangeListener3 = new View.OnLayoutChangeListener() { // from class: io.sentry.android.replay.B
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view2, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                            int i18 = i13 - i11;
                            int i19 = i17 - i15;
                            if (i12 - i10 == i16 - i14 && i18 == i19) {
                                return;
                            }
                            E e10 = E.this;
                            WeakReference weakReference2 = (WeakReference) CollectionsKt.W(e10.f48729g);
                            if (Intrinsics.areEqual(view2, weakReference2 != null ? (View) weakReference2.get() : null)) {
                                Intrinsics.checkNotNull(view2);
                                e10.b(view2);
                            }
                        }
                    };
                    weakHashMap2.put(root, onLayoutChangeListener3);
                    root.addOnLayoutChangeListener(onLayoutChangeListener3);
                }
            }
            Unit unit = Unit.INSTANCE;
            A0.n(autoClosableReentrantLock, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                A0.n(autoClosableReentrantLock, th2);
                throw th3;
            }
        }
    }

    public final void b(View root) {
        Intrinsics.d(root, "root");
        if (root.getWidth() <= 0 || root.getHeight() <= 0) {
            C c2 = new C(this, root);
            if (root.getViewTreeObserver() == null || !root.getViewTreeObserver().isAlive()) {
                return;
            }
            try {
                root.getViewTreeObserver().addOnPreDrawListener(c2);
                return;
            } catch (IllegalStateException unused) {
                return;
            }
        }
        int width = root.getWidth();
        Point point = this.f48730h;
        if (width == point.x && root.getHeight() == point.y) {
            return;
        }
        point.set(root.getWidth(), root.getHeight());
        this.f48725c.onWindowSizeChanged(root.getWidth(), root.getHeight());
    }

    public final Handler c() {
        if (this.f48735o == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f48734l;
            autoClosableReentrantLock.a();
            try {
                if (this.f48735o == null) {
                    this.n = new HandlerThread("SentryReplayBackgroundProcessing");
                    HandlerThread handlerThread = this.n;
                    if (handlerThread != null) {
                        handlerThread.start();
                    }
                    HandlerThread handlerThread2 = this.n;
                    Intrinsics.checkNotNull(handlerThread2);
                    this.f48735o = new Handler(handlerThread2.getLooper());
                }
                Unit unit = Unit.INSTANCE;
                A0.n(autoClosableReentrantLock, null);
            } finally {
            }
        }
        Handler handler = this.f48735o;
        Intrinsics.checkNotNull(handler);
        return handler;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        reset();
        MainLooperHandler mainLooperHandler = this.f48726d;
        RunnableC2930q0 runnableC2930q0 = this.m;
        Handler handler = mainLooperHandler.f48936a;
        if (runnableC2930q0 != null) {
            handler.removeCallbacks(runnableC2930q0);
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48734l;
        autoClosableReentrantLock.a();
        try {
            Handler handler2 = this.f48735o;
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
            }
            HandlerThread handlerThread = this.n;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            A0.n(autoClosableReentrantLock, null);
            stop();
        } finally {
        }
    }

    @Override // io.sentry.android.replay.Recorder
    public final void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig) {
        RunnableC2930q0 runnableC2930q0;
        u uVar;
        if (this.f48728f.get()) {
            if (this.m == null) {
                AutoClosableReentrantLock autoClosableReentrantLock = this.f48733k;
                autoClosableReentrantLock.a();
                try {
                    if (this.m == null) {
                        this.m = new RunnableC2930q0(this.f48723a, this.f48726d);
                    }
                    Unit unit = Unit.INSTANCE;
                    A0.n(autoClosableReentrantLock, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        A0.n(autoClosableReentrantLock, th2);
                        throw th3;
                    }
                }
            }
            RunnableC2930q0 runnableC2930q02 = this.m;
            if (runnableC2930q02 != null) {
                runnableC2930q02.f42214e = screenshotRecorderConfig;
            }
            RunnableC2930q0 runnableC2930q03 = this.m;
            if (runnableC2930q03 != null) {
                runnableC2930q03.f42213d = new u(this.f48723a, this.f48724b, screenshotRecorderConfig, this);
            }
            WeakReference weakReference = (WeakReference) CollectionsKt.W(this.f48729g);
            View view = weakReference != null ? (View) weakReference.get() : null;
            if (view != null && (runnableC2930q0 = this.m) != null && (uVar = (u) runnableC2930q0.f42213d) != null) {
                uVar.a(view);
            }
            MainLooperHandler mainLooperHandler = this.f48726d;
            RunnableC2930q0 runnableC2930q04 = this.m;
            Handler handler = mainLooperHandler.f48936a;
            if (runnableC2930q04 != null) {
                handler.removeCallbacks(runnableC2930q04);
            }
            MainLooperHandler mainLooperHandler2 = this.f48726d;
            RunnableC2930q0 runnableC2930q05 = this.m;
            if (runnableC2930q05 == null ? false : mainLooperHandler2.f48936a.postDelayed(runnableC2930q05, 100L)) {
                return;
            }
            this.f48723a.getLogger().n(SentryLevel.WARNING, "Failed to post the capture runnable, main looper is shutting down.", new Object[0]);
        }
    }

    @Override // io.sentry.android.replay.Recorder
    public final void pause() {
        RunnableC2930q0 runnableC2930q0 = this.m;
        if (runnableC2930q0 != null) {
            u uVar = (u) runnableC2930q0.f42213d;
            if (uVar != null) {
                uVar.f48932c.set(false);
                WeakReference weakReference = uVar.f48931b;
                uVar.c(weakReference != null ? (View) weakReference.get() : null);
            }
            ((AtomicBoolean) runnableC2930q0.f42215f).getAndSet(false);
        }
    }

    @Override // io.sentry.android.replay.Recorder
    public final void reset() {
        u uVar;
        this.f48730h.set(0, 0);
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48732j;
        autoClosableReentrantLock.a();
        try {
            Iterator it = this.f48729g.iterator();
            while (it.hasNext()) {
                View view = (View) ((WeakReference) it.next()).get();
                if (view != null) {
                    View.OnLayoutChangeListener onLayoutChangeListener = (View.OnLayoutChangeListener) this.f48731i.remove(view);
                    if (onLayoutChangeListener != null) {
                        view.removeOnLayoutChangeListener(onLayoutChangeListener);
                    }
                    RunnableC2930q0 runnableC2930q0 = this.m;
                    if (runnableC2930q0 != null && (uVar = (u) runnableC2930q0.f42213d) != null) {
                        uVar.c(view);
                    }
                }
            }
            this.f48729g.clear();
            Unit unit = Unit.INSTANCE;
            A0.n(autoClosableReentrantLock, null);
        } finally {
        }
    }

    @Override // io.sentry.android.replay.Recorder
    public final void resume() {
        View view;
        RunnableC2930q0 runnableC2930q0 = this.m;
        if (runnableC2930q0 != null) {
            MainLooperHandler mainLooperHandler = (MainLooperHandler) runnableC2930q0.f42212c;
            SentryOptions sentryOptions = (SentryOptions) runnableC2930q0.f42211b;
            if (sentryOptions.getSessionReplay().isDebug()) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Resuming the capture runnable.", new Object[0]);
            }
            u uVar = (u) runnableC2930q0.f42213d;
            if (uVar != null) {
                WeakReference weakReference = uVar.f48931b;
                if (weakReference != null && (view = (View) weakReference.get()) != null) {
                    AbstractC0257e.b(view, uVar);
                }
                uVar.f48932c.set(true);
            }
            ((AtomicBoolean) runnableC2930q0.f42215f).getAndSet(true);
            mainLooperHandler.f48936a.removeCallbacks(runnableC2930q0);
            if (mainLooperHandler.a(runnableC2930q0)) {
                return;
            }
            sentryOptions.getLogger().n(SentryLevel.WARNING, "Failed to post the capture runnable, main looper is not ready.", new Object[0]);
        }
    }

    @Override // io.sentry.android.replay.Recorder
    public final void start() {
        this.f48728f.getAndSet(true);
    }

    @Override // io.sentry.android.replay.Recorder
    public final void stop() {
        RunnableC2930q0 runnableC2930q0 = this.m;
        if (runnableC2930q0 != null) {
            u uVar = (u) runnableC2930q0.f42213d;
            if (uVar != null) {
                uVar.f48932c.set(false);
                WeakReference weakReference = uVar.f48931b;
                uVar.c(weakReference != null ? (View) weakReference.get() : null);
                WeakReference weakReference2 = uVar.f48931b;
                if (weakReference2 != null) {
                    weakReference2.clear();
                }
                uVar.f48935f.close();
            }
            runnableC2930q0.f42213d = null;
            ((AtomicBoolean) runnableC2930q0.f42215f).getAndSet(false);
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48733k;
        autoClosableReentrantLock.a();
        try {
            this.m = null;
            Unit unit = Unit.INSTANCE;
            A0.n(autoClosableReentrantLock, null);
            this.f48728f.set(false);
        } finally {
        }
    }
}
