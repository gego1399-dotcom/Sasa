package ej;

import aj.EnumC1156b;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class j extends Wi.f {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f44216a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f44217b;

    public j(ThreadFactory threadFactory) {
        boolean z5 = n.f44231a;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, threadFactory);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(n.f44231a);
        this.f44216a = scheduledThreadPoolExecutor;
    }

    @Override // Xi.b
    public final boolean a() {
        return this.f44217b;
    }

    @Override // Wi.f
    public final Xi.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.f44217b ? EnumC1156b.f19996a : e(runnable, j10, timeUnit, null);
    }

    @Override // Wi.f
    public final void d(dj.h hVar) {
        c(hVar, 0L, null);
    }

    @Override // Xi.b
    public final void dispose() {
        if (this.f44217b) {
            return;
        }
        this.f44217b = true;
        this.f44216a.shutdownNow();
    }

    public final m e(Runnable runnable, long j10, TimeUnit timeUnit, Xi.a aVar) {
        m mVar = new m(runnable, aVar);
        if (aVar != null && !aVar.c(mVar)) {
            return mVar;
        }
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f44216a;
        try {
            mVar.c(j10 <= 0 ? scheduledThreadPoolExecutor.submit((Callable) mVar) : scheduledThreadPoolExecutor.schedule((Callable) mVar, j10, timeUnit));
            return mVar;
        } catch (RejectedExecutionException e10) {
            if (aVar != null) {
                aVar.e(mVar);
            }
            K0.c.J(e10);
            return mVar;
        }
    }
}
