package ej;

import aj.EnumC1156b;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class p extends Wi.g {

    /* renamed from: b, reason: collision with root package name */
    public static final k f44235b;

    /* renamed from: c, reason: collision with root package name */
    public static final ScheduledExecutorService f44236c;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f44237a;

    static {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f44236c = newScheduledThreadPool;
        newScheduledThreadPool.shutdown();
        f44235b = new k("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public p() {
        AtomicReference atomicReference = new AtomicReference();
        this.f44237a = atomicReference;
        boolean z5 = n.f44231a;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, f44235b);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(n.f44231a);
        atomicReference.lazySet(scheduledThreadPoolExecutor);
    }

    @Override // Wi.g
    public final Wi.f a() {
        return new o((ScheduledExecutorService) this.f44237a.get());
    }

    @Override // Wi.g
    public final Xi.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        Future future;
        l lVar = new l(runnable);
        AtomicReference atomicReference = this.f44237a;
        try {
            Future submit = j10 <= 0 ? ((ScheduledExecutorService) atomicReference.get()).submit(lVar) : ((ScheduledExecutorService) atomicReference.get()).schedule(lVar, j10, timeUnit);
            do {
                future = (Future) lVar.get();
                if (future == l.f44221d) {
                    break;
                }
                if (future == l.f44222e) {
                    if (lVar.f44225c == Thread.currentThread()) {
                        submit.cancel(false);
                        return lVar;
                    }
                    submit.cancel(lVar.f44224b);
                    return lVar;
                }
            } while (!lVar.compareAndSet(future, submit));
            return lVar;
        } catch (RejectedExecutionException e10) {
            K0.c.J(e10);
            return EnumC1156b.f19996a;
        }
    }
}
