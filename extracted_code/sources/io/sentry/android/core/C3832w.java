package io.sentry.android.core;

import B.W0;
import android.content.Context;
import android.os.Build;
import com.adjust.sdk.Constants;
import io.sentry.ILogger;
import io.sentry.ITransaction;
import io.sentry.ITransactionProfiler;
import io.sentry.ProfilingTraceData;
import io.sentry.ScopesAdapter;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.v1;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.sentry.android.core.w, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3832w implements ITransactionProfiler {

    /* renamed from: a, reason: collision with root package name */
    public final Context f48670a;

    /* renamed from: b, reason: collision with root package name */
    public final ILogger f48671b;

    /* renamed from: c, reason: collision with root package name */
    public final String f48672c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f48673d;

    /* renamed from: e, reason: collision with root package name */
    public final int f48674e;

    /* renamed from: f, reason: collision with root package name */
    public final io.sentry.util.f f48675f;

    /* renamed from: g, reason: collision with root package name */
    public final N f48676g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f48677h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f48678i;

    /* renamed from: j, reason: collision with root package name */
    public final SentryFrameMetricsCollector f48679j;

    /* renamed from: k, reason: collision with root package name */
    public volatile io.sentry.A0 f48680k;

    /* renamed from: l, reason: collision with root package name */
    public volatile C3829t f48681l;
    public long m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public Date f48682o;

    /* renamed from: p, reason: collision with root package name */
    public final AutoClosableReentrantLock f48683p;

    public C3832w(Context context, SentryAndroidOptions sentryAndroidOptions, N n, SentryFrameMetricsCollector sentryFrameMetricsCollector) {
        this(context, n, sentryFrameMetricsCollector, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getProfilingTracesDirPath(), sentryAndroidOptions.isProfilingEnabled(), sentryAndroidOptions.getProfilingTracesHz(), new Va.j(24, sentryAndroidOptions));
    }

    @Override // io.sentry.ITransactionProfiler
    public final void a(ITransaction iTransaction) {
        if (this.f48678i.get() && this.f48680k == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f48683p;
            autoClosableReentrantLock.a();
            try {
                if (this.f48678i.get() && this.f48680k == null) {
                    this.f48680k = new io.sentry.A0(iTransaction, Long.valueOf(this.m), Long.valueOf(this.n));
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
    }

    public final ProfilingTraceData b(String str, String str2, String str3, boolean z5, List list, SentryOptions sentryOptions) {
        this.f48676g.getClass();
        int i10 = Build.VERSION.SDK_INT;
        if (this.f48681l != null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f48683p;
            autoClosableReentrantLock.a();
            try {
                io.sentry.A0 a02 = this.f48680k;
                if (a02 == null || !a02.f47736a.equals(str2)) {
                    this.f48671b.n(SentryLevel.INFO, "Transaction %s (%s) finished, but was not currently being profiled. Skipping", str, str3);
                    autoClosableReentrantLock.close();
                    return null;
                }
                this.f48680k = null;
                autoClosableReentrantLock.close();
                this.f48671b.n(SentryLevel.DEBUG, "Transaction %s (%s) finished.", str, str3);
                C3828s a2 = this.f48681l.a(list, false);
                this.f48678i.set(false);
                if (a2 != null) {
                    long j10 = a2.f48632a - this.m;
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(a02);
                    long j11 = a2.f48632a;
                    long j12 = this.m;
                    long j13 = a2.f48633b;
                    long j14 = this.n;
                    if (a02.f47740e == null) {
                        a02.f47740e = Long.valueOf(j11 - j12);
                        a02.f47739d = Long.valueOf(a02.f47739d.longValue() - j12);
                        a02.f47742g = Long.valueOf(j13 - j14);
                        a02.f47741f = Long.valueOf(a02.f47741f.longValue() - j14);
                    }
                    Long l10 = sentryOptions instanceof SentryAndroidOptions ? S.c(this.f48670a, (SentryAndroidOptions) sentryOptions).f48213h : null;
                    String l11 = l10 != null ? Long.toString(l10.longValue()) : "0";
                    String[] strArr = Build.SUPPORTED_ABIS;
                    File file = a2.f48634c;
                    Date date = this.f48682o;
                    String l12 = Long.toString(j10);
                    this.f48676g.getClass();
                    String str4 = (strArr == null || strArr.length <= 0) ? "" : strArr[0];
                    CallableC3831v callableC3831v = new CallableC3831v(0);
                    this.f48676g.getClass();
                    String str5 = Build.MANUFACTURER;
                    this.f48676g.getClass();
                    String str6 = Build.MODEL;
                    this.f48676g.getClass();
                    return new ProfilingTraceData(file, date, arrayList, str, str2, str3, l12, i10, str4, callableC3831v, str5, str6, Build.VERSION.RELEASE, this.f48676g.b(), l11, sentryOptions.getProguardUuid(), sentryOptions.getRelease(), sentryOptions.getEnvironment(), (a2.f48636e || z5) ? "timeout" : Constants.NORMAL, a2.f48635d);
                }
            } finally {
            }
        }
        return null;
    }

    @Override // io.sentry.ITransactionProfiler
    public final void close() {
        C3832w c3832w;
        io.sentry.A0 a02 = this.f48680k;
        if (a02 != null) {
            c3832w = this;
            c3832w.b(a02.f47738c, a02.f47736a, a02.f47737b, true, null, ScopesAdapter.getInstance().getOptions());
        } else {
            c3832w = this;
        }
        c3832w.f48678i.set(false);
        if (c3832w.f48681l == null) {
            return;
        }
        C3829t c3829t = c3832w.f48681l;
        AutoClosableReentrantLock autoClosableReentrantLock = c3829t.f48649o;
        autoClosableReentrantLock.a();
        try {
            Future future = c3829t.f48640d;
            if (future != null) {
                future.cancel(true);
                c3829t.f48640d = null;
            }
            if (c3829t.n) {
                c3829t.a(null, true);
            }
            autoClosableReentrantLock.close();
        } finally {
        }
    }

    @Override // io.sentry.ITransactionProfiler
    public final ProfilingTraceData d(v1 v1Var, List list, SentryOptions sentryOptions) {
        return b(v1Var.f49642e, v1Var.f49638a.toString(), v1Var.f49639b.f49681c.f49704a.toString(), false, list, sentryOptions);
    }

    @Override // io.sentry.ITransactionProfiler
    public final boolean isRunning() {
        return this.f48678i.get();
    }

    @Override // io.sentry.ITransactionProfiler
    public final void start() {
        W0 c2;
        this.f48676g.getClass();
        if (this.f48678i.getAndSet(true)) {
            return;
        }
        if (!this.f48677h) {
            this.f48677h = true;
            if (this.f48673d) {
                String str = this.f48672c;
                if (str == null) {
                    this.f48671b.n(SentryLevel.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", new Object[0]);
                } else {
                    int i10 = this.f48674e;
                    if (i10 <= 0) {
                        this.f48671b.n(SentryLevel.WARNING, "Disabling profiling because trace rate is set to %d", Integer.valueOf(i10));
                    } else {
                        this.f48681l = new C3829t(str, ((int) TimeUnit.SECONDS.toMicros(1L)) / this.f48674e, this.f48679j, this.f48675f, this.f48671b);
                    }
                }
            } else {
                this.f48671b.n(SentryLevel.INFO, "Profiling is disabled in options.", new Object[0]);
            }
        }
        if (this.f48681l != null && (c2 = this.f48681l.c()) != null) {
            this.m = c2.f1083a;
            this.n = c2.f1084b;
            this.f48682o = (Date) c2.f1085c;
            this.f48671b.n(SentryLevel.DEBUG, "Profiler started.", new Object[0]);
            return;
        }
        if (this.f48681l != null && this.f48681l.n) {
            this.f48671b.n(SentryLevel.WARNING, "A profile is already running. This profile will be ignored.", new Object[0]);
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48683p;
        autoClosableReentrantLock.a();
        try {
            this.f48680k = null;
            autoClosableReentrantLock.close();
            this.f48678i.set(false);
        } finally {
        }
    }

    public C3832w(Context context, N n, SentryFrameMetricsCollector sentryFrameMetricsCollector, ILogger iLogger, String str, boolean z5, int i10, io.sentry.util.f fVar) {
        this.f48677h = false;
        this.f48678i = new AtomicBoolean(false);
        this.f48681l = null;
        this.f48683p = new AutoClosableReentrantLock();
        Context applicationContext = context.getApplicationContext();
        this.f48670a = applicationContext != null ? applicationContext : context;
        io.sentry.util.a.p(iLogger, "ILogger is required");
        this.f48671b = iLogger;
        this.f48679j = sentryFrameMetricsCollector;
        io.sentry.util.a.p(n, "The BuildInfoProvider is required.");
        this.f48676g = n;
        this.f48672c = str;
        this.f48673d = z5;
        this.f48674e = i10;
        this.f48675f = fVar;
        this.f48682o = new Date();
    }
}
