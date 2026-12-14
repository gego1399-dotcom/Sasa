package ej;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class h extends Wi.g {

    /* renamed from: b, reason: collision with root package name */
    public static final k f44206b;

    /* renamed from: c, reason: collision with root package name */
    public static final k f44207c;

    /* renamed from: f, reason: collision with root package name */
    public static final g f44210f;

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f44211g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f44212h;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f44213a;

    /* renamed from: e, reason: collision with root package name */
    public static final TimeUnit f44209e = TimeUnit.SECONDS;

    /* renamed from: d, reason: collision with root package name */
    public static final long f44208d = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    static {
        g gVar = new g(new k("RxCachedThreadSchedulerShutdown"));
        f44210f = gVar;
        gVar.dispose();
        int max = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        k kVar = new k("RxCachedThreadScheduler", max, false);
        f44206b = kVar;
        f44207c = new k("RxCachedWorkerPoolEvictor", max, false);
        f44211g = Boolean.getBoolean("rx3.io-scheduled-release");
        e eVar = new e(0L, null, kVar);
        f44212h = eVar;
        eVar.f44197c.dispose();
        ScheduledFuture scheduledFuture = eVar.f44199e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = eVar.f44198d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public h() {
        e eVar = f44212h;
        AtomicReference atomicReference = new AtomicReference(eVar);
        this.f44213a = atomicReference;
        e eVar2 = new e(f44208d, f44209e, f44206b);
        while (!atomicReference.compareAndSet(eVar, eVar2)) {
            if (atomicReference.get() != eVar) {
                eVar2.f44197c.dispose();
                ScheduledFuture scheduledFuture = eVar2.f44199e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                ScheduledExecutorService scheduledExecutorService = eVar2.f44198d;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                    return;
                }
                return;
            }
        }
    }

    @Override // Wi.g
    public final Wi.f a() {
        return new f((e) this.f44213a.get());
    }
}
