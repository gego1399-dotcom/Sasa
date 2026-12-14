package v1;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class m implements ListenableFuture {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f56604a;

    /* renamed from: b, reason: collision with root package name */
    public final l f56605b = new l(this);

    public m(i iVar) {
        this.f56604a = new WeakReference(iVar);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        i iVar = (i) this.f56604a.get();
        boolean cancel = this.f56605b.cancel(z5);
        if (cancel && iVar != null) {
            iVar.f56599a = null;
            iVar.f56600b = null;
            iVar.f56601c.i(null);
        }
        return cancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f56605b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f56605b.f56596a instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f56605b.isDone();
    }

    public final String toString() {
        return this.f56605b.toString();
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void z(Runnable runnable, Executor executor) {
        this.f56605b.z(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        return this.f56605b.get(j10, timeUnit);
    }
}
