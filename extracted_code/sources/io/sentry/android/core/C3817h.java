package io.sentry.android.core;

import io.sentry.C3858g0;
import io.sentry.C3890v0;
import io.sentry.CompositePerformanceCollector;
import io.sentry.DataCategory;
import io.sentry.IConnectionStatusProvider;
import io.sentry.IContinuousProfiler;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.ISentryExecutorService;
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
import java.util.ArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.sentry.android.core.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3817h implements IContinuousProfiler, io.sentry.transport.m {

    /* renamed from: a, reason: collision with root package name */
    public final ILogger f48369a;

    /* renamed from: b, reason: collision with root package name */
    public final String f48370b;

    /* renamed from: c, reason: collision with root package name */
    public final int f48371c;

    /* renamed from: d, reason: collision with root package name */
    public final io.sentry.util.f f48372d;

    /* renamed from: e, reason: collision with root package name */
    public final N f48373e;

    /* renamed from: g, reason: collision with root package name */
    public final SentryFrameMetricsCollector f48375g;

    /* renamed from: j, reason: collision with root package name */
    public IScopes f48378j;

    /* renamed from: k, reason: collision with root package name */
    public Future f48379k;

    /* renamed from: l, reason: collision with root package name */
    public CompositePerformanceCollector f48380l;
    public SentryId n;

    /* renamed from: o, reason: collision with root package name */
    public SentryId f48381o;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f48382p;

    /* renamed from: q, reason: collision with root package name */
    public N0 f48383q;

    /* renamed from: r, reason: collision with root package name */
    public volatile boolean f48384r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f48385s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f48386t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public final AutoClosableReentrantLock f48387v;

    /* renamed from: w, reason: collision with root package name */
    public final AutoClosableReentrantLock f48388w;

    /* renamed from: f, reason: collision with root package name */
    public boolean f48374f = false;

    /* renamed from: h, reason: collision with root package name */
    public C3829t f48376h = null;

    /* renamed from: i, reason: collision with root package name */
    public boolean f48377i = false;
    public final ArrayList m = new ArrayList();

    public C3817h(N n, SentryFrameMetricsCollector sentryFrameMetricsCollector, ILogger iLogger, String str, int i10, io.sentry.util.f fVar) {
        SentryId sentryId = SentryId.EMPTY_ID;
        this.n = sentryId;
        this.f48381o = sentryId;
        this.f48382p = new AtomicBoolean(false);
        this.f48383q = new p1();
        this.f48384r = true;
        this.f48385s = false;
        this.f48386t = false;
        this.u = 0;
        this.f48387v = new AutoClosableReentrantLock();
        this.f48388w = new AutoClosableReentrantLock();
        this.f48369a = iLogger;
        this.f48375g = sentryFrameMetricsCollector;
        this.f48373e = n;
        this.f48370b = str;
        this.f48371c = i10;
        this.f48372d = fVar;
    }

    @Override // io.sentry.IContinuousProfiler
    public final void a(ProfileLifecycle profileLifecycle, TracesSampler tracesSampler) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48387v;
        autoClosableReentrantLock.a();
        try {
            if (this.f48384r) {
                this.f48386t = tracesSampler.b(io.sentry.util.n.a().c());
                this.f48384r = false;
            }
            if (!this.f48386t) {
                this.f48369a.n(SentryLevel.DEBUG, "Profiler was not started due to sampling decision.", new Object[0]);
                autoClosableReentrantLock.close();
                return;
            }
            int i10 = AbstractC3815g.f48367a[profileLifecycle.ordinal()];
            if (i10 == 1) {
                if (this.u < 0) {
                    this.u = 0;
                }
                this.u++;
            } else if (i10 == 2 && this.f48377i) {
                this.f48369a.n(SentryLevel.DEBUG, "Profiler is already running.", new Object[0]);
                autoClosableReentrantLock.close();
                return;
            }
            if (!this.f48377i) {
                this.f48369a.n(SentryLevel.DEBUG, "Started Profiler.", new Object[0]);
                h();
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
        this.f48384r = true;
    }

    @Override // io.sentry.IContinuousProfiler
    public final void c(ProfileLifecycle profileLifecycle) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48387v;
        autoClosableReentrantLock.a();
        try {
            int i10 = AbstractC3815g.f48367a[profileLifecycle.ordinal()];
            if (i10 == 1) {
                int i11 = this.u - 1;
                this.u = i11;
                if (i11 > 0) {
                    autoClosableReentrantLock.close();
                    return;
                } else {
                    if (i11 < 0) {
                        this.u = 0;
                    }
                    this.f48385s = true;
                }
            } else if (i10 == 2) {
                this.f48385s = true;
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
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48387v;
        autoClosableReentrantLock.a();
        try {
            this.u = 0;
            this.f48385s = true;
            if (z5) {
                i(false);
                this.f48382p.set(true);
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
        return this.n;
    }

    public final SentryId e() {
        return this.f48381o;
    }

    public final void f() {
        IScopes iScopes = this.f48378j;
        if ((iScopes == null || iScopes == C3858g0.f49116b) && Sentry.getCurrentScopes() != C3858g0.f49116b) {
            this.f48378j = Sentry.getCurrentScopes();
            this.f48380l = Sentry.getCurrentScopes().getOptions().getCompositePerformanceCollector();
            RateLimiter rateLimiter = this.f48378j.getRateLimiter();
            if (rateLimiter != null) {
                rateLimiter.f49543d.add(this);
            }
        }
    }

    public final boolean g() {
        return this.f48377i;
    }

    public final void h() {
        f();
        this.f48373e.getClass();
        boolean z5 = this.f48374f;
        ILogger iLogger = this.f48369a;
        if (!z5) {
            this.f48374f = true;
            String str = this.f48370b;
            if (str == null) {
                iLogger.n(SentryLevel.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", new Object[0]);
            } else {
                int i10 = this.f48371c;
                if (i10 <= 0) {
                    iLogger.n(SentryLevel.WARNING, "Disabling profiling because trace rate is set to %d", Integer.valueOf(i10));
                } else {
                    this.f48376h = new C3829t(str, ((int) TimeUnit.SECONDS.toMicros(1L)) / i10, this.f48375g, null, this.f48369a);
                }
            }
        }
        if (this.f48376h == null) {
            return;
        }
        IScopes iScopes = this.f48378j;
        if (iScopes != null) {
            RateLimiter rateLimiter = iScopes.getRateLimiter();
            if (rateLimiter != null && (rateLimiter.b(DataCategory.All) || rateLimiter.b(DataCategory.ProfileChunkUi))) {
                iLogger.n(SentryLevel.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
                i(false);
                return;
            } else {
                if (this.f48378j.getOptions().getConnectionStatusProvider().v0() == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
                    iLogger.n(SentryLevel.WARNING, "Device is offline. Stopping profiler.", new Object[0]);
                    i(false);
                    return;
                }
                this.f48383q = this.f48378j.getOptions().getDateProvider().a();
            }
        } else {
            this.f48383q = new p1();
        }
        if (this.f48376h.c() == null) {
            return;
        }
        this.f48377i = true;
        SentryId sentryId = this.n;
        SentryId sentryId2 = SentryId.EMPTY_ID;
        if (sentryId.equals(sentryId2)) {
            this.n = new SentryId();
        }
        if (this.f48381o.equals(sentryId2)) {
            this.f48381o = new SentryId();
        }
        CompositePerformanceCollector compositePerformanceCollector = this.f48380l;
        if (compositePerformanceCollector != null) {
            compositePerformanceCollector.f(this.f48381o.toString());
        }
        try {
            this.f48379k = ((ISentryExecutorService) this.f48372d.h()).schedule(new Ye.p(22, this), 60000L);
        } catch (RejectedExecutionException e10) {
            iLogger.j(SentryLevel.ERROR, "Failed to schedule profiling chunk finish. Did you call Sentry.close()?", e10);
            this.f48385s = true;
        }
    }

    public final void i(boolean z5) {
        f();
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48387v;
        autoClosableReentrantLock.a();
        try {
            Future future = this.f48379k;
            if (future != null) {
                future.cancel(true);
            }
            if (this.f48376h != null && this.f48377i) {
                this.f48373e.getClass();
                CompositePerformanceCollector compositePerformanceCollector = this.f48380l;
                C3828s a2 = this.f48376h.a(compositePerformanceCollector != null ? compositePerformanceCollector.b(this.f48381o.toString()) : null, false);
                ILogger iLogger = this.f48369a;
                if (a2 == null) {
                    iLogger.n(SentryLevel.ERROR, "An error occurred while collecting a profile chunk, and it won't be sent.", new Object[0]);
                } else {
                    AutoClosableReentrantLock autoClosableReentrantLock2 = this.f48388w;
                    autoClosableReentrantLock2.a();
                    try {
                        this.m.add(new C3890v0(this.n, this.f48381o, a2.f48635d, a2.f48634c, this.f48383q));
                        autoClosableReentrantLock2.close();
                    } finally {
                    }
                }
                this.f48377i = false;
                this.f48381o = SentryId.EMPTY_ID;
                IScopes iScopes = this.f48378j;
                if (iScopes != null) {
                    SentryOptions options = iScopes.getOptions();
                    try {
                        options.getExecutorService().submit(new Ch.b(this, options, iScopes, 23));
                    } catch (Throwable th2) {
                        options.getLogger().j(SentryLevel.DEBUG, "Failed to send profile chunks.", th2);
                    }
                }
                if (!z5 || this.f48385s) {
                    this.n = SentryId.EMPTY_ID;
                    iLogger.n(SentryLevel.DEBUG, "Profile chunk finished.", new Object[0]);
                } else {
                    iLogger.n(SentryLevel.DEBUG, "Profile chunk finished. Starting a new one.", new Object[0]);
                    h();
                }
                autoClosableReentrantLock.close();
                return;
            }
            SentryId sentryId = SentryId.EMPTY_ID;
            this.n = sentryId;
            this.f48381o = sentryId;
            autoClosableReentrantLock.close();
        } finally {
        }
    }

    @Override // io.sentry.transport.m
    public final void onRateLimitChanged(RateLimiter rateLimiter) {
        if (rateLimiter.b(DataCategory.All) || rateLimiter.b(DataCategory.ProfileChunkUi)) {
            this.f48369a.n(SentryLevel.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
            i(false);
        }
    }
}
