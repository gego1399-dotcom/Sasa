package io.sentry.android.core;

import io.sentry.C3874n0;
import io.sentry.C3878p0;
import io.sentry.ISpan;
import io.sentry.N0;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.p1;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class C0 implements io.sentry.B, io.sentry.android.core.internal.util.r {

    /* renamed from: h, reason: collision with root package name */
    public static final long f48131h = TimeUnit.SECONDS.toNanos(1);

    /* renamed from: i, reason: collision with root package name */
    public static final p1 f48132i = new p1(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f48133a;

    /* renamed from: c, reason: collision with root package name */
    public final SentryFrameMetricsCollector f48135c;

    /* renamed from: d, reason: collision with root package name */
    public volatile String f48136d;

    /* renamed from: b, reason: collision with root package name */
    public final AutoClosableReentrantLock f48134b = new AutoClosableReentrantLock();

    /* renamed from: e, reason: collision with root package name */
    public final TreeSet f48137e = new TreeSet(new O1.b(8));

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentSkipListSet f48138f = new ConcurrentSkipListSet();

    /* renamed from: g, reason: collision with root package name */
    public long f48139g = 16666666;

    public C0(SentryAndroidOptions sentryAndroidOptions, SentryFrameMetricsCollector sentryFrameMetricsCollector) {
        this.f48135c = sentryFrameMetricsCollector;
        this.f48133a = sentryAndroidOptions.isEnablePerformanceV2() && sentryAndroidOptions.isEnableFramesTracking();
    }

    public static long g(N0 n02) {
        if (n02 instanceof p1) {
            return n02.b(f48132i);
        }
        return System.nanoTime() - ((System.currentTimeMillis() * 1000000) - n02.d());
    }

    @Override // io.sentry.android.core.internal.util.r
    public final void c(long j10, long j11, long j12, long j13, boolean z5, boolean z6, float f6) {
        ConcurrentSkipListSet concurrentSkipListSet = this.f48138f;
        if (concurrentSkipListSet.size() > 3600) {
            return;
        }
        long j14 = (long) (f48131h / f6);
        this.f48139g = j14;
        if (z5 || z6) {
            concurrentSkipListSet.add(new B0(j10, j11, j12, j13, z5, z6, j14));
        }
    }

    public final void d() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48134b;
        autoClosableReentrantLock.a();
        try {
            if (this.f48136d != null) {
                this.f48135c.c(this.f48136d);
                this.f48136d = null;
            }
            this.f48138f.clear();
            this.f48137e.clear();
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

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ca, code lost:
    
        if (r6 >= r12) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00dc, code lost:
    
        r12 = r25.f48124a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e0, code lost:
    
        r26 = r3;
        r27 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e8, code lost:
    
        r12 = java.lang.Math.max(0L, r6 - r12);
        r15 = r25.f48130g;
        r12 = java.lang.Math.max(0L, r12 - r15);
        r3 = r25.f48127d;
        r17 = java.lang.Math.min(r3 - r12, r10);
        r3 = r25.f48124a;
        r3 = java.lang.Math.max(r6, r3);
        r12 = r25.f48125b;
        r15 = java.lang.Math.min(r8, r12) - r3;
        r3 = r25.f48130g;
        r12 = io.sentry.android.core.internal.util.SentryFrameMetricsCollector.f48486r;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0118, code lost:
    
        if (r15 <= r3) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x011a, code lost:
    
        r19 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0123, code lost:
    
        if (r15 <= io.sentry.android.core.internal.util.SentryFrameMetricsCollector.f48485q) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0125, code lost:
    
        r20 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x012a, code lost:
    
        r14.a(r15, r17, r19, r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0128, code lost:
    
        r20 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x011d, code lost:
    
        r19 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x012e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x012f, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00da, code lost:
    
        if (r8 < r12) goto L53;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01f0 A[Catch: all -> 0x012e, TRY_LEAVE, TryCatch #7 {all -> 0x012e, blocks: (B:72:0x0136, B:64:0x00e8, B:67:0x011f, B:70:0x012a, B:101:0x0140, B:103:0x0150, B:106:0x0154, B:108:0x0160, B:112:0x016d, B:116:0x017c, B:119:0x0187, B:120:0x0197, B:122:0x01a4, B:123:0x01ae, B:127:0x01b0, B:129:0x01f0), top: B:63:0x00e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0228 A[Catch: all -> 0x022c, TryCatch #6 {all -> 0x022c, blocks: (B:24:0x0222, B:26:0x0228, B:29:0x022f), top: B:23:0x0222 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x022f A[Catch: all -> 0x022c, TRY_LEAVE, TryCatch #6 {all -> 0x022c, blocks: (B:24:0x0222, B:26:0x0228, B:29:0x022f), top: B:23:0x0222 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(io.sentry.ISpan r29) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.C0.e(io.sentry.ISpan):void");
    }

    public final void f(ISpan iSpan) {
        if (!this.f48133a || (iSpan instanceof C3874n0) || (iSpan instanceof C3878p0)) {
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48134b;
        autoClosableReentrantLock.a();
        try {
            this.f48137e.add(iSpan);
            if (this.f48136d == null) {
                this.f48136d = this.f48135c.b(this);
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
