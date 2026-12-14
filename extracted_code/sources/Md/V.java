package md;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class V extends androidx.room.I implements ScheduledFuture, ListenableFuture, Future {

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC4242s f51811b;

    /* renamed from: c, reason: collision with root package name */
    public final ScheduledFuture f51812c;

    public V(AbstractC4242s abstractC4242s, ScheduledFuture scheduledFuture) {
        super(18);
        this.f51811b = abstractC4242s;
        this.f51812c = scheduledFuture;
    }

    @Override // androidx.room.I
    public final Object R0() {
        return this.f51811b;
    }

    public final boolean a2(boolean z5) {
        return this.f51811b.cancel(z5);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        boolean a2 = a2(z5);
        if (a2) {
            this.f51812c.cancel(z5);
        }
        return a2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f51812c.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f51811b.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f51812c.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f51811b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f51811b.isDone();
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void z(Runnable runnable, Executor executor) {
        this.f51811b.z(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        return this.f51811b.get(j10, timeUnit);
    }
}
