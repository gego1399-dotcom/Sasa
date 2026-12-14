package ej;

import aj.EnumC1156b;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class d extends Wi.g {

    /* renamed from: b, reason: collision with root package name */
    public static final b f44190b;

    /* renamed from: c, reason: collision with root package name */
    public static final k f44191c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f44192d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f44193e;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f44194a;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        int intValue = Integer.getInteger("rx3.computation-threads", 0).intValue();
        if (intValue > 0 && intValue <= availableProcessors) {
            availableProcessors = intValue;
        }
        f44192d = availableProcessors;
        c cVar = new c(new k("RxComputationShutdown"));
        f44193e = cVar;
        cVar.dispose();
        k kVar = new k("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        f44191c = kVar;
        b bVar = new b(0, kVar);
        f44190b = bVar;
        for (c cVar2 : bVar.f44188b) {
            cVar2.dispose();
        }
    }

    public d() {
        b bVar = f44190b;
        AtomicReference atomicReference = new AtomicReference(bVar);
        this.f44194a = atomicReference;
        b bVar2 = new b(f44192d, f44191c);
        while (!atomicReference.compareAndSet(bVar, bVar2)) {
            if (atomicReference.get() != bVar) {
                c[] cVarArr = bVar2.f44188b;
                for (c cVar : cVarArr) {
                    cVar.dispose();
                }
                return;
            }
        }
    }

    @Override // Wi.g
    public final Wi.f a() {
        c cVar;
        b bVar = (b) this.f44194a.get();
        int i10 = bVar.f44187a;
        if (i10 == 0) {
            cVar = f44193e;
        } else {
            c[] cVarArr = bVar.f44188b;
            long j10 = bVar.f44189c;
            bVar.f44189c = 1 + j10;
            cVar = cVarArr[(int) (j10 % i10)];
        }
        return new C3218a(cVar);
    }

    @Override // Wi.g
    public final Xi.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        c cVar;
        Future future;
        b bVar = (b) this.f44194a.get();
        int i10 = bVar.f44187a;
        if (i10 == 0) {
            cVar = f44193e;
        } else {
            c[] cVarArr = bVar.f44188b;
            long j11 = bVar.f44189c;
            bVar.f44189c = 1 + j11;
            cVar = cVarArr[(int) (j11 % i10)];
        }
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = cVar.f44216a;
        l lVar = new l(runnable);
        try {
            Future submit = j10 <= 0 ? scheduledThreadPoolExecutor.submit(lVar) : scheduledThreadPoolExecutor.schedule(lVar, j10, timeUnit);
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
