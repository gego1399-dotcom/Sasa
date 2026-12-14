package md;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* loaded from: classes.dex */
public final class c0 extends G implements RunnableFuture {

    /* renamed from: i, reason: collision with root package name */
    public volatile S f51829i;

    public c0(Callable callable) {
        this.f51829i = new b0(this, callable);
    }

    @Override // md.AbstractC4242s
    public final void c() {
        S s6;
        if (o() && (s6 = this.f51829i) != null) {
            s6.c();
        }
        this.f51829i = null;
    }

    @Override // md.AbstractC4242s
    public final String j() {
        S s6 = this.f51829i;
        if (s6 == null) {
            return super.j();
        }
        return "task=[" + s6 + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        S s6 = this.f51829i;
        if (s6 != null) {
            s6.run();
        }
        this.f51829i = null;
    }
}
