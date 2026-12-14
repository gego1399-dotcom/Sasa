package md;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* loaded from: classes.dex */
public final class P implements ListenableFuture {

    /* renamed from: b, reason: collision with root package name */
    public static final P f51802b = new P(null);

    /* renamed from: c, reason: collision with root package name */
    public static final T f51803c = new T(P.class);

    /* renamed from: a, reason: collision with root package name */
    public final Object f51804a;

    public P(Object obj) {
        this.f51804a = obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f51804a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f51804a + "]]";
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void z(Runnable runnable, Executor executor) {
        P4.y.s(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f51803c.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f51804a;
    }
}
