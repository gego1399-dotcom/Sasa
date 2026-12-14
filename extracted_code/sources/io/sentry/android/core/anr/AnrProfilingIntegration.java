package io.sentry.android.core.anr;

import A.B;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import i3.RunnableC3658B;
import io.sentry.C3846c0;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.D;
import io.sentry.android.core.G;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.n;
import java.io.Closeable;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class AnrProfilingIntegration implements Integration, Closeable, D, Runnable {

    /* renamed from: h, reason: collision with root package name */
    public volatile d f48300h;

    /* renamed from: j, reason: collision with root package name */
    public volatile SentryAndroidOptions f48302j;
    public volatile Handler n;

    /* renamed from: o, reason: collision with root package name */
    public volatile Thread f48305o;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f48293a = new AtomicBoolean(true);

    /* renamed from: b, reason: collision with root package name */
    public final A2.a f48294b = new A2.a(17, this);

    /* renamed from: c, reason: collision with root package name */
    public final AutoClosableReentrantLock f48295c = new AutoClosableReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    public final AutoClosableReentrantLock f48296d = new AutoClosableReentrantLock();

    /* renamed from: e, reason: collision with root package name */
    public volatile long f48297e = SystemClock.uptimeMillis();

    /* renamed from: f, reason: collision with root package name */
    public final AtomicInteger f48298f = new AtomicInteger();

    /* renamed from: g, reason: collision with root package name */
    public volatile a f48299g = a.IDLE;

    /* renamed from: i, reason: collision with root package name */
    public volatile ILogger f48301i = C3846c0.f49006a;

    /* renamed from: k, reason: collision with root package name */
    public volatile Thread f48303k = null;

    /* renamed from: l, reason: collision with root package name */
    public volatile boolean f48304l = false;
    public volatile boolean m = false;

    public enum a {
        IDLE,
        SUSPICIOUS,
        ANR_DETECTED
    }

    public final void a(Thread thread) {
        long uptimeMillis = SystemClock.uptimeMillis() - this.f48297e;
        if (uptimeMillis < 1000) {
            this.f48299g = a.IDLE;
            this.f48304l = false;
        }
        if (this.f48299g == a.IDLE && uptimeMillis > 1000) {
            ILogger iLogger = this.f48301i;
            SentryLevel sentryLevel = SentryLevel.DEBUG;
            if (iLogger.o(sentryLevel)) {
                this.f48301i.n(sentryLevel, "ANR: main thread is suspicious", new Object[0]);
            }
            this.f48299g = a.SUSPICIOUS;
            SentryAndroidOptions sentryAndroidOptions = this.f48302j;
            Double anrProfilingSampleRate = sentryAndroidOptions != null ? sentryAndroidOptions.getAnrProfilingSampleRate() : null;
            if (anrProfilingSampleRate != null && n.a().c() < anrProfilingSampleRate.doubleValue()) {
                this.f48304l = true;
            }
            if (this.f48304l) {
                this.f48298f.set(0);
                b().b();
            }
        }
        if (this.f48304l && (this.f48299g == a.SUSPICIOUS || this.f48299g == a.ANR_DETECTED)) {
            if (this.f48298f.get() < 151) {
                long uptimeMillis2 = SystemClock.uptimeMillis();
                f fVar = new f(System.currentTimeMillis(), thread.getStackTrace());
                long uptimeMillis3 = SystemClock.uptimeMillis() - uptimeMillis2;
                ILogger iLogger2 = this.f48301i;
                SentryLevel sentryLevel2 = SentryLevel.DEBUG;
                if (iLogger2.o(sentryLevel2)) {
                    this.f48301i.n(sentryLevel2, B.l("AnrWatchdog: capturing main thread stacktrace took ", uptimeMillis3, "ms"), new Object[0]);
                }
                if (this.f48293a.get()) {
                    this.f48298f.incrementAndGet();
                    b().a(fVar);
                }
            } else {
                ILogger iLogger3 = this.f48301i;
                SentryLevel sentryLevel3 = SentryLevel.DEBUG;
                if (iLogger3.o(sentryLevel3)) {
                    this.f48301i.n(sentryLevel3, "ANR: reached maximum number of collected stack traces, skipping further collection", new Object[0]);
                }
            }
        }
        if (this.f48299g != a.SUSPICIOUS || uptimeMillis <= 4000) {
            return;
        }
        ILogger iLogger4 = this.f48301i;
        SentryLevel sentryLevel4 = SentryLevel.DEBUG;
        if (iLogger4.o(sentryLevel4)) {
            this.f48301i.n(sentryLevel4, "ANR: main thread ANR threshold reached", new Object[0]);
        }
        this.f48299g = a.ANR_DETECTED;
    }

    public final d b() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48296d;
        autoClosableReentrantLock.a();
        try {
            if (this.f48300h == null) {
                SentryAndroidOptions sentryAndroidOptions = this.f48302j;
                io.sentry.util.a.p(sentryAndroidOptions, "Options can't be null");
                String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
                if (cacheDirPath == null) {
                    throw new IllegalStateException("cacheDirPath is required for ANR profiling");
                }
                File file = new File(cacheDirPath);
                e.b(file);
                this.f48300h = new d(sentryAndroidOptions, new File(file, "anr_profile"));
            }
            d dVar = this.f48300h;
            autoClosableReentrantLock.close();
            return dVar;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f48293a.set(false);
        G.f48163e.d(this);
        Handler handler = this.n;
        if (handler != null) {
            handler.removeCallbacks(this.f48294b);
        }
        Thread thread = this.f48303k;
        if (thread != null) {
            synchronized (this) {
                notifyAll();
            }
            thread.interrupt();
        }
        SentryAndroidOptions sentryAndroidOptions = this.f48302j;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48296d;
        autoClosableReentrantLock.a();
        try {
            d dVar = this.f48300h;
            this.f48300h = null;
            autoClosableReentrantLock.close();
            if (sentryAndroidOptions != null) {
                try {
                    sentryAndroidOptions.getExecutorService().submit(new RunnableC3658B(9, this, dVar));
                } catch (Throwable unused) {
                    this.f48301i.n(SentryLevel.WARNING, "Failed to submit AnrProfileManager close", new Object[0]);
                }
            }
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.android.core.D
    public final void e() {
        if (this.f48293a.get()) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f48295c;
            autoClosableReentrantLock.a();
            try {
                if (this.m) {
                    autoClosableReentrantLock.close();
                    return;
                }
                this.m = true;
                this.f48294b.run();
                Thread thread = this.f48303k;
                if (thread != null && thread.isAlive()) {
                    synchronized (this) {
                        notifyAll();
                    }
                }
                if (thread == null || !thread.isAlive()) {
                    Thread thread2 = new Thread(this, "AnrProfilingIntegration");
                    thread2.setDaemon(true);
                    thread2.start();
                    this.f48303k = thread2;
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

    @Override // io.sentry.android.core.D
    public final void f() {
        if (this.f48293a.get()) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f48295c;
            autoClosableReentrantLock.a();
            try {
                this.m = false;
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

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions = sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null;
        io.sentry.util.a.p(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f48302j = sentryAndroidOptions;
        this.f48301i = sentryOptions.getLogger();
        if (this.f48302j.isAnrProfilingEnabled()) {
            if (this.f48302j.getCacheDirPath() == null) {
                this.f48301i.n(SentryLevel.WARNING, "ANR Profiling is enabled but cacheDirPath is not set", new Object[0]);
                return;
            }
            Looper mainLooper = Looper.getMainLooper();
            this.f48305o = mainLooper.getThread();
            this.n = new Handler(mainLooper);
            io.sentry.util.a.a("AnrProfiling");
            G.f48163e.a(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler = this.n;
        Thread thread = this.f48305o;
        if (handler == null || thread == null) {
            return;
        }
        while (this.f48293a.get() && !Thread.currentThread().isInterrupted()) {
            try {
                try {
                    if (this.m) {
                        a(thread);
                        handler.removeCallbacks(this.f48294b);
                        handler.post(this.f48294b);
                        Thread.sleep(66L);
                    } else {
                        synchronized (this) {
                            while (!this.m && this.f48293a.get()) {
                                try {
                                    wait();
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                        this.f48294b.run();
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            } catch (Throwable th3) {
                this.f48301i.j(SentryLevel.WARNING, "Failed to execute AnrStacktraceIntegration", th3);
                return;
            }
        }
    }
}
