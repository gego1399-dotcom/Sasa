package md;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: md.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC4233i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC4242s f51843a;

    /* renamed from: b, reason: collision with root package name */
    public final ListenableFuture f51844b;

    public RunnableC4233i(AbstractC4242s abstractC4242s, ListenableFuture listenableFuture) {
        this.f51843a = abstractC4242s;
        this.f51844b = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f51843a.f51856a != this) {
            return;
        }
        if (AbstractC4242s.f51854f.d(this.f51843a, this, AbstractC4242s.h(this.f51844b))) {
            AbstractC4242s.e(this.f51843a, false);
        }
    }
}
