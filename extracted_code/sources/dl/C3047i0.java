package dl;

import dc.RunnableC2926o0;
import il.AbstractC3772a;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kl.C4061e;
import kl.ExecutorC4060d;

/* renamed from: dl.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3047i0 extends AbstractC3045h0 implements O {

    /* renamed from: b, reason: collision with root package name */
    public final Executor f43006b;

    public C3047i0(Executor executor) {
        Method method;
        this.f43006b = executor;
        Method method2 = AbstractC3772a.f47212a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = AbstractC3772a.f47212a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // dl.AbstractC3045h0
    public final Executor T() {
        return this.f43006b;
    }

    @Override // dl.O
    public final Y a(long j10, Runnable runnable, Aj.k kVar) {
        Executor executor = this.f43006b;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(runnable, j10, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e10) {
                J.g(kVar, kotlin.jvm.internal.k.a("The task was rejected", e10));
            }
        }
        return scheduledFuture != null ? new X(scheduledFuture) : K.f42951i.a(j10, runnable, kVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f43006b;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C3047i0) && ((C3047i0) obj).f43006b == this.f43006b;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f43006b);
    }

    @Override // dl.O
    public final void j(long j10, C3056n c3056n) {
        Executor executor = this.f43006b;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            RunnableC2926o0 runnableC2926o0 = new RunnableC2926o0(7, this, c3056n, false);
            Aj.k kVar = c3056n.f43017e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(runnableC2926o0, j10, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e10) {
                J.g(kVar, kotlin.jvm.internal.k.a("The task was rejected", e10));
            }
        }
        if (scheduledFuture != null) {
            c3056n.v(new C3048j(scheduledFuture));
        } else {
            K.f42951i.j(j10, c3056n);
        }
    }

    @Override // dl.AbstractC3026C
    public final void o(Aj.k kVar, Runnable runnable) {
        try {
            this.f43006b.execute(runnable);
        } catch (RejectedExecutionException e10) {
            J.g(kVar, kotlin.jvm.internal.k.a("The task was rejected", e10));
            C4061e c4061e = W.f42970a;
            ExecutorC4060d.f50774b.o(kVar, runnable);
        }
    }

    @Override // dl.AbstractC3026C
    public final String toString() {
        return this.f43006b.toString();
    }
}
