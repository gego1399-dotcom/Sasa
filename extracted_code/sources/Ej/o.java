package ej;

import aj.EnumC1156b;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class o extends Wi.f {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f44232a;

    /* renamed from: b, reason: collision with root package name */
    public final Xi.a f44233b = new Xi.a(0);

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f44234c;

    public o(ScheduledExecutorService scheduledExecutorService) {
        this.f44232a = scheduledExecutorService;
    }

    @Override // Xi.b
    public final boolean a() {
        return this.f44234c;
    }

    @Override // Wi.f
    public final Xi.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        EnumC1156b enumC1156b = EnumC1156b.f19996a;
        if (this.f44234c) {
            return enumC1156b;
        }
        m mVar = new m(runnable, this.f44233b);
        this.f44233b.c(mVar);
        try {
            mVar.c(j10 <= 0 ? this.f44232a.submit((Callable) mVar) : this.f44232a.schedule((Callable) mVar, j10, timeUnit));
            return mVar;
        } catch (RejectedExecutionException e10) {
            dispose();
            K0.c.J(e10);
            return enumC1156b;
        }
    }

    @Override // Xi.b
    public final void dispose() {
        if (this.f44234c) {
            return;
        }
        this.f44234c = true;
        this.f44233b.dispose();
    }
}
