package ej;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final long f44195a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f44196b;

    /* renamed from: c, reason: collision with root package name */
    public final Xi.a f44197c;

    /* renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f44198d;

    /* renamed from: e, reason: collision with root package name */
    public final ScheduledFuture f44199e;

    /* renamed from: f, reason: collision with root package name */
    public final ThreadFactory f44200f;

    public e(long j10, TimeUnit timeUnit, ThreadFactory threadFactory) {
        e eVar;
        ScheduledExecutorService scheduledExecutorService;
        ScheduledFuture<?> scheduledFuture;
        long nanos = timeUnit != null ? timeUnit.toNanos(j10) : 0L;
        this.f44195a = nanos;
        this.f44196b = new ConcurrentLinkedQueue();
        this.f44197c = new Xi.a(0);
        this.f44200f = threadFactory;
        if (timeUnit != null) {
            scheduledExecutorService = Executors.newScheduledThreadPool(1, h.f44207c);
            eVar = this;
            scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(eVar, nanos, nanos, TimeUnit.NANOSECONDS);
        } else {
            eVar = this;
            scheduledExecutorService = null;
            scheduledFuture = null;
        }
        eVar.f44198d = scheduledExecutorService;
        eVar.f44199e = scheduledFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f44196b;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        long nanoTime = System.nanoTime();
        Iterator it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            if (gVar.f44205c > nanoTime) {
                return;
            }
            if (concurrentLinkedQueue.remove(gVar)) {
                this.f44197c.e(gVar);
            }
        }
    }
}
