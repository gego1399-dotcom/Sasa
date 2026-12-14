package io.sentry.android.core;

import B.W0;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import io.sentry.C3886t0;
import io.sentry.ILogger;
import io.sentry.ISentryExecutorService;
import io.sentry.SentryLevel;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* renamed from: io.sentry.android.core.t, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3829t {

    /* renamed from: b, reason: collision with root package name */
    public final File f48638b;

    /* renamed from: c, reason: collision with root package name */
    public final int f48639c;

    /* renamed from: f, reason: collision with root package name */
    public String f48642f;

    /* renamed from: g, reason: collision with root package name */
    public final SentryFrameMetricsCollector f48643g;

    /* renamed from: l, reason: collision with root package name */
    public final io.sentry.util.f f48648l;
    public final ILogger m;

    /* renamed from: a, reason: collision with root package name */
    public long f48637a = 0;

    /* renamed from: d, reason: collision with root package name */
    public Future f48640d = null;

    /* renamed from: e, reason: collision with root package name */
    public File f48641e = null;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayDeque f48644h = new ArrayDeque();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayDeque f48645i = new ArrayDeque();

    /* renamed from: j, reason: collision with root package name */
    public final ArrayDeque f48646j = new ArrayDeque();

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f48647k = new HashMap();
    public volatile boolean n = false;

    /* renamed from: o, reason: collision with root package name */
    public final AutoClosableReentrantLock f48649o = new AutoClosableReentrantLock();

    public C3829t(String str, int i10, SentryFrameMetricsCollector sentryFrameMetricsCollector, io.sentry.util.f fVar, ILogger iLogger) {
        io.sentry.util.a.p(str, "TracesFilesDirPath is required");
        this.f48638b = new File(str);
        this.f48639c = i10;
        io.sentry.util.a.p(iLogger, "Logger is required");
        this.m = iLogger;
        this.f48648l = fVar;
        io.sentry.util.a.p(sentryFrameMetricsCollector, "SentryFrameMetricsCollector is required");
        this.f48643g = sentryFrameMetricsCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042 A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #2 {all -> 0x001a, blocks: (B:3:0x0005, B:5:0x000b, B:11:0x0021, B:12:0x002f, B:14:0x0042, B:17:0x0051, B:20:0x005b, B:21:0x0069, B:23:0x0071, B:24:0x007f, B:26:0x0087, B:27:0x0097, B:29:0x009e, B:30:0x00a4, B:40:0x00b4, B:41:0x00b6, B:36:0x0025, B:10:0x001e), top: B:2:0x0005, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051 A[Catch: all -> 0x001a, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x001a, blocks: (B:3:0x0005, B:5:0x000b, B:11:0x0021, B:12:0x002f, B:14:0x0042, B:17:0x0051, B:20:0x005b, B:21:0x0069, B:23:0x0071, B:24:0x007f, B:26:0x0087, B:27:0x0097, B:29:0x009e, B:30:0x00a4, B:40:0x00b4, B:41:0x00b6, B:36:0x0025, B:10:0x001e), top: B:2:0x0005, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.android.core.C3828s a(java.util.List r14, boolean r15) {
        /*
            r13 = this;
            io.sentry.util.AutoClosableReentrantLock r1 = r13.f48649o
            r1.a()
            boolean r0 = r13.n     // Catch: java.lang.Throwable -> L1a
            r2 = 0
            r3 = 0
            if (r0 != 0) goto L1e
            io.sentry.ILogger r14 = r13.m     // Catch: java.lang.Throwable -> L1a
            io.sentry.SentryLevel r15 = io.sentry.SentryLevel.WARNING     // Catch: java.lang.Throwable -> L1a
            java.lang.String r0 = "Profiler not running"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L1a
            r14.n(r15, r0, r3)     // Catch: java.lang.Throwable -> L1a
            r1.close()
            return r2
        L1a:
            r0 = move-exception
            r14 = r0
            goto Lb7
        L1e:
            android.os.Debug.stopMethodTracing()     // Catch: java.lang.Throwable -> L24
        L21:
            r13.n = r3     // Catch: java.lang.Throwable -> L1a
            goto L2f
        L24:
            r0 = move-exception
            io.sentry.ILogger r4 = r13.m     // Catch: java.lang.Throwable -> Lb2
            io.sentry.SentryLevel r5 = io.sentry.SentryLevel.ERROR     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r6 = "Error while stopping profiling: "
            r4.j(r5, r6, r0)     // Catch: java.lang.Throwable -> Lb2
            goto L21
        L2f:
            io.sentry.android.core.internal.util.SentryFrameMetricsCollector r0 = r13.f48643g     // Catch: java.lang.Throwable -> L1a
            java.lang.String r4 = r13.f48642f     // Catch: java.lang.Throwable -> L1a
            r0.c(r4)     // Catch: java.lang.Throwable -> L1a
            long r6 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch: java.lang.Throwable -> L1a
            long r8 = android.os.Process.getElapsedCpuTime()     // Catch: java.lang.Throwable -> L1a
            java.io.File r0 = r13.f48641e     // Catch: java.lang.Throwable -> L1a
            if (r0 != 0) goto L51
            io.sentry.ILogger r14 = r13.m     // Catch: java.lang.Throwable -> L1a
            io.sentry.SentryLevel r15 = io.sentry.SentryLevel.ERROR     // Catch: java.lang.Throwable -> L1a
            java.lang.String r0 = "Trace file does not exists"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L1a
            r14.n(r15, r0, r3)     // Catch: java.lang.Throwable -> L1a
            r1.close()
            return r2
        L51:
            java.util.ArrayDeque r0 = r13.f48645i     // Catch: java.lang.Throwable -> L1a
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = "nanosecond"
            if (r0 != 0) goto L69
            java.util.HashMap r0 = r13.f48647k     // Catch: java.lang.Throwable -> L1a
            java.lang.String r4 = "slow_frame_renders"
            io.sentry.profilemeasurements.a r5 = new io.sentry.profilemeasurements.a     // Catch: java.lang.Throwable -> L1a
            java.util.ArrayDeque r10 = r13.f48645i     // Catch: java.lang.Throwable -> L1a
            r5.<init>(r3, r10)     // Catch: java.lang.Throwable -> L1a
            r0.put(r4, r5)     // Catch: java.lang.Throwable -> L1a
        L69:
            java.util.ArrayDeque r0 = r13.f48646j     // Catch: java.lang.Throwable -> L1a
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L1a
            if (r0 != 0) goto L7f
            java.util.HashMap r0 = r13.f48647k     // Catch: java.lang.Throwable -> L1a
            java.lang.String r4 = "frozen_frame_renders"
            io.sentry.profilemeasurements.a r5 = new io.sentry.profilemeasurements.a     // Catch: java.lang.Throwable -> L1a
            java.util.ArrayDeque r10 = r13.f48646j     // Catch: java.lang.Throwable -> L1a
            r5.<init>(r3, r10)     // Catch: java.lang.Throwable -> L1a
            r0.put(r4, r5)     // Catch: java.lang.Throwable -> L1a
        L7f:
            java.util.ArrayDeque r0 = r13.f48644h     // Catch: java.lang.Throwable -> L1a
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L1a
            if (r0 != 0) goto L97
            java.util.HashMap r0 = r13.f48647k     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = "screen_frame_rates"
            io.sentry.profilemeasurements.a r4 = new io.sentry.profilemeasurements.a     // Catch: java.lang.Throwable -> L1a
            java.lang.String r5 = "hz"
            java.util.ArrayDeque r10 = r13.f48644h     // Catch: java.lang.Throwable -> L1a
            r4.<init>(r5, r10)     // Catch: java.lang.Throwable -> L1a
            r0.put(r3, r4)     // Catch: java.lang.Throwable -> L1a
        L97:
            r13.b(r14)     // Catch: java.lang.Throwable -> L1a
            java.util.concurrent.Future r14 = r13.f48640d     // Catch: java.lang.Throwable -> L1a
            if (r14 == 0) goto La4
            r0 = 1
            r14.cancel(r0)     // Catch: java.lang.Throwable -> L1a
            r13.f48640d = r2     // Catch: java.lang.Throwable -> L1a
        La4:
            io.sentry.android.core.s r5 = new io.sentry.android.core.s     // Catch: java.lang.Throwable -> L1a
            java.io.File r11 = r13.f48641e     // Catch: java.lang.Throwable -> L1a
            java.util.HashMap r12 = r13.f48647k     // Catch: java.lang.Throwable -> L1a
            r10 = r15
            r5.<init>(r6, r8, r10, r11, r12)     // Catch: java.lang.Throwable -> L1a
            r1.close()
            return r5
        Lb2:
            r0 = move-exception
            r14 = r0
            r13.n = r3     // Catch: java.lang.Throwable -> L1a
            throw r14     // Catch: java.lang.Throwable -> L1a
        Lb7:
            r1.close()     // Catch: java.lang.Throwable -> Lbb
            goto Lc0
        Lbb:
            r0 = move-exception
            r15 = r0
            r14.addSuppressed(r15)
        Lc0:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.C3829t.a(java.util.List, boolean):io.sentry.android.core.s");
    }

    public final void b(List list) {
        long elapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - this.f48637a) - TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        if (list != null) {
            ArrayDeque arrayDeque = new ArrayDeque(list.size());
            ArrayDeque arrayDeque2 = new ArrayDeque(list.size());
            ArrayDeque arrayDeque3 = new ArrayDeque(list.size());
            synchronized (list) {
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C3886t0 c3886t0 = (C3886t0) it.next();
                        long j10 = c3886t0.f49537g;
                        long j11 = j10 + elapsedRealtimeNanos;
                        if (c3886t0.f49532b) {
                            arrayDeque3.add(new io.sentry.profilemeasurements.b(Long.valueOf(j11), Double.valueOf(c3886t0.f49531a), j10));
                        }
                        if (c3886t0.f49534d) {
                            arrayDeque.add(new io.sentry.profilemeasurements.b(Long.valueOf(j11), Long.valueOf(c3886t0.f49533c), j10));
                        }
                        if (c3886t0.f49536f) {
                            arrayDeque2.add(new io.sentry.profilemeasurements.b(Long.valueOf(j11), Long.valueOf(c3886t0.f49535e), j10));
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!arrayDeque3.isEmpty()) {
                this.f48647k.put("cpu_usage", new io.sentry.profilemeasurements.a("percent", arrayDeque3));
            }
            if (!arrayDeque.isEmpty()) {
                this.f48647k.put("memory_footprint", new io.sentry.profilemeasurements.a("byte", arrayDeque));
            }
            if (arrayDeque2.isEmpty()) {
                return;
            }
            this.f48647k.put("memory_native_footprint", new io.sentry.profilemeasurements.a("byte", arrayDeque2));
        }
    }

    public final W0 c() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48649o;
        autoClosableReentrantLock.a();
        try {
            int i10 = this.f48639c;
            if (i10 == 0) {
                this.m.n(SentryLevel.WARNING, "Disabling profiling because intervaUs is set to %d", Integer.valueOf(i10));
                autoClosableReentrantLock.close();
                return null;
            }
            if (this.n) {
                this.m.n(SentryLevel.WARNING, "Profiling has already started...", new Object[0]);
                autoClosableReentrantLock.close();
                return null;
            }
            this.f48641e = new File(this.f48638b, androidx.room.I.e1().concat(".trace"));
            this.f48647k.clear();
            this.f48644h.clear();
            this.f48645i.clear();
            this.f48646j.clear();
            this.f48642f = this.f48643g.b(new r(0, this));
            try {
                io.sentry.util.f fVar = this.f48648l;
                if (fVar != null) {
                    this.f48640d = ((ISentryExecutorService) fVar.h()).schedule(new Ye.p(23, this), 30000L);
                }
            } catch (RejectedExecutionException e10) {
                this.m.j(SentryLevel.ERROR, "Failed to call the executor. Profiling will not be automatically finished. Did you call Sentry.close()?", e10);
            }
            this.f48637a = SystemClock.elapsedRealtimeNanos();
            Date date = new Date();
            long elapsedCpuTime = Process.getElapsedCpuTime();
            try {
                Debug.startMethodTracingSampling(this.f48641e.getPath(), 3000000, this.f48639c);
                this.n = true;
                W0 w02 = new W0(this.f48637a, elapsedCpuTime, date);
                autoClosableReentrantLock.close();
                return w02;
            } catch (Throwable th2) {
                a(null, false);
                this.m.j(SentryLevel.ERROR, "Unable to start a profile: ", th2);
                this.n = false;
                autoClosableReentrantLock.close();
                return null;
            }
        } finally {
        }
    }
}
