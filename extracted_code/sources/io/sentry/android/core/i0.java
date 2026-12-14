package io.sentry.android.core;

import android.os.ProfilingResult;
import android.os.SystemClock;
import io.sentry.C3858g0;
import io.sentry.C3886t0;
import io.sentry.C3890v0;
import io.sentry.CompositePerformanceCollector;
import io.sentry.DataCategory;
import io.sentry.IConnectionStatusProvider;
import io.sentry.IContinuousProfiler;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.N0;
import io.sentry.ProfileLifecycle;
import io.sentry.Sentry;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.TracesSampler;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.p1;
import io.sentry.protocol.SentryId;
import io.sentry.transport.RateLimiter;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* loaded from: classes.dex */
public final class i0 implements IContinuousProfiler, io.sentry.transport.m {

    /* renamed from: a, reason: collision with root package name */
    public final ILogger f48401a;

    /* renamed from: b, reason: collision with root package name */
    public final C3825o f48402b;

    /* renamed from: c, reason: collision with root package name */
    public final C3826p f48403c;

    /* renamed from: e, reason: collision with root package name */
    public final C3818h0 f48405e;

    /* renamed from: g, reason: collision with root package name */
    public IScopes f48407g;

    /* renamed from: h, reason: collision with root package name */
    public CompositePerformanceCollector f48408h;

    /* renamed from: i, reason: collision with root package name */
    public Future f48409i;

    /* renamed from: j, reason: collision with root package name */
    public SentryId f48410j;

    /* renamed from: k, reason: collision with root package name */
    public SentryId f48411k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f48412l;
    public N0 m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f48413o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f48414p;

    /* renamed from: q, reason: collision with root package name */
    public int f48415q;

    /* renamed from: r, reason: collision with root package name */
    public final AutoClosableReentrantLock f48416r;

    /* renamed from: d, reason: collision with root package name */
    public k0 f48404d = null;

    /* renamed from: f, reason: collision with root package name */
    public boolean f48406f = false;

    public i0(ILogger iLogger, SentryFrameMetricsCollector sentryFrameMetricsCollector, C3825o c3825o, C3826p c3826p) {
        SentryId sentryId = SentryId.EMPTY_ID;
        this.f48410j = sentryId;
        this.f48411k = sentryId;
        this.f48412l = new AtomicBoolean(false);
        this.m = new p1();
        this.n = true;
        this.f48413o = false;
        this.f48414p = false;
        this.f48415q = 0;
        this.f48416r = new AutoClosableReentrantLock();
        this.f48401a = iLogger;
        this.f48405e = new C3818h0(sentryFrameMetricsCollector);
        this.f48402b = c3825o;
        this.f48403c = c3826p;
    }

    @Override // io.sentry.IContinuousProfiler
    public final void a(ProfileLifecycle profileLifecycle, TracesSampler tracesSampler) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48416r;
        autoClosableReentrantLock.a();
        try {
            if (this.n) {
                this.f48414p = tracesSampler.b(io.sentry.util.n.a().c());
                this.n = false;
            }
            boolean z5 = this.f48414p;
            ILogger iLogger = this.f48401a;
            if (!z5) {
                iLogger.n(SentryLevel.DEBUG, "Profiler was not started due to sampling decision.", new Object[0]);
                autoClosableReentrantLock.close();
                return;
            }
            int i10 = AbstractC3816g0.f48368a[profileLifecycle.ordinal()];
            if (i10 == 1) {
                this.f48415q = Math.max(0, this.f48415q) + 1;
            } else if (i10 == 2 && e()) {
                iLogger.n(SentryLevel.WARNING, "Unexpected call to startProfiler(MANUAL) while profiler already running. Skipping.", new Object[0]);
                autoClosableReentrantLock.close();
                return;
            }
            if (!e()) {
                iLogger.n(SentryLevel.DEBUG, "Started Profiler.", new Object[0]);
                this.f48413o = false;
                g();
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

    @Override // io.sentry.IContinuousProfiler
    public final void b() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48416r;
        autoClosableReentrantLock.a();
        try {
            this.n = true;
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

    @Override // io.sentry.IContinuousProfiler
    public final void c(ProfileLifecycle profileLifecycle) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48416r;
        autoClosableReentrantLock.a();
        try {
            int i10 = AbstractC3816g0.f48368a[profileLifecycle.ordinal()];
            if (i10 == 1) {
                int i11 = this.f48415q - 1;
                this.f48415q = i11;
                int max = Math.max(0, i11);
                this.f48415q = max;
                if (max > 0) {
                    autoClosableReentrantLock.close();
                    return;
                }
                this.f48413o = true;
            } else if (i10 == 2) {
                this.f48413o = true;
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

    @Override // io.sentry.IContinuousProfiler
    public final void close(boolean z5) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48416r;
        autoClosableReentrantLock.a();
        try {
            this.f48415q = 0;
            this.f48413o = true;
            if (z5) {
                h(false);
                this.f48412l.set(true);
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

    @Override // io.sentry.IContinuousProfiler
    public final SentryId d() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48416r;
        autoClosableReentrantLock.a();
        try {
            SentryId sentryId = this.f48410j;
            autoClosableReentrantLock.close();
            return sentryId;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final boolean e() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48416r;
        autoClosableReentrantLock.a();
        try {
            boolean z5 = this.f48406f;
            autoClosableReentrantLock.close();
            return z5;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final IScopes f() {
        IScopes iScopes = this.f48407g;
        if (iScopes != null && iScopes != C3858g0.f49116b) {
            return iScopes;
        }
        IScopes currentScopes = Sentry.getCurrentScopes();
        if (currentScopes == C3858g0.f49116b) {
            this.f48401a.n(SentryLevel.ERROR, "PerfettoContinuousProfiler: scopes not available. This is unexpected.", new Object[0]);
            return currentScopes;
        }
        this.f48407g = currentScopes;
        this.f48408h = currentScopes.getOptions().getCompositePerformanceCollector();
        RateLimiter rateLimiter = currentScopes.getRateLimiter();
        if (rateLimiter != null) {
            rateLimiter.f49543d.add(this);
        }
        return this.f48407g;
    }

    public final void g() {
        IScopes f6 = f();
        RateLimiter rateLimiter = f6.getRateLimiter();
        ILogger iLogger = this.f48401a;
        if (rateLimiter != null && (rateLimiter.b(DataCategory.All) || rateLimiter.b(DataCategory.ProfileChunkUi))) {
            iLogger.n(SentryLevel.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
            h(false);
            return;
        }
        if (f6.getOptions().getConnectionStatusProvider().v0() == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
            iLogger.n(SentryLevel.WARNING, "Device is offline. Stopping profiler.", new Object[0]);
            h(false);
            return;
        }
        this.m = f6.getOptions().getDateProvider().a();
        k0 k0Var = (k0) this.f48403c.get();
        this.f48404d = k0Var;
        if (!k0Var.c()) {
            iLogger.n(SentryLevel.ERROR, "Failed to start Perfetto profiling. PerfettoProfiler.start() returned false.", new Object[0]);
            return;
        }
        this.f48406f = true;
        SentryId sentryId = this.f48410j;
        SentryId sentryId2 = SentryId.EMPTY_ID;
        if (sentryId.equals(sentryId2)) {
            this.f48410j = new SentryId();
        }
        if (this.f48411k.equals(sentryId2)) {
            this.f48411k = new SentryId();
        }
        CompositePerformanceCollector compositePerformanceCollector = this.f48408h;
        String sentryId3 = this.f48411k.toString();
        C3818h0 c3818h0 = this.f48405e;
        c3818h0.f48391c = compositePerformanceCollector;
        c3818h0.f48392d = sentryId3;
        c3818h0.f48396h = SystemClock.elapsedRealtimeNanos();
        c3818h0.f48393e.clear();
        c3818h0.f48394f.clear();
        c3818h0.f48395g.clear();
        c3818h0.f48390b = c3818h0.f48389a.b(new r(1, c3818h0));
        if (compositePerformanceCollector != null) {
            compositePerformanceCollector.f(sentryId3);
        }
        try {
            this.f48409i = this.f48402b.f48578b.getExecutorService().schedule(new Ye.p(27, this), 60000L);
        } catch (RejectedExecutionException e10) {
            iLogger.j(SentryLevel.ERROR, "Failed to schedule profiling chunk finish. Did you call Sentry.close()?", e10);
            this.f48413o = true;
        }
    }

    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [io.sentry.CompositePerformanceCollector, io.sentry.android.core.k0, java.lang.String] */
    public final void h(boolean z5) {
        IScopes iScopes;
        SentryOptions sentryOptions;
        ?? r22;
        String str;
        IScopes iScopes2;
        SentryOptions sentryOptions2;
        long j10;
        k0 k0Var = this.f48404d;
        Future future = this.f48409i;
        if (future != null) {
            future.cancel(false);
        }
        if (k0Var == null || !this.f48406f) {
            SentryId sentryId = SentryId.EMPTY_ID;
            this.f48410j = sentryId;
            this.f48411k = sentryId;
            return;
        }
        IScopes f6 = f();
        SentryOptions options = f6.getOptions();
        C3818h0 c3818h0 = this.f48405e;
        c3818h0.getClass();
        final HashMap hashMap = new HashMap();
        c3818h0.f48389a.c(c3818h0.f48390b);
        c3818h0.f48390b = null;
        ConcurrentLinkedDeque concurrentLinkedDeque = c3818h0.f48395g;
        ConcurrentLinkedDeque concurrentLinkedDeque2 = c3818h0.f48394f;
        ConcurrentLinkedDeque concurrentLinkedDeque3 = c3818h0.f48393e;
        if (!concurrentLinkedDeque3.isEmpty()) {
            hashMap.put("slow_frame_renders", new io.sentry.profilemeasurements.a("nanosecond", new ArrayList(concurrentLinkedDeque3)));
        }
        if (!concurrentLinkedDeque2.isEmpty()) {
            hashMap.put("frozen_frame_renders", new io.sentry.profilemeasurements.a("nanosecond", new ArrayList(concurrentLinkedDeque2)));
        }
        if (!concurrentLinkedDeque.isEmpty()) {
            hashMap.put("screen_frame_rates", new io.sentry.profilemeasurements.a("hz", new ArrayList(concurrentLinkedDeque)));
        }
        CompositePerformanceCollector compositePerformanceCollector = c3818h0.f48391c;
        if (compositePerformanceCollector == null || (str = c3818h0.f48392d) == null) {
            iScopes = f6;
            sentryOptions = options;
            r22 = 0;
        } else {
            List b7 = compositePerformanceCollector.b(str);
            long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            long j11 = c3818h0.f48396h;
            if (b7 != null) {
                ArrayList arrayList = (ArrayList) b7;
                if (!arrayList.isEmpty()) {
                    ArrayDeque arrayDeque = new ArrayDeque(arrayList.size());
                    ArrayDeque arrayDeque2 = new ArrayDeque(arrayList.size());
                    ArrayDeque arrayDeque3 = new ArrayDeque(arrayList.size());
                    synchronized (b7) {
                        try {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                C3886t0 c3886t0 = (C3886t0) it.next();
                                Iterator it2 = it;
                                long b8 = c3886t0.b();
                                long j12 = (elapsedRealtimeNanos - (nanos - b8)) - j11;
                                if (c3886t0.e()) {
                                    iScopes2 = f6;
                                    sentryOptions2 = options;
                                    j10 = elapsedRealtimeNanos;
                                    arrayDeque.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j12), Double.valueOf(c3886t0.a()), b8));
                                } else {
                                    iScopes2 = f6;
                                    sentryOptions2 = options;
                                    j10 = elapsedRealtimeNanos;
                                }
                                if (c3886t0.f()) {
                                    arrayDeque2.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j12), Long.valueOf(c3886t0.c()), b8));
                                }
                                if (c3886t0.g()) {
                                    arrayDeque3.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j12), Long.valueOf(c3886t0.d()), b8));
                                }
                                it = it2;
                                f6 = iScopes2;
                                options = sentryOptions2;
                                elapsedRealtimeNanos = j10;
                            }
                            iScopes = f6;
                            sentryOptions = options;
                        } finally {
                        }
                    }
                    if (!arrayDeque.isEmpty()) {
                        hashMap.put("cpu_usage", new io.sentry.profilemeasurements.a("percent", arrayDeque));
                    }
                    if (!arrayDeque2.isEmpty()) {
                        hashMap.put("memory_footprint", new io.sentry.profilemeasurements.a("byte", arrayDeque2));
                    }
                    if (!arrayDeque3.isEmpty()) {
                        hashMap.put("memory_native_footprint", new io.sentry.profilemeasurements.a("byte", arrayDeque3));
                    }
                    r22 = 0;
                }
            }
            iScopes = f6;
            sentryOptions = options;
            r22 = 0;
        }
        c3818h0.f48391c = r22;
        c3818h0.f48392d = r22;
        final SentryId sentryId2 = this.f48410j;
        final SentryId sentryId3 = this.f48411k;
        final N0 n02 = this.m;
        this.f48406f = false;
        this.f48404d = r22;
        SentryId sentryId4 = SentryId.EMPTY_ID;
        this.f48411k = sentryId4;
        if (!z5 || this.f48413o) {
            this.f48410j = sentryId4;
        }
        final boolean z6 = z5 && !this.f48413o;
        final IScopes iScopes3 = iScopes;
        final SentryOptions sentryOptions3 = sentryOptions;
        Consumer consumer = new Consumer() { // from class: io.sentry.android.core.f0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                File file = (File) obj;
                i0 i0Var = i0.this;
                ILogger iLogger = i0Var.f48401a;
                if (file == null) {
                    iLogger.n(SentryLevel.ERROR, "An error occurred while collecting a profile chunk, and it won't be sent.", new Object[0]);
                } else {
                    C3890v0 c3890v0 = new C3890v0(sentryId2, sentryId3, hashMap, file, n02);
                    c3890v0.f49637g = "application/x-perfetto-trace";
                    IScopes iScopes4 = iScopes3;
                    SentryOptions sentryOptions4 = sentryOptions3;
                    La.e eVar = new La.e(i0Var, iScopes4, c3890v0, sentryOptions4, 11);
                    try {
                        if (Thread.currentThread().getName().startsWith("SentryExecutorServiceThreadFactory")) {
                            eVar.run();
                        } else {
                            i0Var.f48402b.f48578b.getExecutorService().submit(eVar);
                        }
                    } catch (Throwable th2) {
                        sentryOptions4.getLogger().j(SentryLevel.DEBUG, "Failed to send profile chunk.", th2);
                    }
                }
                if (!z6) {
                    iLogger.n(SentryLevel.DEBUG, "Profile chunk finished.", new Object[0]);
                    return;
                }
                AutoClosableReentrantLock autoClosableReentrantLock = i0Var.f48416r;
                autoClosableReentrantLock.a();
                try {
                    if (!i0Var.f48406f && !i0Var.f48412l.get() && !i0Var.f48413o) {
                        iLogger.n(SentryLevel.DEBUG, "Profile chunk finished. Starting a new one.", new Object[0]);
                        i0Var.g();
                        autoClosableReentrantLock.close();
                    }
                    iLogger.n(SentryLevel.DEBUG, "Profile chunk finished, but profiler was already restarted, closed or stopped. Skipping.", new Object[0]);
                    autoClosableReentrantLock.close();
                } finally {
                }
            }
        };
        if (!k0Var.f48567h) {
            k0Var.f48560a.n(SentryLevel.WARNING, "PerfettoProfiler was never started", new Object[0]);
            consumer.accept(null);
            return;
        }
        k0Var.f48563d.cancel();
        synchronized (k0Var.f48564e) {
            try {
                ProfilingResult profilingResult = k0Var.f48565f;
                if (profilingResult != null) {
                    consumer.accept(k0Var.b(profilingResult));
                    return;
                }
                k0Var.f48566g = consumer;
                try {
                    k0Var.f48561b.schedule(new Ye.p(28, k0Var), 5000L);
                } catch (RejectedExecutionException e10) {
                    k0Var.f48560a.j(SentryLevel.DEBUG, "Failed to schedule profiling result timeout.", e10);
                }
            } finally {
            }
        }
    }

    @Override // io.sentry.transport.m
    public final void onRateLimitChanged(RateLimiter rateLimiter) {
        if (rateLimiter.b(DataCategory.All) || rateLimiter.b(DataCategory.ProfileChunkUi)) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f48416r;
            autoClosableReentrantLock.a();
            try {
                this.f48401a.n(SentryLevel.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
                h(false);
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
    }
}
