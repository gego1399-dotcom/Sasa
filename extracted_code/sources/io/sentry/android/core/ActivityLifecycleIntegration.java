package io.sentry.android.core;

import O4.C0650q;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.core.app.FrameMetricsAggregator;
import i1.C3642E;
import i3.RunnableC3658B;
import io.sentry.B1;
import io.sentry.BaggageHeader;
import io.sentry.C3842b;
import io.sentry.C3878p0;
import io.sentry.FullyDisplayedReporter;
import io.sentry.IScopes;
import io.sentry.ISpan;
import io.sentry.ITransaction;
import io.sentry.Instrumenter;
import io.sentry.Integration;
import io.sentry.N0;
import io.sentry.PropagationContext;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.TracesSamplingDecision;
import io.sentry.TransactionContext;
import io.sentry.TransactionOptions;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.l1;
import io.sentry.p1;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.LazyEvaluator;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class ActivityLifecycleIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {

    /* renamed from: v, reason: collision with root package name */
    public static final long f48085v = TimeUnit.MINUTES.toNanos(1);

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f48086w = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Application f48087a;

    /* renamed from: b, reason: collision with root package name */
    public final N f48088b;

    /* renamed from: c, reason: collision with root package name */
    public IScopes f48089c;

    /* renamed from: d, reason: collision with root package name */
    public SentryAndroidOptions f48090d;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f48093g;

    /* renamed from: j, reason: collision with root package name */
    public ISpan f48096j;

    /* renamed from: k, reason: collision with root package name */
    public ITransaction f48097k;

    /* renamed from: r, reason: collision with root package name */
    public final Ud.c f48102r;

    /* renamed from: e, reason: collision with root package name */
    public boolean f48091e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f48092f = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f48094h = false;

    /* renamed from: i, reason: collision with root package name */
    public FullyDisplayedReporter f48095i = null;

    /* renamed from: l, reason: collision with root package name */
    public final WeakHashMap f48098l = new WeakHashMap();
    public final WeakHashMap m = new WeakHashMap();
    public final WeakHashMap n = new WeakHashMap();

    /* renamed from: o, reason: collision with root package name */
    public N0 f48099o = new p1(0, 0);

    /* renamed from: p, reason: collision with root package name */
    public Future f48100p = null;

    /* renamed from: q, reason: collision with root package name */
    public final WeakHashMap f48101q = new WeakHashMap();

    /* renamed from: s, reason: collision with root package name */
    public final AutoClosableReentrantLock f48103s = new AutoClosableReentrantLock();

    /* renamed from: t, reason: collision with root package name */
    public boolean f48104t = false;
    public final AutoClosableReentrantLock u = new AutoClosableReentrantLock();

    public ActivityLifecycleIntegration(Application application, N n, Ud.c cVar) {
        this.f48087a = application;
        this.f48088b = n;
        this.f48102r = cVar;
        if (Build.VERSION.SDK_INT >= 29) {
            this.f48093g = true;
        }
    }

    public static void c(ISpan iSpan, ISpan iSpan2) {
        if (iSpan == null || iSpan.c()) {
            return;
        }
        String description = iSpan.getDescription();
        if (description == null || !description.endsWith(" - Deadline Exceeded")) {
            description = iSpan.getDescription() + " - Deadline Exceeded";
        }
        iSpan.f(description);
        N0 s6 = iSpan2 != null ? iSpan2.s() : null;
        if (s6 == null) {
            s6 = iSpan.u();
        }
        d(iSpan, s6, B1.DEADLINE_EXCEEDED);
    }

    public static void d(ISpan iSpan, N0 n02, B1 b12) {
        if (iSpan == null || iSpan.c()) {
            return;
        }
        if (b12 == null) {
            b12 = iSpan.getStatus() != null ? iSpan.getStatus() : B1.OK;
        }
        iSpan.t(b12, n02);
    }

    public final ITransaction a(l1 l1Var, TracesSamplingDecision tracesSamplingDecision, boolean z5) {
        io.sentry.android.core.performance.h c2 = io.sentry.android.core.performance.h.c();
        TransactionOptions transactionOptions = new TransactionOptions();
        transactionOptions.a0();
        transactionOptions.F(l1Var);
        transactionOptions.E("auto.app.start");
        transactionOptions.Z(tracesSamplingDecision != null);
        if (z5) {
            transactionOptions.e0();
            long deadlineTimeout = this.f48090d.getDeadlineTimeout();
            transactionOptions.b0(deadlineTimeout <= 0 ? null : Long.valueOf(deadlineTimeout));
            transactionOptions.d0(new C3642E(3));
        }
        ITransaction startTransaction = this.f48089c.startTransaction(new TransactionContext("App Start", io.sentry.protocol.y.COMPONENT, "app.start", tracesSamplingDecision), transactionOptions);
        String a2 = c2.a();
        if (a2 != null) {
            startTransaction.k("app.vitals.start.reason", a2);
        }
        c2.f48618s = startTransaction.r().f49704a;
        c2.f48619t = startTransaction.a().getValue();
        BaggageHeader m = startTransaction.m();
        c2.u = m != null ? m.b() : null;
        return startTransaction;
    }

    public final void b(N0 n02) {
        if (n02 == null) {
            TimeSpan b7 = io.sentry.android.core.performance.h.c().b(this.f48090d);
            n02 = b7.f() ? new l1(b7.b() * 1000000) : null;
        }
        if (!this.f48091e || n02 == null) {
            return;
        }
        d(this.f48096j, n02, null);
        ITransaction iTransaction = this.f48097k;
        if (iTransaction != null && !iTransaction.c()) {
            this.f48097k.t(B1.OK, n02);
        }
        io.sentry.android.core.performance.h.c().f48622x.i(n02);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f48087a.unregisterActivityLifecycleCallbacks(this);
        io.sentry.android.core.performance.h c2 = io.sentry.android.core.performance.h.c();
        c2.f48617r = null;
        vd.l lVar = c2.f48622x;
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) lVar.f56807b;
        autoClosableReentrantLock.a();
        try {
            lVar.f56809d = null;
            autoClosableReentrantLock.close();
            SentryAndroidOptions sentryAndroidOptions = this.f48090d;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "ActivityLifecycleIntegration removed.", new Object[0]);
            }
            Ud.c cVar = this.f48102r;
            AutoClosableReentrantLock autoClosableReentrantLock2 = (AutoClosableReentrantLock) cVar.f16228g;
            autoClosableReentrantLock2.a();
            try {
                if (cVar.p()) {
                    cVar.t(new Ye.p(21, cVar), "FrameMetricsAggregator.stop");
                    ((FrameMetricsAggregator) ((LazyEvaluator) cVar.f16223b).a()).b();
                }
                ((ConcurrentHashMap) cVar.f16225d).clear();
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

    public final void e(ITransaction iTransaction, ISpan iSpan, ISpan iSpan2) {
        if (iTransaction == null || iTransaction.c()) {
            return;
        }
        B1 b12 = B1.DEADLINE_EXCEEDED;
        if (iSpan != null && !iSpan.c()) {
            iSpan.l(b12);
        }
        c(iSpan2, iSpan);
        Future future = this.f48100p;
        if (future != null) {
            future.cancel(false);
            this.f48100p = null;
        }
        B1 status = iTransaction.getStatus();
        if (status == null) {
            status = B1.OK;
        }
        iTransaction.l(status);
        IScopes iScopes = this.f48089c;
        if (iScopes != null) {
            iScopes.configureScope(new Va.j(this, iTransaction));
        }
    }

    public final void f(ISpan iSpan, ISpan iSpan2) {
        io.sentry.android.core.performance.h c2 = io.sentry.android.core.performance.h.c();
        TimeSpan timeSpan = c2.f48605d;
        TimeSpan timeSpan2 = c2.f48606e;
        SentryAndroidOptions sentryAndroidOptions = this.f48090d;
        N0 a2 = sentryAndroidOptions != null ? sentryAndroidOptions.getDateProvider().a() : null;
        if (timeSpan.e() && timeSpan.d()) {
            l1 c4 = timeSpan.c();
            if (a2 == null || c4 == null) {
                timeSpan.f48587d = SystemClock.uptimeMillis();
            } else {
                timeSpan.f48587d = timeSpan.f48586c + TimeUnit.NANOSECONDS.toMillis(a2.b(c4));
            }
        }
        if (timeSpan2.e() && timeSpan2.d()) {
            l1 c10 = timeSpan2.c();
            if (a2 == null || c10 == null) {
                timeSpan2.f48587d = SystemClock.uptimeMillis();
            } else {
                timeSpan2.f48587d = timeSpan2.f48586c + TimeUnit.NANOSECONDS.toMillis(a2.b(c10));
            }
        }
        b(a2);
        AutoClosableReentrantLock autoClosableReentrantLock = this.u;
        autoClosableReentrantLock.a();
        try {
            if (this.f48090d == null || iSpan2 == null || a2 == null) {
                if (iSpan2 != null && !iSpan2.c()) {
                    iSpan2.finish();
                }
                if (this.f48104t && iSpan != null && !iSpan.c()) {
                    iSpan.finish();
                }
            } else {
                long millis = TimeUnit.NANOSECONDS.toMillis(a2.b(iSpan2.u()));
                Long valueOf = Long.valueOf(millis);
                io.sentry.T t9 = io.sentry.T.MILLISECOND;
                iSpan2.q("time_to_initial_display", valueOf, t9);
                if (iSpan != null && this.f48104t) {
                    this.f48104t = false;
                    iSpan2.q("time_to_full_display", Long.valueOf(millis), t9);
                    iSpan.q("time_to_full_display", Long.valueOf(millis), t9);
                    d(iSpan, a2, null);
                }
                d(iSpan2, a2, null);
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

    public final void g(Activity activity) {
        WeakHashMap weakHashMap;
        WeakHashMap weakHashMap2;
        Boolean bool;
        l1 l1Var;
        N0 n02;
        TracesSamplingDecision tracesSamplingDecision;
        WeakHashMap weakHashMap3;
        boolean z5;
        boolean z6;
        boolean z10;
        boolean z11;
        l1 l1Var2;
        String str;
        String str2;
        N0 n03;
        SentryAndroidOptions sentryAndroidOptions;
        TracesSamplingDecision tracesSamplingDecision2;
        TransactionContext transactionContext;
        A6.c cVar;
        ITransaction iTransaction;
        ITransaction iTransaction2;
        WeakReference weakReference = new WeakReference(activity);
        if (this.f48089c != null) {
            WeakHashMap weakHashMap4 = this.f48101q;
            if (weakHashMap4.containsKey(activity)) {
                return;
            }
            if (!this.f48091e) {
                weakHashMap4.put(activity, C3878p0.f49215a);
                if (this.f48090d.isEnableAutoTraceIdGeneration()) {
                    this.f48089c.configureScope(new C3642E(7));
                    return;
                }
                return;
            }
            Iterator it = weakHashMap4.entrySet().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                weakHashMap = this.m;
                weakHashMap2 = this.f48098l;
                if (!hasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                e((ITransaction) entry.getValue(), (ISpan) weakHashMap2.get(entry.getKey()), (ISpan) weakHashMap.get(entry.getKey()));
            }
            String simpleName = activity.getClass().getSimpleName();
            TimeSpan b7 = io.sentry.android.core.performance.h.c().b(this.f48090d);
            if (M.h() && b7.e()) {
                l1 c2 = b7.c();
                bool = Boolean.valueOf(io.sentry.android.core.performance.h.c().f48602a == io.sentry.android.core.performance.g.COLD);
                l1Var = c2;
            } else {
                bool = null;
                l1Var = null;
            }
            TransactionOptions transactionOptions = new TransactionOptions();
            long deadlineTimeout = this.f48090d.getDeadlineTimeout();
            transactionOptions.b0(deadlineTimeout <= 0 ? null : Long.valueOf(deadlineTimeout));
            if (this.f48090d.isEnableActivityLifecycleTracingAutoFinish()) {
                transactionOptions.c0(this.f48090d.getIdleTimeout());
                transactionOptions.G();
            }
            transactionOptions.e0();
            transactionOptions.d0(new C0650q(this, weakReference, simpleName));
            if (this.f48094h || l1Var == null || bool == null) {
                n02 = this.f48099o;
                tracesSamplingDecision = null;
            } else {
                TracesSamplingDecision tracesSamplingDecision3 = io.sentry.android.core.performance.h.c().f48612k;
                io.sentry.android.core.performance.h.c().f48612k = null;
                tracesSamplingDecision = tracesSamplingDecision3;
                n02 = l1Var;
            }
            transactionOptions.F(n02);
            transactionOptions.Z(tracesSamplingDecision != null);
            transactionOptions.E("auto.ui.activity");
            boolean k10 = io.sentry.android.core.performance.h.c().f48622x.k();
            boolean z12 = (k10 || io.sentry.android.core.performance.h.c().f48618s == null) ? false : true;
            boolean z13 = (this.f48094h || l1Var == null || bool == null) ? false : true;
            boolean z14 = z13 && this.f48090d.isEnableStandaloneAppStartTracing() && !z12 && !k10;
            Boolean bool2 = bool;
            if (z14) {
                z5 = z12;
                TransactionOptions transactionOptions2 = new TransactionOptions();
                transactionOptions2.a0();
                transactionOptions2.F(l1Var);
                z6 = z13;
                transactionOptions2.Z(tracesSamplingDecision != null);
                transactionOptions2.E("auto.app.start");
                z10 = z14;
                z11 = k10;
                l1Var2 = l1Var;
                weakHashMap3 = weakHashMap4;
                ITransaction startTransaction = this.f48089c.startTransaction(new TransactionContext("App Start", io.sentry.protocol.y.COMPONENT, "app.start", tracesSamplingDecision), transactionOptions2);
                this.f48097k = startTransaction;
                startTransaction.k("app.vitals.start.screen", simpleName);
                String a2 = io.sentry.android.core.performance.h.c().a();
                if (a2 != null) {
                    this.f48097k.k("app.vitals.start.reason", a2);
                }
            } else {
                weakHashMap3 = weakHashMap4;
                z5 = z12;
                z6 = z13;
                z10 = z14;
                z11 = k10;
                l1Var2 = l1Var;
            }
            if (z10) {
                str = this.f48097k.a().getValue();
                BaggageHeader m = this.f48097k.m();
                if (m != null) {
                    str2 = m.b();
                }
                str2 = null;
            } else if (z11 || (z5 && ((n03 = io.sentry.android.core.performance.h.c().f48620v) == null || n02.b(n03) <= f48085v))) {
                str = io.sentry.android.core.performance.h.c().f48619t;
                str2 = io.sentry.android.core.performance.h.c().u;
            } else {
                str = null;
                str2 = null;
            }
            if (z11 && z6) {
                vd.l lVar = io.sentry.android.core.performance.h.c().f48622x;
                AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) lVar.f56807b;
                autoClosableReentrantLock.a();
                try {
                    ITransaction iTransaction3 = (ITransaction) lVar.f56811f;
                    if (iTransaction3 != null && !iTransaction3.c()) {
                        ((ITransaction) lVar.f56811f).k("app.vitals.start.screen", simpleName);
                    }
                    autoClosableReentrantLock.close();
                } finally {
                }
            }
            if (str == null || (sentryAndroidOptions = this.f48090d) == null || !sentryAndroidOptions.isTracingEnabled()) {
                transactionContext = null;
            } else {
                PropagationContext a10 = PropagationContext.a(this.f48090d.getLogger(), str, str2 == null ? null : Collections.singletonList(str2), this.f48090d);
                Boolean bool3 = a10.f47912d;
                C3842b c3842b = a10.f47913e;
                if (bool3 == null) {
                    tracesSamplingDecision2 = null;
                } else {
                    Double d7 = c3842b.f48991c;
                    Double d8 = c3842b.f48992d;
                    tracesSamplingDecision2 = new TracesSamplingDecision(bool3, d7, Double.valueOf(d8 == null ? 0.0d : d8.doubleValue()));
                }
                transactionContext = new TransactionContext(a10.f47909a, a10.f47910b, null, tracesSamplingDecision2, c3842b);
                transactionContext.c(simpleName);
                transactionContext.d(io.sentry.protocol.y.COMPONENT);
                transactionContext.f49708e = "ui.load";
            }
            ITransaction startTransaction2 = transactionContext != null ? this.f48089c.startTransaction(transactionContext, transactionOptions) : this.f48089c.startTransaction(new TransactionContext(simpleName, io.sentry.protocol.y.COMPONENT, "ui.load", tracesSamplingDecision), transactionOptions);
            if (z5 || z11) {
                io.sentry.android.core.performance.h.c().f48618s = null;
                io.sentry.android.core.performance.h.c().f48619t = null;
                io.sentry.android.core.performance.h.c().u = null;
            }
            A6.c cVar2 = new A6.c(6);
            cVar2.E("auto.ui.activity");
            if (!z6 || z10 || this.f48090d.isEnableStandaloneAppStartTracing()) {
                cVar = cVar2;
                iTransaction = startTransaction2;
            } else {
                iTransaction = startTransaction2;
                cVar = cVar2;
                this.f48096j = startTransaction2.h(bool2.booleanValue() ? "app.start.cold" : "app.start.warm", bool2.booleanValue() ? "Cold Start" : "Warm Start", l1Var2, Instrumenter.SENTRY, cVar2);
                b(null);
            }
            String concat = simpleName.concat(" initial display");
            Instrumenter instrumenter = Instrumenter.SENTRY;
            N0 n04 = n02;
            ISpan h6 = iTransaction.h("ui.load.initial_display", concat, n04, instrumenter, cVar);
            weakHashMap2.put(activity, h6);
            if (!this.f48092f || this.f48095i == null || this.f48090d == null) {
                iTransaction2 = iTransaction;
            } else {
                ISpan h10 = iTransaction.h("ui.load.full_display", simpleName.concat(" full display"), n04, instrumenter, cVar);
                iTransaction2 = iTransaction;
                try {
                    weakHashMap.put(activity, h10);
                    this.f48100p = this.f48090d.getExecutorService().schedule(new RunnableC3658B(this, h10, h6), 25000L);
                } catch (RejectedExecutionException e10) {
                    this.f48090d.getLogger().j(SentryLevel.ERROR, "Failed to call the executor. Time to full display span will not be finished automatically. Did you call Sentry.close()?", e10);
                }
            }
            this.f48089c.configureScope(new Ag.b(28, this, iTransaction2));
            weakHashMap3.put(activity, iTransaction2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        FullyDisplayedReporter fullyDisplayedReporter;
        SentryAndroidOptions sentryAndroidOptions;
        if (!this.f48093g) {
            onActivityPreCreated(activity, bundle);
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48103s;
        autoClosableReentrantLock.a();
        try {
            if (this.f48089c != null && (sentryAndroidOptions = this.f48090d) != null && sentryAndroidOptions.isEnableScreenTracking()) {
                this.f48089c.configureScope(new bh.l(Ol.l.E(activity), 18));
            }
            g(activity);
            ISpan iSpan = (ISpan) this.f48098l.get(activity);
            ISpan iSpan2 = (ISpan) this.m.get(activity);
            this.f48094h = true;
            if (this.f48091e && iSpan != null && iSpan2 != null && (fullyDisplayedReporter = this.f48095i) != null) {
                fullyDisplayedReporter.f47824a.add(new C3811e(this, iSpan, iSpan2));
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        WeakHashMap weakHashMap = this.m;
        WeakHashMap weakHashMap2 = this.f48098l;
        WeakHashMap weakHashMap3 = this.n;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48103s;
        autoClosableReentrantLock.a();
        try {
            io.sentry.android.core.performance.b bVar = (io.sentry.android.core.performance.b) weakHashMap3.remove(activity);
            if (bVar != null) {
                bVar.a();
            }
            boolean z5 = this.f48091e;
            WeakHashMap weakHashMap4 = this.f48101q;
            if (z5) {
                ISpan iSpan = this.f48096j;
                B1 b12 = B1.CANCELLED;
                if (iSpan != null && !iSpan.c()) {
                    iSpan.l(b12);
                }
                ITransaction iTransaction = this.f48097k;
                if (iTransaction != null && !iTransaction.c()) {
                    this.f48097k.l(b12);
                }
                ISpan iSpan2 = (ISpan) weakHashMap2.get(activity);
                ISpan iSpan3 = (ISpan) weakHashMap.get(activity);
                B1 b13 = B1.DEADLINE_EXCEEDED;
                if (iSpan2 != null && !iSpan2.c()) {
                    iSpan2.l(b13);
                }
                c(iSpan3, iSpan2);
                Future future = this.f48100p;
                if (future != null) {
                    future.cancel(false);
                    this.f48100p = null;
                }
                if (this.f48091e) {
                    e((ITransaction) weakHashMap4.get(activity), null, null);
                }
                this.f48096j = null;
                this.f48097k = null;
                weakHashMap2.remove(activity);
                weakHashMap.remove(activity);
            }
            weakHashMap4.remove(activity);
            if (weakHashMap4.isEmpty() && !activity.isChangingConfigurations()) {
                this.f48094h = false;
                this.f48099o = new p1(0L, 0L);
                weakHashMap3.clear();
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48103s;
        autoClosableReentrantLock.a();
        try {
            if (!this.f48093g) {
                onActivityPrePaused(activity);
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostCreated(Activity activity, Bundle bundle) {
        io.sentry.android.core.performance.b bVar = (io.sentry.android.core.performance.b) this.n.get(activity);
        if (bVar != null) {
            ISpan iSpan = this.f48097k;
            if (iSpan == null && (iSpan = this.f48096j) == null) {
                iSpan = (ISpan) this.f48101q.get(activity);
            }
            bVar.b(iSpan);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostStarted(Activity activity) {
        io.sentry.android.core.performance.b bVar = (io.sentry.android.core.performance.b) this.n.get(activity);
        if (bVar != null) {
            ISpan iSpan = this.f48097k;
            if (iSpan == null && (iSpan = this.f48096j) == null) {
                iSpan = (ISpan) this.f48101q.get(activity);
            }
            bVar.c(iSpan);
            bVar.e();
        }
        b(null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        io.sentry.android.core.performance.b bVar = new io.sentry.android.core.performance.b(activity.getClass().getName());
        this.n.put(activity, bVar);
        if (this.f48094h) {
            return;
        }
        IScopes iScopes = this.f48089c;
        N0 a2 = iScopes != null ? iScopes.getOptions().getDateProvider().a() : AbstractC3820j.a();
        this.f48099o = a2;
        bVar.f(a2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPrePaused(Activity activity) {
        this.f48094h = true;
        IScopes iScopes = this.f48089c;
        this.f48099o = iScopes != null ? iScopes.getOptions().getDateProvider().a() : AbstractC3820j.a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreStarted(Activity activity) {
        io.sentry.android.core.performance.b bVar = (io.sentry.android.core.performance.b) this.n.get(activity);
        if (bVar != null) {
            SentryAndroidOptions sentryAndroidOptions = this.f48090d;
            bVar.g(sentryAndroidOptions != null ? sentryAndroidOptions.getDateProvider().a() : AbstractC3820j.a());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48103s;
        autoClosableReentrantLock.a();
        try {
            if (!this.f48093g) {
                onActivityPostStarted(activity);
            }
            if (this.f48091e) {
                final ISpan iSpan = (ISpan) this.f48098l.get(activity);
                final ISpan iSpan2 = (ISpan) this.m.get(activity);
                if (activity.getWindow() != null) {
                    final int i10 = 0;
                    io.sentry.android.core.internal.util.j.a(activity, new Runnable(this) { // from class: io.sentry.android.core.f

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ ActivityLifecycleIntegration f48356b;

                        {
                            this.f48356b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i11 = i10;
                            ISpan iSpan3 = iSpan;
                            ISpan iSpan4 = iSpan2;
                            ActivityLifecycleIntegration activityLifecycleIntegration = this.f48356b;
                            switch (i11) {
                                case 0:
                                    int i12 = ActivityLifecycleIntegration.f48086w;
                                    activityLifecycleIntegration.f(iSpan4, iSpan3);
                                    break;
                                default:
                                    int i13 = ActivityLifecycleIntegration.f48086w;
                                    activityLifecycleIntegration.f(iSpan4, iSpan3);
                                    break;
                            }
                        }
                    }, this.f48088b);
                } else {
                    final int i11 = 1;
                    new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: io.sentry.android.core.f

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ ActivityLifecycleIntegration f48356b;

                        {
                            this.f48356b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i112 = i11;
                            ISpan iSpan3 = iSpan;
                            ISpan iSpan4 = iSpan2;
                            ActivityLifecycleIntegration activityLifecycleIntegration = this.f48356b;
                            switch (i112) {
                                case 0:
                                    int i12 = ActivityLifecycleIntegration.f48086w;
                                    activityLifecycleIntegration.f(iSpan4, iSpan3);
                                    break;
                                default:
                                    int i13 = ActivityLifecycleIntegration.f48086w;
                                    activityLifecycleIntegration.f(iSpan4, iSpan3);
                                    break;
                            }
                        }
                    });
                }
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48103s;
        autoClosableReentrantLock.a();
        try {
            if (!this.f48093g) {
                onActivityPostCreated(activity, null);
                onActivityPreStarted(activity);
            }
            if (this.f48091e) {
                this.f48102r.g(activity);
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions = sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null;
        io.sentry.util.a.p(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f48090d = sentryAndroidOptions;
        io.sentry.util.a.p(iScopes, "Scopes are required");
        this.f48089c = iScopes;
        SentryAndroidOptions sentryAndroidOptions2 = this.f48090d;
        this.f48091e = sentryAndroidOptions2.isTracingEnabled() && sentryAndroidOptions2.isEnableAutoActivityLifecycleTracing();
        this.f48095i = this.f48090d.getFullyDisplayedReporter();
        this.f48092f = this.f48090d.isEnableTimeToFullDisplayTracing();
        this.f48087a.registerActivityLifecycleCallbacks(this);
        if (this.f48091e && this.f48090d.isEnableStandaloneAppStartTracing()) {
            io.sentry.android.core.performance.h c2 = io.sentry.android.core.performance.h.c();
            c2.f48617r = new C3809d(this);
            if (c2.f48613l && c2.n.get() == 0 && !c2.f48614o.get() && c2.f48615p.compareAndSet(false, true)) {
                Looper.getMainLooper().getQueue().addIdleHandler(new io.sentry.android.core.performance.e(c2));
            }
            vd.l lVar = c2.f48622x;
            C3809d c3809d = new C3809d(this);
            AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) lVar.f56807b;
            autoClosableReentrantLock.a();
            try {
                lVar.f56809d = c3809d;
                autoClosableReentrantLock.close();
                io.sentry.util.a.a("StandaloneAppStart");
            } catch (Throwable th2) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        this.f48090d.getLogger().n(SentryLevel.DEBUG, "ActivityLifecycleIntegration installed.", new Object[0]);
        io.sentry.util.a.a("ActivityLifecycle");
    }
}
