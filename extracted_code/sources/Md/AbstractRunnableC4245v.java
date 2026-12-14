package md;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: md.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC4245v extends G implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f51859k = 0;

    /* renamed from: i, reason: collision with root package name */
    public ListenableFuture f51860i;

    /* renamed from: j, reason: collision with root package name */
    public Object f51861j;

    public AbstractRunnableC4245v(ListenableFuture listenableFuture, Object obj) {
        listenableFuture.getClass();
        this.f51860i = listenableFuture;
        obj.getClass();
        this.f51861j = obj;
    }

    @Override // md.AbstractC4242s
    public final void c() {
        ListenableFuture listenableFuture = this.f51860i;
        if ((listenableFuture != null) & (this.f51856a instanceof C4228d)) {
            listenableFuture.cancel(o());
        }
        this.f51860i = null;
        this.f51861j = null;
    }

    @Override // md.AbstractC4242s
    public final String j() {
        String str;
        ListenableFuture listenableFuture = this.f51860i;
        Object obj = this.f51861j;
        String j10 = super.j();
        if (listenableFuture != null) {
            str = "inputFuture=[" + listenableFuture + "], ";
        } else {
            str = "";
        }
        if (obj == null) {
            if (j10 != null) {
                return j0.f.h(str, j10);
            }
            return null;
        }
        return str + "function=[" + obj + "]";
    }

    public abstract Object p(Object obj, Object obj2);

    public abstract void q(Object obj);

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.f51860i;
        Object obj = this.f51861j;
        if (((this.f51856a instanceof C4228d) | (listenableFuture == null)) || (obj == null)) {
            return;
        }
        this.f51860i = null;
        if (listenableFuture.isCancelled()) {
            n(listenableFuture);
            return;
        }
        try {
            try {
                Object p10 = p(obj, M.a(listenableFuture));
                this.f51861j = null;
                q(p10);
            } catch (Throwable th2) {
                try {
                    Qb.a.z(th2);
                    m(th2);
                } finally {
                    this.f51861j = null;
                }
            }
        } catch (Error e10) {
            m(e10);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e11) {
            m(e11.getCause());
        } catch (Exception e12) {
            m(e12);
        }
    }
}
