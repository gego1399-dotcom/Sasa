package md;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public final class L extends AbstractC4236l implements Runnable {

    /* renamed from: h, reason: collision with root package name */
    public ListenableFuture f51800h;

    @Override // md.AbstractC4242s
    public final void c() {
        this.f51800h = null;
    }

    @Override // md.AbstractC4242s
    public final String j() {
        ListenableFuture listenableFuture = this.f51800h;
        if (listenableFuture == null) {
            return null;
        }
        return "delegate=[" + listenableFuture + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.f51800h;
        if (listenableFuture != null) {
            n(listenableFuture);
        }
    }
}
