package md;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class I extends H {

    /* renamed from: i, reason: collision with root package name */
    public final ListenableFuture f51796i;

    public I(ListenableFuture listenableFuture) {
        this.f51796i = listenableFuture;
    }

    @Override // md.AbstractC4242s, java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        return this.f51796i.cancel(z5);
    }

    @Override // md.AbstractC4242s, java.util.concurrent.Future
    public final Object get() {
        return this.f51796i.get();
    }

    @Override // md.AbstractC4242s, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f51796i.isCancelled();
    }

    @Override // md.AbstractC4242s, java.util.concurrent.Future
    public final boolean isDone() {
        return this.f51796i.isDone();
    }

    @Override // md.AbstractC4242s
    public final String toString() {
        return this.f51796i.toString();
    }

    @Override // md.AbstractC4242s, com.google.common.util.concurrent.ListenableFuture
    public final void z(Runnable runnable, Executor executor) {
        this.f51796i.z(runnable, executor);
    }

    @Override // md.AbstractC4242s, java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        return this.f51796i.get(j10, timeUnit);
    }
}
